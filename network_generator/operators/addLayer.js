const { ResultMatrix } = require("../variables/result");
const {Operator} = require("./operator");
class AddLayer extends Operator{
    constructor(){
        super(Operator.OperatorTypes.ADDLAYER);
    }
    static compile(a, b){
        let newDimensions = [...a.dimensions];
        let resultMatrix = new ResultMatrix({
            dimensions: newDimensions
        });
        // Overwrite the references
        Operator.overwriteReferences(resultMatrix, (y,x)=>a.references[y][x]);
        // Update the dimensions
        resultMatrix.dimensions[0]++;
        // Push a structured clone to prevent passing references
        resultMatrix.references.push(structuredClone(b.references));
        return {
            compiledString: "",
            resultMatrix
        }
    }
}
module.exports = {
    AddLayer
}