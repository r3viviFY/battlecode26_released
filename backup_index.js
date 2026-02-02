const {Population} = require("./evolutionary_algorithm/modified_arithmetic/population");
const { Javaify } = require("./javaify/javaify");
const {Generator} = require("./network_generator/compiler/generator");
const { ConvLSTM3D } = require("./network_generator/layers/convLstm3D");
const { DenseLayer } = require("./network_generator/layers/dense");
const { LSTMLayer } = require("./network_generator/layers/lstm");
const { ReshapeLayer } = require("./network_generator/layers/reshape");
const { ScaledDenseLayer } = require("./network_generator/layers/scaledDenseSigmoid");
const { ReLU } = require("./network_generator/sequences/relu");
const { Sigmoid } = require("./network_generator/sequences/sigmoid");
const { Tanh } = require("./network_generator/sequences/tanh");
const { sigmoidActivation } = require("./network_generator/util");
const { Matrix } = require("./network_generator/variables/matrix");
const fs = require("fs");
const generator = new Generator();
const javaify = new Javaify({
    packageName: "tester"
});
let encoder = {
    input: new Matrix({
        dimensions: [1, 75],
        shouldGenerateReferences: !1,
        randomInitialization: !1,
        id: "encoder_input"
    }),
    layers: {}
};
encoder.layers.compression = new DenseLayer({
    input: encoder.input,
    miniatureBias: !0,
    activationFunction: ReLU,
    weightDimensions: [75, 27]
});
encoder.layers.reshapeCompression = new ReshapeLayer({
    input: encoder.layers.compression.getSequence(),
    newDimensions: [3,3,3]
});
encoder.layers.encoder = new ConvLSTM3D({
    input: encoder.layers.reshapeCompression.getSequence(),
    kernelDimensions: [3,2,2]
});
let movementHead = {
    input: new Matrix({
        dimensions: [1,9],
        shouldGenerateReferences: !1,
        randomInitialization: !1,
        id: "movement_input"
    }),
    layers: {}
};
movementHead.layers.input = new DenseLayer({
    input: movementHead.input,
    weightDimensions: [9,14],
    miniatureBias: !0,
    id: "movement_head_input",
    activationFunction: Tanh
});
movementHead.layers.second = new DenseLayer({
    input: movementHead.layers.input.getSequence(),
    weightDimensions: [14,14],
    miniatureBias: !0,
    id: "movement_head_second",
    activationFunction: Tanh
});
movementHead.layers.third = new DenseLayer({
    input: movementHead.layers.second.getSequence(),
    weightDimensions: [14,14],
    miniatureBias: !0,
    id: "movement_head_second",
    activationFunction: Tanh
});
movementHead.layers.output = new ScaledDenseLayer({
    input: movementHead.layers.third.getSequence(),
    weightDimensions: [14,1],
    miniatureBias: !0,
    id: "movement_head_output",
    scale: 8,
    activationFunction: Sigmoid
});
let compiledEncoder = generator.compile({
    className: "Encoder",
    inputMatrix: encoder.input,
    memory: [
        ...encoder.layers.encoder.getMemoryReferences()
    ],
    sequence: encoder.layers.encoder.getSequence()

});
let compiledMovementHead = generator.compile({
    className: "Movement",
    inputMatrix: movementHead.input,
    sequence: movementHead.layers.output.getSequence()
});
let actionHead = {
    input: new Matrix({
        dimensions: [1,9],
        shouldGenerateReferences: !1,
        randomInitialization: !1,
        id: "action_input"
    }),
    layers: {}
};
actionHead.layers.input = new DenseLayer({
    input: actionHead.input,
    weightDimensions: [9,14],
    miniatureBias: !0,
    id: "action_head_input",
    activationFunction: Tanh
});
actionHead.layers.second = new DenseLayer({
    input: actionHead.layers.input.getSequence(),
    weightDimensions: [14,14],
    miniatureBias: !0,
    id: "action_head_second",
    activationFunction: Tanh
});
actionHead.layers.third = new DenseLayer({
    input: actionHead.layers.second.getSequence(),
    weightDimensions: [14,14],
    miniatureBias: !0,
    id: "action_head_second",
    activationFunction: Tanh
});
actionHead.layers.output = new ScaledDenseLayer({
    input: actionHead.layers.third.getSequence(),
    weightDimensions: [14,1],
    miniatureBias: !0,
    id: "action_head_output",
    scale: 24,
    activationFunction: Sigmoid
});
let compiledActionHead = generator.compile({
    className: "Action",
    inputMatrix: actionHead.input,
    sequence: actionHead.layers.output.getSequence()
});
let optimizableWeights = [];
for(let layer of [...Object.values(encoder.layers), ...Object.values(actionHead.layers) , ...Object.values(movementHead.layers)]){
    optimizableWeights.push(...layer.getOptimizableReferences());
}
let optimizableWeightCount = 0;
for(let weight of optimizableWeights){
    optimizableWeightCount += weight.numElements();
}
const population  = new Population({
    gene_keys: Object.keys(new Array(optimizableWeightCount).fill(0))
});




javaify.outputFile(
    {
        compilation: compiledEncoder,
        outputDirectory: "./battlecode25/java/src/tester"
    }
);
javaify.outputFile({
    compilation: compiledMovementHead,
    outputDirectory: "./battlecode25/java/src/tester"
});
javaify.outputFile({
    compilation: compiledActionHead,
    outputDirectory: "./battlecode25/java/src/tester"
});
let {compiledFunctionInput, compiledReferenceCode, mapLocationMatrix} = javaify.compileEncoderInput({
    radius: 2
});
console.log(compiledFunctionInput);
console.log(compiledReferenceCode);
console.log(javaify.compileActionSwitch({
    mapLocationMatrix,
    labelName: "action_head",
    inputVariable: `${compiledActionHead.className}.${compiledActionHead.resultMatrix.references[0][0]}`
}).compiledString + javaify.compiledMoveDirection({
    labelName: "movement_head",
    inputVariable: `${compiledMovementHead.className}.${compiledMovementHead.resultMatrix.references[0][0]}`
}).compiledString);

