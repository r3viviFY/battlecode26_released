const {Sequence} = require("./sequence");
class SigmoidScaled extends Sequence{
    constructor(...args){
        super(...args);
        this.setType(Sequence.SequenceTypes.SCALEDSIGMOID);
    }
    applyOperation(resultMatrix){
        return super.applyOperation(resultMatrix, (x)=>`${x} = 1.0 / (1.0 + Math.exp(-${x} * 0.10));`);
    }
}
module.exports = {
    SigmoidScaled
}