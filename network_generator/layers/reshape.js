const { Generator } = require("../compiler/generator");
const { Reshape } = require("../operators/reshape");
const { Sequence } = require("../sequences/sequence");
const { ReshapeMatrix } = require("../variables/reshape");
const { Layer } = require("./layer");

class ReshapeLayer extends Layer{
    constructor({
        input, name = null, newDimensions
    }){
        super(input, Layer.LayerTypes.RESHAPE, name);
        if(this.inputMatrix.numElements() != newDimensions.reduce((previous, current)=>previous * current, 1)) throw "The new dimensions have the same area / volume";
        this.sequence = new Sequence(
            input, new Reshape(), new ReshapeMatrix(
                {
                    dimensions: [...newDimensions]
                }
            )
        );
    }
}
module.exports = {
    ReshapeLayer
}