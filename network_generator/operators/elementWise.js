const { ResultMatrix } = require("../variables/result");
const {Operator} = require("./operator");
class ElementWiseOperator extends Operator{
    static _compile(a, b, resultMatrix,operation, defineNew = !0){
        /**
         * Recursively determines the resultant Matrix
         */
        let compiledString = "";
        for(let index in a){
            if(typeof a[index] != "object"){
                compiledString += `${defineNew ? "let " : ""}${resultMatrix[index]} = ${operation(a[index], b[index])};`;
                continue;
            }
            compiledString += ElementWiseOperator._compile(a[index], b[index], resultMatrix[index], operation, defineNew)
        }
        return compiledString;
    }
    static compile(a, b, operation, resultMatrix = null, defineNew = !0){
        resultMatrix ??= new ResultMatrix({
            dimensions: a.dimensions
        });
        let compiledString = ElementWiseOperator._compile(a.references, b.references, resultMatrix.references, operation, defineNew);
        return {
            compiledString,
            resultMatrix
        }
    }
}
module.exports = {
    ElementWiseOperator
}