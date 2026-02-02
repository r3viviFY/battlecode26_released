const { Operator } = require("./operator");

class Break extends Operator{
    constructor(){
        super(Operator.OperatorTypes.BREAK);
    }
    static compile(a,b){
        /**
         * We effectively discard the previous stack
         */
        return {
            resultMatrix: b,
            compiledString: ""
        }
    }
}
module.exports = {
    Break
}