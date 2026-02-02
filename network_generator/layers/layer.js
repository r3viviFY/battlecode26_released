const { Generator } = require("../compiler/generator");
const { Sequence } = require("../sequences/sequence");

class Layer{
    static LayerTypes = {};
    static LAYER_NAME_ID = 0;
    static SEEN_NAMES = new Set();
    constructor(inputMatrix, type, name){
        if(Layer.LayerTypes[type] == undefined) throw "Layer must be a valid type";
        /* If the input matrix is a sequence we compile it to get the resultMatrix generators probably need to be refactored to static class
         We do this because the idea is for each layer to not be nested aka confusing archectiture.
        */
        if(inputMatrix instanceof Sequence){
             inputMatrix = new Generator().compileSequence(inputMatrix).resultMatrix;
        }
        // We check if the inputmatrix allows for references to be generated
        if(inputMatrix.shouldGenerateReferences) throw "The input matrix must not generate references, this is to prevent repeated compilations";
        this.inputMatrix = inputMatrix;
        this.optimizableMatrixes = {};
        this.memoryMatrixes = {};
        this.sequence = null;
        this.type = type;
        this.name = name == null ? `L${Layer.LAYER_NAME_ID++}` : name;
        if(Layer.SEEN_NAMES.has(this.name)) throw "Cannot have duplicate names for layers as this will cause unwanted behaviour";
        Layer.SEEN_NAMES.add(this.name);
    }
    static resetSeen(){
        Layer.SEEN_NAMES.clear();
    }
    hasTwoDimensionalInput(){
        /**
         * Checks if our input is two dimensional
         */
        if(this.inputMatrix.dimensions.length == 2) return;
        throw "The input matrix must have only two dimensions MxN";
    }
    getOptimizableReferences(){
        return Object.values(this.optimizableMatrixes);
    }
    getMemoryReferences(){
        return Object.values(this.memoryMatrixes);
    }
    getSequence(){
        return this.sequence;
    }

}
Layer.LayerTypes[Layer.LayerTypes["RESHAPE"] = 3] = "RESHAPE"
Layer.LayerTypes[Layer.LayerTypes["CONVLSTM3D"] = 2] = "CONVLSTM3D";
Layer.LayerTypes[Layer.LayerTypes["LSTM"] = 1] = "LSTM";
Layer.LayerTypes[Layer.LayerTypes["DENSE"] = 0] = "DENSE";
Layer.LayerTypes[Layer.LayerTypes["CONVOLUTION3D"] = 0] = "CONVOLUTION3D";
module.exports = {
    Layer
}