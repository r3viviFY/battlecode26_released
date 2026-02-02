const {ElementWiseOperator} = require("./elementWise");
const {Operator} = require("./operator");
class Hadamard extends ElementWiseOperator{
    constructor(){
        super(Operator.OperatorTypes.HADAMARD);
    }
    static compile(a,b){
        return super.compile(a,b, (x,y)=>`${x} * ${y}`);
    }
}
module.exports = {
    Hadamard
}