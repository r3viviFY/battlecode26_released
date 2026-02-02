const { Convolution3D } = require("../operators/convolution");
const { Sequence } = require("../sequences/sequence");
const { FilterMatrix } = require("../variables/filter");
const { Layer } = require("./layer");

class ConvolutionLayer3D extends Layer{
    // Doesn't have a bias term
    constructor({
        input, kernelDimensions, name = null, activationFunction = Sequence
    }){
        super(input, Layer.LayerTypes.CONVOLUTION3D, name);
        // Check that our input is three dimensional
        if (!(kernelDimensions instanceof Array) || kernelDimensions.length != 3) throw "Please provide a three dimensional kernel";
        if (this.inputMatrix.dimensions.length != 3) throw "Please provide a three dimensional matrix as the input";
        // Check if any of the kernel dimensions are larger than the input
        for (let index in this.inputMatrix.dimensions) {
            if (kernelDimensions[index] > this.inputMatrix.dimensions[index]) throw "Kernel dimensions cannot be larger than input dimensions";
        }
        this.activationFunction = activationFunction;
        this.kernelDimensions = kernelDimensions;
        this.outputDimensions = [
            this.inputMatrix.dimensions[0] - this.kernelDimensions[0] + 1,
            this.inputMatrix.dimensions[1] - this.kernelDimensions[1] + 1,
            this.inputMatrix.dimensions[2] - this.kernelDimensions[2] + 1
        ];
        this.optimizableMatrixes.kernel = new FilterMatrix({
            dimensions: [...this.kernelDimensions],
        });
        this.sequence = new this.activationFunction(input, new Convolution3D(), this.optimizableMatrixes.kernel);

    }
}
module.exports = {
    ConvolutionLayer3D
};