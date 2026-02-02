const {ElementWiseOperator} = require("./elementWise");
const {Operator} = require("./operator");
class Add extends ElementWiseOperator{
    constructor(){
        super(Operator.OperatorTypes.ADD);
    }
    static compile(a,b){
        return super.compile(a,b, (x,y)=>`${x} + ${y}`);
    }
}
module.exports = {
    Add
}