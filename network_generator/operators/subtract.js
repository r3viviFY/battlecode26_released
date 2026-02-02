const {ElementWiseOperator} = require("./elementWise");
const {Operator} = require("./operator");
class Subtract extends ElementWiseOperator{
    constructor(){
        super(Operator.OperatorTypes.SUB);
    }
    static compile(a,b){
        return super.compile(a,b, (x,y)=>`${x} - ${y}`);
    }
}
module.exports = {
    Subtract
}