const { Sequence } = require("./sequence");
class ReLU extends Sequence {
    constructor(...args) {
        super(...args);
        this.setType(Sequence.SequenceTypes.RELU);
    }
    applyOperation(resultMatrix) {
        return super.applyOperation(resultMatrix, (x) => `${x} = Math.max(0.0, ${x});`);
    }
}
module.exports = {
    ReLU
}