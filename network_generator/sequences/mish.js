const { Sequence } = require("./sequence");

class MiSH extends Sequence{
    constructor(...args){
        super(...args);
        this.setType(Sequence.SequenceTypes.MISH);
    }
    applyOperation(resultMatrix){
        return super.applyOperation(resultMatrix, (x)=>`${x} = ${x} * Math.log(1.0+Math.exp(${x}));`)
    }
}
module.exports = {
    MiSH
}