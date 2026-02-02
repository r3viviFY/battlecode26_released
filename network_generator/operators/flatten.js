const { Sequence } = require("../sequences/sequence");
const { ReshapeMatrix } = require("../variables/reshape");
const {Operator} = require("./operator");
const { Reshape } = require("./reshape");
class Flatten extends Operator{
    constructor(){
        super(Operator.OperatorTypes.FLATTEN);
    }
    static invalidConsequentMessage = "Expected Reshape matrix after flatten operator for compatibility";
    static expectedConsequent(a){
        return Reshape.expectedConsequent(a);
    }
    static compile(a,b){
        /**
         * Reshapes a matrix into 1x(NxMxP) matrix
         */
        return {
            compiledString: "",
            resultMatrix: new Sequence(a, new Reshape(), new ReshapeMatrix(
            {
                dimensions: [1, a.numElements()]
            }
        ))};
    }
}
module.exports = {
    Flatten
}