const { Javaify } = require("./javaify/javaify");
const { Generator } = require("./network_generator/compiler/generator");
const { ConvLSTM3D } = require("./network_generator/layers/convLstm3D");
const { ConvolutionLayer3D } = require("./network_generator/layers/convolution");
const { DenseLayer } = require("./network_generator/layers/dense");
const { LSTMLayer } = require("./network_generator/layers/lstm");
const { ReshapeLayer } = require("./network_generator/layers/reshape");
const { ReLU } = require("./network_generator/sequences/relu");
const { Sigmoid } = require("./network_generator/sequences/sigmoid");
const { Tanh } = require("./network_generator/sequences/tanh");
const { Matrix } = require("./network_generator/variables/matrix");
const generator = new Generator();
const javaify = new Javaify({
    packageName: "tester_two"
});
let encoder = {
    input: new Matrix({
        dimensions: [1, 125],
        shouldGenerateReferences: !1,
        randomInitialization: !1
    }),
    layers: {}
};
let encoderStandard = {
    input: new Matrix({
        dimensions: [1,125],
        shouldGenerateReferences: !1,
        randomInitialization: !1
    }),
    layers: {}
}

encoderStandard.layers.encoder = new LSTMLayer({
    input: encoderStandard.input,
    weightDimensions: [1, 1]
});
encoder.layers.reshape = new ReshapeLayer({
    input: encoder.input,
    newDimensions: [5,5,5]
});
encoder.layers.encoder = new ConvLSTM3D({
    input: encoder.layers.reshape.getSequence(),
    kernelDimensions: [4,4,4]
});
let encoderThree = {
    input: new Matrix({
        dimensions: [1, 8],
        shouldGenerateReferences: !1,
        randomInitialization: !1
    }),
    layers: {}
};
encoderThree.layers.output = new DenseLayer({
    input: encoderThree.input,
    weightDimensions: [8, 1],
    activationFunction: Tanh
});
let convolutionTest = {
    input: new Matrix({
        dimensions: [1,7,7],
        shouldGenerateReferences: !1,
        randomInitialization: !1
    }),
    layers: {}
};
convolutionTest.layers.output = new ConvolutionLayer3D({
    input: convolutionTest.input,
    kernelDimensions: [1,3,3],
    activationFunction: Sigmoid
});
let denseTest = {
    input: new Matrix({
        dimensions: [9,9],
        shouldGenerateReferences: !1,
        randomInitialization: !1
    }),
    layers: {}
}
denseTest.layers.output = new DenseLayer({
    input: denseTest.input,
    weightDimensions: [9,9],
    activationFunction: Sigmoid
});
let compiled = generator.compile(
    {
        className: "Encoder",
        inputMatrix: encoder.input,
        memory: encoder.layers.encoder.getMemoryReferences(),
        sequence: encoder.layers.encoder.getSequence()
    }
);
let compiledTwo = generator.compile(
    {
        className: "EncoderTwo",
        inputMatrix: encoderStandard.input,
        memory: encoderStandard.layers.encoder.getMemoryReferences(),
        sequence: encoderStandard.layers.encoder.getSequence()
    }
)
let compiledThree = generator.compile(
    {
        className: "EncoderThree",
        inputMatrix: encoderThree.input,
        sequence: encoderThree.layers.output.getSequence()
    }
);
let compiledConvolution = generator.compile({
    className: "Convolution",
    inputMatrix: convolutionTest.input,
    sequence: convolutionTest.layers.output.getSequence()
});
let compiledDense = generator.compile({
    className: "Dense",
    inputMatrix: denseTest.input,
    sequence: denseTest.layers.output.getSequence()
});
javaify.outputFile({
    compilation: compiled,
    outputDirectory: "./battlecode26/src/tester_two"
});
javaify.outputFile({
    compilation: compiledTwo,
    outputDirectory: "./battlecode26/src/tester_two"
});
javaify.outputFile({
    compilation: compiledThree,
    outputDirectory: "./battlecode26/src/tester_two"
});
javaify.outputFile({
    compilation: compiledConvolution,
    outputDirectory: "./battlecode26/src/tester_two"
});
javaify.outputFile({
    compilation: compiledDense,
    outputDirectory: "./battlecode26/src/tester_two"
});
