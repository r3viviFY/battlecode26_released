const { Hadamard } = require("../operators/hadamard");
const { Sequence } = require("../sequences/sequence");
const { ConstantMatrix } = require("../variables/constant");
const { DenseLayer } = require("./dense");

class ScaledDenseLayer extends DenseLayer {
    constructor({
        input, weightDimensions, name = null, miniatureBias = !1, horizontalBiasAxis = !0, activationFunction = Sequence, scale
    }) {
        if(isNaN(parseFloat(scale))) throw "Please provide a valid scale parameter";
        super({
            input, weightDimensions, name, miniatureBias, horizontalBiasAxis, activationFunction
        });
        this.scale = scale;
        this.sequence = new Sequence(this.sequence, new Hadamard(), new ConstantMatrix(
            {
                dimensions: this.biasDimensions,
                constant: scale
            }
        ));
    }
}
module.exports = {
    ScaledDenseLayer
}