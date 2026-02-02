const { Add } = require("../operators/add");
const { Expand } = require("../operators/expand");
const { Multiply } = require("../operators/multiply");
const { Sequence } = require("../sequences/sequence");
const { Matrix } = require("../variables/matrix");
const { Layer } = require("./layer");

class DenseLayer extends Layer {
    constructor({
        input, weightDimensions, name = null, miniatureBias = !1, horizontalBiasAxis = !0, activationFunction = Sequence
    }) {
        /**
         * Minature bias indicates that instead of a full MxN bias matrix we have a 1xN or Mx1 matrix dictated by horizontalBiasAxis if it is true we default to 1xN
         */
        super(input, Layer.LayerTypes.DENSE, name);
        // Check that our weights are valid
        if (!(weightDimensions instanceof Array) || weightDimensions.length != 2) throw "Please provide an array indicating the dimensions of the the weights, must have a length of two";
        // Check if input is two dimensional
        this.hasTwoDimensionalInput();
        // Check that the weight dimensions and the input dimensions match for matrix multiplication
        if (this.inputMatrix.dimensions[1] != weightDimensions[0]) throw "The column and rows must match aka MxN and NxP the two N's must be equal";
        this.weightDimensions = weightDimensions;
        this.biasDimensions = [this.inputMatrix.dimensions[0], this.weightDimensions[1]];
        miniatureBias && (horizontalBiasAxis ? (this.biasDimensions[0] = 1) : (this.biasDimensions[1] = 1))
        this.optimizableMatrixes.weight = new Matrix({
            dimensions: this.weightDimensions,
            id: `${this.name}_w`
        });
        this.optimizableMatrixes.bias = new Matrix({
            dimensions: this.biasDimensions,
            id: `${this.name}_b`
        });
        // We use the resultant input matrix because we expect things to all be compiled properly lol
        this.sequence = new activationFunction(input, new Multiply(), this.optimizableMatrixes.weight, new Add(), miniatureBias ? new Sequence(this.optimizableMatrixes.bias, new Expand(), new Matrix({
            dimensions: [this.inputMatrix.dimensions[0], this.weightDimensions[1]],
            shouldGenerateReferences: !1
        })) : this.optimizableMatrixes.bias)
    }
}
module.exports = {
    DenseLayer
}