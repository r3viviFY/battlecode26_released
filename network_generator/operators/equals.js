const { ElementWiseOperator } = require("./elementWise");
const {Operator} = require("./operator");
class Equals extends ElementWiseOperator{
    constructor(){
        super(Operator.OperatorTypes.EQUALS);
    }
    static compile(a, b){
        /**
         * This assigns the references in A to the references in B regardless if A has been defined
         */
        return super.compile(a, b, (x,y) => y, a, !1);

    }
}
module.exports = {
    Equals
}