const { Add } = require("../operators/add");
const { Convolution3D } = require("../operators/convolution");
const { ElementWiseOperator } = require("../operators/elementWise");
const { Hadamard } = require("../operators/hadamard");
const { Multiply } = require("../operators/multiply");
const { Operator } = require("../operators/operator");
const { Reshape } = require("../operators/reshape");
const { RowTransposition, Transpose } = require("../operators/transpose");
const { Subtract } = require("../operators/subtract");
const { Sequence } = require("../sequences/sequence");
const { Matrix } = require("../variables/matrix");
const { ReshapeMatrix } = require("../variables/reshape");
const { ResultMatrix } = require("../variables/result");
const { Flatten } = require("../operators/flatten");
const { AddLayer } = require("../operators/addLayer");
const { Expand } = require("../operators/expand");
const { ZeroPad } = require("../operators/zeropad");
const { Equals } = require("../operators/equals");
const { ZeroPad3D } = require("../operators/zeropad3D");
class Generator {
    constructor() {
        this.sequence = []
    }
    clearSequence() {
        this.sequence = [];
    }
    addSequence(sequence) {
        this.sequence.push(sequence)
    }
    isMatrix(member) {
        /**
         * Determines whether or not a member is a matrix or is a subclass of a matrix
         */
        return member instanceof Matrix || member.prototype instanceof Matrix
    }
    isOperator(member) {
        /**
         * Determines whether or not a member is somekind of operator
         */
        return member.constructor.prototype instanceof Operator || member.constructor.prototype instanceof ElementWiseOperator;
    }
    shouldGenerateReferences(member, seenMatrixes) {
        return !(seenMatrixes.has(member.id) || !member.shouldGenerateReferences)
    }
    getMatrixInstance(member) {
        /**
         * Gets the matrix instance
         */
        // Why did I write an entire function just to do this??
        return Matrix;
    }
    isSequence(member){
        /**
         * Returns whether or not something is a sequence
         */
        return member instanceof Sequence || member.constructor.prototype instanceof Sequence
    }
    compileExpression(a, operator, b) {
        switch (operator) {
            case Add:
            case Subtract:
            case Hadamard:
            case Equals:
                if (a.dimensions.toString() != b.dimensions.toString()) throw "The matrixes are not identical in shape";
                break;
            case Transpose:
                if (a.dimensions.length != 2) throw "To transpose row to columns for a matrix it must be a 2D Matrix";
                break;
            case Multiply:
                if (a.dimensions.length == 3 || b.dimensions.length == 3) throw "Can't multiply 3D matrixes or 2D by 3D matrixes";
                if (a.dimensions[1] != b.dimensions[0]) throw "MxN must equal NxP dimensions, basically row and columns must match";
                break;
            case Reshape:
                if (a.numElements() != b.numElements()) throw "The reshaped matrix must have the same area as the input matrix that is to say MxN = NxP";
                break;
            case AddLayer:
                if (b.dimensions.length != a.dimensions.length - 1) throw "The added layer must be one dimension smaller than the parent";
                for(let i in a.dimensions.slice(1)){
                    if(b.dimensions[i] != a.dimensions[i]) throw "Added layer must match dimensions of parent's underlying size that is if parent is NxMxP layer must be MxP";
                }
                break;
            case Expand:
                if(a.dimensions.length != 2 || b.dimensions.length != 2) throw "Both matrixes must be 2 dimensional";
                if(!a.dimensions.filter(e=>e==1).length) throw "Matrix to be expanded must have at least one dimension be 1"; 
                if(a.dimensions[0] != b.dimensions[0] && a.dimensions[1] != b.dimensions[1]) throw "Matrix to be expanded must match at lest one dimension of the parent array aka if the array is MxN then the expanded matrix must either be 1xN or Mx1";
                break;
            case Convolution3D:
                if (a.dimensions.length != 3 || b.dimensions.length != 3) throw "Both the original and filter matrix must be 3 dimensional, if something is 2D just reshape it to 3D";
                for (let i in a.dimensions) {
                    if (b.dimensions[i] > a.dimensions[i]) throw "Cannot have a filter dimension bigger than the source dimension";
                }
                break;
            case ZeroPad:
                if (a.dimensions.length != 2 || b.dimensions.length != 2) throw "Matrixes must be two dimensional";
                for(let i in a.dimensions){
                    if(a.dimensions[i] > b.dimensions[i]) throw "The matrix to be padded must have all dimensions smaller than or equal to the consequent matrix dimensions aka NxP and MxL N <= M and P <= L must be satisfied";
                }
                break;
            case ZeroPad3D:
                if (a.dimensions.length != 3 || b.dimensions.length != 3) throw "Matrixes must be three dimensional";
                for(let i in a.dimensions){
                    if(a.dimensions[i] > b.dimensions[i]) throw "The matrix to be padded must have all dimensions smaller than or equal to the consequent matrix dimensions aka MxNxP and OxSxR M <= O and N <= S and P <= R must be satisfied";
                }
                break;
        }
        return operator.compile(a, b);
    }
    compileSequence(sequence, seenMatrixes = new Set()) {
        /**
         * Compiles a sequence into raw instructions
         */
        let lastType = null;
        let lastOperator = null;
        let compiledSequence = "";
        let lastMatrix = null;
        for (let i = 0; i < sequence.length(); i++) {
            let member = sequence.get(i);
            // Recursively compile nested sequences
            if (this.isSequence(member)) {
                const results = this.compileSequence(member, seenMatrixes);
                compiledSequence += results.compiledSequence;
                seenMatrixes = new Set([...seenMatrixes, ...results.seenMatrixes])
                member = results.resultMatrix;
            }
            switch (lastType) {
                case null:
                    if (!this.isMatrix(member)) throw "Expected matrix as initial start of sequence";
                    if (!Operator.expectedConsequent(member)) throw "Result matrix or normal matrix must start sequence";
                    lastType = this.getMatrixInstance(member);
                    this.shouldGenerateReferences(member, seenMatrixes) && (seenMatrixes.add(member.id), compiledSequence += member.generateReferences());
                    lastMatrix = member;
                    break;
                case Matrix:
                    if (this.isOperator(member) && i != sequence.length() - 1) {
                        lastType = Operator;
                        lastOperator = member.constructor;
                        break;
                    }
                    throw "Expected operator postceding matrix and not ending sequence";
                case Operator:
                    if (!this.isMatrix(member)) throw "Expected matrix postceding an operation";
                    if (!lastOperator.expectedConsequent(member)) throw lastOperator.invalidConsequentMessage;
                    this.shouldGenerateReferences(member, seenMatrixes) && (seenMatrixes.add(member.id), compiledSequence += member.generateReferences());
                    let { compiledString, resultMatrix } = this.compileExpression(lastMatrix, lastOperator, member);
                    // This checks if an operator actually returns what they need
                    if(compiledString == undefined || resultMatrix == undefined) throw `The Operator ${lastOperator.name} does not implement the correct expression compilation interface`;
                    // Recursively compile nested sequences because I'm a bit lazy on making proper implementations
                    if (this.isSequence(resultMatrix)) {
                        const results = this.compileSequence(resultMatrix, seenMatrixes);
                        compiledString = results.compiledSequence;
                        seenMatrixes = new Set([...seenMatrixes, ...results.seenMatrixes])
                        resultMatrix = results.resultMatrix;
                    }
                    lastMatrix = resultMatrix;
                    compiledSequence += compiledString;
                    lastType = this.getMatrixInstance(member);
                    break;
            }
        }
        compiledSequence += sequence.applyOperation(lastMatrix);
        return {
            compiledSequence,
            resultMatrix: lastMatrix,
            seenMatrixes
        };
    }
    compile({
        className, inputMatrix, memory = [], sequence
    }) {
        /**
         * Compiles a specified input matrix into a fully fledged class
         * input matrix is what is inputted to the static activation class
         * memory is the variables that carry over from multiple runs so like the hidden state or cell states these must be defined with no references
         * 
         */
        let {
            resultMatrix,
            compiledSequence
        } = this.compileSequence(sequence);
        let inputReferences = new Set([...inputMatrix.references.flat(Infinity)])
        // This holds the references for our "returns from the activation" because we actually just use references internally as the return statement
        let constantsSaved = new Set([...inputReferences]);
        let memoryReferences = new Set();
        let memoryCompilation = "";
        // We now extract the compiled sequence to create the static finals for weights this is for the java implementation
        compiledSequence = compiledSequence.split(";");
        // Constants are variables with only numbers when they're set
        let constants = compiledSequence.filter(e=>/^let [A-Za-z0-9_]+ = [0-9\.\-]+$/gm.test(e));
        // Gets the name
        let getName = (expression) => expression.split(" = ")[0].replaceAll(" ", "").replaceAll("let", "");
        for(let expression of constants){
            let name = getName(expression);
            constantsSaved.add(name);
        }
        // Expressions are variables that are aren't constants
        let expressions = compiledSequence.filter(e=>!/^let [A-Za-z0-9_]+ = [0-9\.\-]+$/gm.test(e));
        // Add it to the memory section
        memoryCompilation += constants.join(";").replaceAll("let", "static");
        // Add the semi-colon to fix issues
        memoryCompilation += ";";
        // These are static variables are retained across runs *NOT IMPLEMENTED YET*
        for(let matrix of memory){
            constantsSaved = new Set([...matrix.references.flat(Infinity), ...constantsSaved]);
            memoryReferences = new Set([...matrix.references.flat(Infinity), ...memoryReferences]);
            // Replace the let statements with statics
            memoryCompilation += matrix.generateReferences().replaceAll("let", "static");
        }
        for(let reference of resultMatrix.references.flat(Infinity)){
            if(constantsSaved.has(reference)) continue;
            constantsSaved.add(reference);
            memoryCompilation += `static ${reference};`
        }
        // We fix expressions that are intended to be static
        for(let i = 0; i<expressions.length; i++){
            let expression = expressions[i];
            if(!/let [A-Za-z0-9_]+ = /.test(expression)) continue;
            let name = getName(expression);
            if(!constantsSaved.has(name)) continue;
            expressions[i] = `${name} = ${expression.split(" = ")[1]}`
        }
        let compiledExpression = expressions.join(";");
        // No we fix all references to static variables
        for(let name of constantsSaved){
            if(inputReferences.has(name)) continue;
            compiledExpression = compiledExpression.replaceAll(new RegExp(`\\b${name}\\b`,"g"), `${className}.${name}`);
        }
        return {
            compiledClass: `class ${className}{
                ${memoryCompilation}
                // Flatten our input matrix as the input
                static activate(${[...new Set([...inputMatrix.references.flat(Infinity)])].join(",")}){
                    // The compiled expression
                    ${compiledExpression}
                };
            }
            `,
            className,
            memoryReferences,
            resultMatrix
        }
    }
}
module.exports = {
    Generator
}