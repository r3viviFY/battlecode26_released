const {Sequence} = require("./sequence");
class Tanh extends Sequence{
    constructor(...args){
        super(...args);
        this.setType(Sequence.SequenceTypes.TANH);
    }
    applyOperation(resultMatrix){
        return super.applyOperation(resultMatrix, (x)=>`${x} = Math.tanh(${x});`);
    }
}
module.exports = {
    Tanh
}