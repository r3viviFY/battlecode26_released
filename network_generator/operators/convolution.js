const { Sequence } = require('../sequences/sequence');
const { traverseConvolution } = require('../util');
const { FilterMatrix } = require('../variables/filter');
const { ReshapeMatrix } = require('../variables/reshape');
const { ResultMatrix } = require('../variables/result');
const { TransposeMatrix } = require('../variables/transpose');
const { Flatten } = require('./flatten');
const { Multiply } = require('./multiply');
const { Operator } = require('./operator');
const { Reshape } = require('./reshape');
const { Transpose } = require('./transpose');
class Convolution3D extends Operator {
    constructor() {
        super(Operator.OperatorTypes.CONVOLUTION3D);
    }
    static invalidConsequentMessage = "Expected Filter Matrix after 3D convolution parameter";
    static expectedConsequent(a) {
        return a instanceof FilterMatrix
    }
    static compile(a, b) {
        /**
         * Compiles and returns a sequence representing the final convolution which is essentially
         */
        // Get the channels in our original array
        let C = a.dimensions[0];
        // Get the channels in our kernel
        let CK = b.dimensions[0];
        // Get the Height of the original array
        let H = a.dimensions[1];
        // Get the Height of the kernel
        let HK = b.dimensions[1];
        // Get the Width of the original array
        let W = a.dimensions[2];
        // Get the width of the kernel
        let WK = b.dimensions[2];
        // Compute upper bound for x variable this is how far our convolution can slide this is essentially (W - WK + 1) when we are applying it to zero based loops;
        let xUpper = (W - WK + 1);
        // Compute upper bound for y variables 
        let yUpper = (H - HK + 1);
        // Compute upper bound for z variables
        let zUpper = (C - CK + 1);
        // Create a row column matrix
        let matrix = [];
        // Fill the matrix in the manner of row column
        for (let z = 0; z < zUpper; z++) {
            for (let y = 0; y < yUpper; y++) {
                for (let x = 0; x < xUpper; x++) {
                    matrix.push(traverseConvolution(a.references, {
                        zStart: z,
                        yStart: y,
                        xStart: x,
                        zBound: z + CK,
                        yBound: y + HK,
                        xBound: x + WK
                    }));
                }
            }
        }
        let convolutionMatrix = new ResultMatrix({
            dimensions: [zUpper * yUpper * xUpper, WK * HK * CK]
        });
        convolutionMatrix.references = matrix;
        // Perform the flattening than multiply it by the convolution
        return {
            compiledString: "",
            resultMatrix: new Sequence(
                b, new Flatten(), new ReshapeMatrix({
                    dimensions: [1, 1, 1]
                }), new Multiply(), new Sequence(
                    convolutionMatrix, new Transpose(), new TransposeMatrix()
                ), new Reshape(), new ReshapeMatrix({
                    dimensions: [zUpper, yUpper, xUpper]
                }))
        };

    }
}
module.exports = {
    Convolution3D
}