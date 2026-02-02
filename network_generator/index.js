const { Add } = require("./operators/add");
const { AddLayer } = require("./operators/addLayer");
const { Convolution3D } = require("./operators/convolution");
const { Equals } = require("./operators/equals");
const { Expand } = require("./operators/expand");
const { Hadamard } = require("./operators/hadamard");
const { Reshape } = require("./operators/reshape");
const { Subtract } = require("./operators/subtract");
const { Transpose } = require("./operators/transpose");
const { ZeroPad } = require("./operators/zeropad");
const { Sigmoid } = require("./sequences/sigmoid");
const { FilterMatrix } = require("./variables/filter");
const { Matrix } = require("./variables/matrix"),
    { multiplyMatrices, addMatrices, subtractMatrices, hadamardProduct, reshapeMatrix, convolution3D, traverse, reshapeMatrix3D, transposeArray, addLayer, expandMatrix, zeropadMatrix, sigmoidActivation, zeropad3DMatrix} = require("./util"),
    { Multiply } = require("./operators/multiply"),
    { Sequence } = require("./sequences/sequence"),
    { Generator } = require("./compiler/generator");
const { ReshapeMatrix } = require("./variables/reshape");
const { TransposeMatrix } = require("./variables/transpose");
let inputMatrix = new Matrix({
    dimensions: [4,4],
    id: "input",
    shouldGenerateReferences: !1
}
);
let weight = new Matrix({
    dimensions: [4,4],
    id: "weight"
});
let bias = new Matrix({
    dimensions: [1,4],
    id: "bias"
});
let generator = new Generator();
/*
let generatedClass = generator.compile({
    className: "Tester",
    inputMatrix: inputMatrix,
    sequence: new Sigmoid(inputMatrix, new Multiply(), weight, new Add(), new Sequence(weight, new Expand(), bias))
}).compiledClass;
*/
let compiled = generator.compileSequence(
    new Sequence(
        new Matrix({
            dimensions: [1,2,3]
        }),
        new Reshape(),
        new ReshapeMatrix({
            dimensions: [1,1,6]
        })
    )
);
//console.log(bias.matrix, weight.matrix)
//console.log(expandMatrix(bias.matrix, weight.matrix))
//console.log(inputMatrix.matrix.flat(Infinity), generatedClass);
//console.log(sigmoidActivation(addMatrices(multiplyMatrices(inputMatrix.matrix, weight.matrix), expandMatrix(weight.matrix, bias.matrix))));
//console.log(multiplyMatrices(expandMatrix(a.matrix, b.matrix), a.matrix));
