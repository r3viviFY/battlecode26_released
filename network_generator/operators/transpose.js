const { ResultMatrix } = require("../variables/result");
const { TransposeMatrix } = require("../variables/transpose");
const {Operator} = require("./operator");
class Transpose extends Operator{
    constructor(){
        super(Operator.OperatorTypes.TRANSPOSE);
    }
    static expectedConsequent(a){
        return a instanceof TransposeMatrix;
    }
    static compile(a, b){
        // We ignore the b parameter because it doesn't matter
        let resultMatrix = new ResultMatrix({
            dimensions: [a.dimensions[1], a.dimensions[0]]
        });
        Operator.overwriteReferences(resultMatrix, (y,x) => a.references[x][y]);
        return {
            compiledString: "",
            resultMatrix
        }
    }
};
module.exports = {
    Transpose
}