const { Matrix } = require("./variables/matrix");

function multiplyMatrices(m1, m2) {
    /**
     * Function given courtesy of https://stackoverflow.com/questions/27205018/multiply-2-matrices-in-javascript
     */
    var result = [];
    for (var i = 0; i < m1.length; i++) {
        result[i] = [];
        for (var j = 0; j < m2[0].length; j++) {
            var sum = 0;
            for (var k = 0; k < m1[0].length; k++) {
                sum += m1[i][k] * m2[k][j];
            }
            result[i][j] = sum;
        }
    }
    return result;
}
function computeResultantSingle(a, operation){
    let resultant = [];
    for(let index in a){
        if(typeof a[index] != "object"){
            resultant.push(operation(a[index]));
            continue;
        }
        resultant.push(computeResultantSingle(a[index], operation));
    }
    return resultant;
}
function identityActivation(a){
    return computeResultantSingle(a, (x)=>x);
}
function binaryStepActivation(a){
    return computeResultantSingle(a, (x)=> x < 0 ? 0 : 1);
}
function sigmoidActivation(a){
    return computeResultantSingle(a, (x)=>(1 / (1 + Math.exp(-x))))
}
function tanhActivation(a){
    return computeResultantSingle(a, (x)=>Math.tanh(x));
}
function softsignActivation(a){
    return computeResultantSingle(a, (x)=>(x / (1 + Math.abs(x))))
}
function reluActivation(a){
    return computeResultantSingle(a, (x)=>Math.max(0, x))
}
function softplusActivation(a){
    return computeResultantSingle(a, (x)=>Math.log(1 + Math.exp(x)))
}
function eluActivation(a, alpha = 1){
    return computeResultantSingle(a, (x)=> x > 0 ? x : alpha * (Math.expm1(x)))
}
function seluActivation(a){
    return 1.0507 * eluActivation(a, 1.67326)
}
function preluActivation(a, alpha){
    return computeResultantSingle(a, (x)=>x < 0 ? alpha * x : x);
}
function leakyReluActivation(a){
    return preluActivation(a, 0.01);
}
function siluActivation(a){
    return computeResultantSingle(a, (x)=> (x/(1 + Math.exp(-x))));
}
function elishActivation(a){
    return computeResultantSingle(a, (x)=> x < 0 ? (Math.expm1(x))/(1 + Math.exp(-x)) : (x / (1 + Math.exp(-x))));
}
function guassianActivation(a){
    return computeResultantSingle(a, (x)=> Math.exp(-(x ** 2)))
}
function computeResultant(a, b, operation) {
    /**
     * The base recursive function for computing operations on identical matrixes
     */
    if (a.length != b.length) throw "Matrix shapes are not equal";
    let resultant = [];
    for (let index in a) {
        if (typeof a[index] != "object") {
            resultant.push(operation(a[index], b[index]))
            continue;
        }
        resultant.push(computeResultant(a[index], b[index], operation));
    }
    return resultant;
}
function addMatrices(a, b) {
    /**
     * Function to add ND matrixes together recursively
     */
    return computeResultant(a, b, (x, y) => x + y);
}
function subtractMatrices(a, b) {
    /**
     * Function to subtract ND matrixes together recursively
     */
    return computeResultant(a, b, (x, y) => x - y);
}
function hadamardProduct(a, b) {
    /**
     * Function to compute the hadamardProduct ND matrixes together recursively
     */
    return computeResultant(a, b, (x, y) => x * y);
}
function fillMatrix(a, b) {
    /**
     * Fills a matrix with dimensions of b with the values of the one dimension matrix a recursively let's GOOO
     */
    let result = [];
    for (let index in b) {
        if (typeof b[index] != "object") {
            result.push(a[index]);
            continue;
        }
        let sliceStep = index * b[index].length;
        result.push(fillMatrix(a.slice(sliceStep, sliceStep + b[index].length), b[index]))
    }
    return result;
}
function reshapeMatrix(a, b) {
    /**
     * Reshapes a matrix of a to the dimensions of b this only works for 2D matrixes NOT 3D
     */
    // We first flatten the matrix than pass it in
    flattenedMatrix = a.flat(Infinity);
    return fillMatrix(flattenedMatrix, b);

}
function reshapeMatrix3D(a, b) {
    /**
     * Should reshape ND matrixes to the dimensions of b if it is 3D
     */
    return fillMatrix3D(a.flat(Infinity), b);
}
function fillMatrix3D(a, b, coordinates = [], matrix_dimensions = []) {
    /**
     * Creates a new matrix with dimensions of b from the one dimensional vector a
     */
    let results = [];
    for (let index in b) {
        if (typeof b[index] != "object") {
            // Converts existing strings into numbers
            let [z, y, x] = [...coordinates, index].map(i=>parseInt(i));
            // if y is undefined set it to zero
            y ??= 0;
            // if x is undefined set it to zero
            x ??= 0;
            // extract our array sizes
            let [channels, height, width] = [...matrix_dimensions, b.length].map(i => parseInt(i));
            // If our height is undefined set our channels to one 
            height ?? (channels = 1)
            // If our width is undefined set everything else to one
            width ?? (height = 1);
            // Push our results
            results.push(a[z * channels + y * height + x]);
            // Continue the loop
            continue;
        }
        results.push(fillMatrix3D(a, b[index], [...coordinates, index], [...matrix_dimensions, b.length]));
    }
    return results;

}
function traverse(a, ...args) {
    for (let index in a) {
        if (typeof a[index] != "object") {
            console.log(args, index)
        }
        traverse(a[index], ...[...args, index])
    }
}
function transposeArray(a) {
    /**
     * Transposes the row elements to columns and columns to rows
     */
    let newMatrix = new Matrix({
        dimensions: [a[0].length, a.length],
    }).matrix;
    for (let y in newMatrix) {
        for (let x in newMatrix[y]) {
            newMatrix[y][x] = a[x][y];
        }
    }
    return newMatrix;

}
function traverseConvolution(a, { zStart, yStart, xStart, zBound, yBound, xBound }, ...args) {
    let results = [];
    for (let index in a) {
        let [z, y, x] = [...args, index];
        // If we have reached the boundary conditions break out of the loop because we are no longer looking at them
        if (z >= zBound || y >= yBound || x >= xBound) break;
        else if (z < zStart || y < yStart || x < xStart) continue;
        if (typeof a[index] != "object") {
            results.push(a[index]);
            continue;
        }
        results.push(...traverseConvolution(a[index], { zStart, yStart, xStart, zBound, yBound, xBound }, ...[...args, index]));
    }
    return results
}
function convolution3D(a, b) {
    /**
     * 3D convolution has a seperate process a is the matrix to apply the operation while b is the 3D kernel that is square because oh my god I'm not figuring out 3D convolutions for rectangles
     * https://penny-xu.github.io/blog/convolution-is-matrixmultiplication
     * We also expect the array's in the form of Channels x H x W
     */
    // Get the channels in our original array
    let C = a.length;
    // Get the channels in our kernel
    let CK = b.length;
    // Get the Height of the original array
    let H = a[0].length;
    // Get the Height of the kernel
    let HK = b[0].length;
    // Get the Width of the original array
    let W = a[0][0].length;
    // Get the width of the kernel
    let WK = b[0][0].length;
    // Flatten the kernel into a 1x(NxMxP) matrix
    let reshapedKernel = [b.flat(Infinity)];
    // Compute upper bound for x variable this is how far our convolution can slide this is essentially (W - WK + 1) when we are applying it to zero based loops;
    let xUpper = (W - WK + 1);
    // Compute upper bound for y variables 
    let yUpper = (H - HK + 1);
    // Compute upper bound for z variables
    let zUpper = (C - CK + 1);
    // Determine second matrix column size of (C - CK + 1) x (H - HK + 1) x (W - WK + 1) this is used for the column number in the 2D array
    let columnSize = zUpper * yUpper * xUpper;
    // Determine second matrix row size
    let rowSize = WK * HK * CK;
    // Create a row column matrix
    let matrix = [];
    // Fill the matrix in the manner of row column
    for (let z = 0; z < zUpper; z++) {
        for (let y = 0; y < yUpper; y++) {
            for (let x = 0; x < xUpper; x++) {
                matrix.push(traverseConvolution(a, {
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
    // Transpose the matrix to row to column
    matrix = transposeArray(matrix);
    // Apply matrix multiplication to get output
    let convolutionResult = multiplyMatrices(reshapedKernel, matrix);
    // Reshape the output to match our expected output shape
    return reshapeMatrix3D(convolutionResult, new Matrix({
        dimensions: [zUpper, yUpper, xUpper]
    }).matrix);
}
function convolution2D(a, b) {
    /**
     * 2D convolution is more difficult to manage so that's why I didn't implement it lmao hehehehe
     */
}
function addLayer(a, b){
    /**
     * Adds a layer aka it makes the channel bigger by one or row bigger by one
     */
    a = structuredClone(a);
    a.push(b);
    return a;
}
function expandMatrix(a, b){
    /**
     * Expands a 2D matrix in either 1xP or Px1 to create a new matrix with NxP form or PxN depending on the input
     * A expands to the size of B
     */
    let transposed = !1;
    a.length != 1 && (a = transposeArray(a), b = transposeArray(b), transposed = !0);
    let result = [];
    for(let i in b){
        result.push(a[0])
    }
    return transposed ? transposeArray(result) : result   
}
function exchangePadRows(a,b){
    /**
     * Pads an array with the rows required to match the orignal arrays size by alternating adding zero padding to the top and bottom of the array
     */
    let first = !0
    a = structuredClone(a);
    while(a.length < b.length){
        (first = !first) ? a.unshift(new Array(a[0].length).fill(0)) : a.push(new Array(a[0].length).fill(0))
    }
    return a;
}
function exchangePadMatrix(a,b){
    /**
     * Pads the matrix channel of a three dimensional matrix with zeroes call this after the rows and columns have been padded
     */
    let first = !0
    a = structuredClone(a);
    while(a.length < b.length){
        (first = !first) ? a.unshift(new Array(a[0].length).fill(new Array(a[0][0].length).fill(0))) : a.push(new Array(a[0].length).fill(new Array(a[0][0].length).fill(0)))
    }
    return a;
}
function zeropadMatrix(a,b){
    /**
     * Zeropad a 2D array to the dimensions of the second array
     */
    a.length < b.length  && (a = exchangePadRows(a, b));
    a[0].length < b[0].length && (a = transposeArray(exchangePadRows(transposeArray(a), transposeArray(b))))
    return a;
}
function zeropad3DMatrix(a,b){
    /**
     * Zeropads a 3D matrix to the dimensions of the second matrix
     */
    a = structuredClone(a);
    for(let i in a){
        a[i] = zeropadMatrix(a[i], b[i]);
    }
    return exchangePadMatrix(a, b);
}
module.exports = {
    multiplyMatrices,
    addMatrices,
    subtractMatrices,
    hadamardProduct,
    reshapeMatrix,
    fillMatrix,
    convolution3D,
    traverse,
    reshapeMatrix3D,
    transposeArray,
    traverseConvolution,
    addLayer,
    expandMatrix,
    zeropadMatrix,
    sigmoidActivation,
    zeropad3DMatrix
}