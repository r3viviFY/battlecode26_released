const { ReshapeMatrix } = require("../variables/reshape");
const { ResultMatrix } = require("../variables/result");
const { Operator } = require("./operator");
class Reshape extends Operator {
    constructor() {
        super(Operator.OperatorTypes.RESHAPE);
    }
    static _overwriteReferences2(a,b){
        /**
         * Overwrite the references of "b" with those in "a" in a more sane manner
         */
        for(let index in b){
            if(typeof b[index] != "object"){
                b[index] = a.shift(1);
                continue;
            }
            Reshape._overwriteReferences2(a, b[index]);
        }
    }
    static _overwriteReferences(a, b, coordinates = [], matrix_dimensions = []) {
        /**
         * Overwrites the references of "b" with those of "a" assuming a is flattened
         */
        for (let index in b) {
            if (typeof b[index] != "object") {
                // Converts existing strings into numbers
                let [z, y, x] = [...coordinates, index].map(i => parseInt(i));
                // if y is undefined set it to zero
                y ??= 0;
                // if x is undefined set it to zero
                x ??= 0;
                // extract our array sizes
                let [channels, height, width] = [...matrix_dimensions, b.length].map(i => parseInt(i));
                // If our height is undefined set our channels to one 
                height ?? (channels = 1)
                // If our width is undefined set everything else to one
                width ?? (height = 1);
                // Push our results
                b[index] = a[z * channels + y * height + x];
                // Continue the loop
                continue;
            }
            Reshape._overwriteReferences(a, b[index], [...coordinates, index], [...matrix_dimensions, b.length]);
        }
    }
    static invalidConsequentMessage = "Expected ShapedMatrix to postcede the reshape operator";
    static expectedConsequent(a){
        return a instanceof ReshapeMatrix;
    }
    static compile(a, b) {
        /**
         * Doesn't compile anything essentially the operator is only for creating an alternative resultMatrix that holds references to the original matrix
         */
        let resultMatrix = new ResultMatrix({
            dimensions: b.dimensions
        }
        ), flattenedReferences = a.references.flat(Infinity);
        Reshape._overwriteReferences2(flattenedReferences, resultMatrix.references);
        return {
            compiledString: "",
            resultMatrix
        }
    }
}
module.exports = {
    Reshape
}