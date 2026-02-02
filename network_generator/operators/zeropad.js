const { zeropadMatrix } = require("../util");
const { ResultMatrix } = require("../variables/result");
const {Operator} = require("./operator");
class ZeroPad extends Operator{
    constructor(){
        super(Operator.OperatorTypes.ZEROPAD);
    }
    static compile(a, b){
        let resultMatrix = new ResultMatrix({
            dimensions: [...b.dimensions]
        });
        resultMatrix.references = zeropadMatrix(
            a.references, b.references
        );
        return {
            compiledString: "",
            resultMatrix
        }
    }
}
module.exports = {
    ZeroPad
}