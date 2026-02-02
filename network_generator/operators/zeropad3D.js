const { zeropad3DMatrix } = require("../util");
const { ResultMatrix } = require("../variables/result");
const { Operator } = require("./operator");
class ZeroPad3D extends Operator{
    constructor(){
        super(Operator.OperatorTypes.ZEROPAD3D);
    }
    static compile(a, b){
        let resultMatrix = new ResultMatrix({
            dimensions: [...b.dimensions]
        });
        resultMatrix.references = zeropad3DMatrix(
            a.references, b.references
        );
        return {
            compiledString: "",
            resultMatrix
        }
    }
}
module.exports = {
    ZeroPad3D
}