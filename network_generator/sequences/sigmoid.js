const {Sequence} = require("./sequence");
class Sigmoid extends Sequence{
    constructor(...args){
        super(...args);
        this.setType(Sequence.SequenceTypes.SIGMOID);
    }
    applyOperation(resultMatrix){
        return super.applyOperation(resultMatrix, (x)=>`${x} = 1.0 / (1.0 + Math.exp(-${x}));`);
    }
}
module.exports = {
    Sigmoid
}