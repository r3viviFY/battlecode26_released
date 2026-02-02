const { Convolution3D } = require("../operators/convolution");
const { ZeroPad3D } = require("../operators/zeropad3D");
const { Sequence } = require("../sequences/sequence");
const {Tanh} = require("../sequences/tanh");
const {Sigmoid} = require("../sequences/sigmoid");
const { FilterMatrix } = require("../variables/filter");
const { Layer } = require("./layer");
const {Matrix} = require("../variables/matrix");
const {Add} = require("../operators/add");
const {Hadamard} = require("../operators/hadamard");
const {Equals} = require("../operators/equals");
const {Break} = require("../operators/break");

class ConvLSTM3D extends Layer {
    /**
     * https://arxiv.org/pdf/1506.04214
     * ^ Implements this but switches things around, also has fully fledged biases
     */
    constructor({
        input, kernelDimensions, name = null
    }) {
        super(input, Layer.LayerTypes.CONVLSTM3D, name);
        // Check that our input is three dimensional
        if (!(kernelDimensions instanceof Array) || kernelDimensions.length != 3) throw "Please provide a three dimensional kernel";
        if (this.inputMatrix.dimensions.length != 3) throw "Please provide a three dimensional matrix as the input";
        // Check if any of the kernel dimensions are larger than the input
        for (let index in this.inputMatrix.dimensions) {
            if (kernelDimensions[index] > this.inputMatrix.dimensions[index]) throw "Kernel dimensions cannot be larger than input dimensions";
        }
        this.kernelDimensions = kernelDimensions;
        this.outputDimensions = [
            this.inputMatrix.dimensions[0] - this.kernelDimensions[0] + 1,
            this.inputMatrix.dimensions[1] - this.kernelDimensions[1] + 1,
            this.inputMatrix.dimensions[2] - this.kernelDimensions[2] + 1
        ]
        // We redefine the inputmatrix to ENSURE that all references are correct
        this.inputMatrix = new Matrix({
            dimensions: [...this.inputMatrix.dimensions],
            shouldGenerateReferences: !1,
            randomInitialization: !1,
            id: `${this.name}_I`
        });
        // We add it to the memory matrixes to ensure that it gets defined
        this.memoryMatrixes.input_matrix = this.inputMatrix
        // Define our memory matrixes
        this.memoryMatrixes.hidden_state = new Matrix({
            dimensions: [...this.outputDimensions],
            shouldGenerateReferences: !1,
            randomInitialization: !1,
            id: `${this.name}_HS`
        });
        this.memoryMatrixes.cell_state = new Matrix({
            dimensions: [...this.outputDimensions],
            shouldGenerateReferences: !1,
            randomInitialization: !1,
            id: `${this.name}_CS`
        });
        // Define our optimizable matrixes
        this.optimizableMatrixes.input_gate_input_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_IG_IW`
        });
        this.optimizableMatrixes.input_gate_hidden_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_IG_HW`
        });
        this.optimizableMatrixes.input_gate_cell_weight = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_IG_CW`
        });
        this.optimizableMatrixes.input_gate_bias = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_IG_B`
        });
        this.optimizableMatrixes.forget_gate_input_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_FG_IW`
        });
        this.optimizableMatrixes.forget_gate_hidden_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_FG_HW`
        });
        this.optimizableMatrixes.forget_gate_cell_weight = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_FG_CW`
        });
        this.optimizableMatrixes.forget_gate_bias = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_FG_B`
        });
        // This isn't an actual gate but this makes sense for assigning cell state
        this.optimizableMatrixes.assignment_gate_input_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_AG_IW`
        });
        this.optimizableMatrixes.assignment_gate_hidden_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_AG_HW`
        });
        this.optimizableMatrixes.assignment_gate_bias = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_AG_B`
        });
        this.optimizableMatrixes.output_gate_input_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_OG_IW`
        });
        this.optimizableMatrixes.output_gate_hidden_weight = new FilterMatrix({
            dimensions: this.kernelDimensions,
            id: `${this.name}_OG_HW`
        });
        this.optimizableMatrixes.output_gate_cell_weight = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_OG_CW`
        });
        this.optimizableMatrixes.output_gate_bias = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_OG_B`
        });
        // Define our input gate we use the resulting matrix to prevent repeated compilation of the same thing
        this.inputGate = new Sigmoid(
            new Sequence(this.inputMatrix, new Convolution3D(), this.optimizableMatrixes.input_gate_input_weight),
            new Add(),
            new Sequence(
                new Sequence(
                    this.memoryMatrixes.hidden_state,
                    new ZeroPad3D(),
                    this.inputMatrix
                ),
                new Convolution3D(),
                this.optimizableMatrixes.input_gate_hidden_weight),
            new Add(),
            new Sequence(
                this.optimizableMatrixes.input_gate_cell_weight, new Hadamard(), this.memoryMatrixes.cell_state
            ),
            new Add(),
            this.optimizableMatrixes.input_gate_bias
        );
        // Forget gate is identical to input gate
        this.forgetGate = new Sigmoid(
            new Sequence(this.inputMatrix, new Convolution3D(), this.optimizableMatrixes.forget_gate_input_weight),
            new Add(),
            new Sequence(new Sequence(
                this.memoryMatrixes.hidden_state,
                new ZeroPad3D(),
                this.inputMatrix
            ), new Convolution3D(), this.optimizableMatrixes.forget_gate_hidden_weight),
            new Add(),
            new Sequence(
                this.optimizableMatrixes.forget_gate_cell_weight, new Hadamard(), this.memoryMatrixes.cell_state
            ),
            new Add(),
            this.optimizableMatrixes.forget_gate_bias
        );
        // This is a sequence that represents the assignment of equals
        this.cell_state = new Sequence(
            this.memoryMatrixes.cell_state,
            new Equals(),
            new Sequence(
                new Sequence(this.forgetGate, new Hadamard(), this.memoryMatrixes.cell_state),
                new Add(),
                new Sequence(
                    this.inputGate,
                    new Hadamard(),
                    new Tanh(
                        new Sequence(this.inputMatrix, new Convolution3D(), this.optimizableMatrixes.assignment_gate_input_weight),
                        new Add(),
                        new Sequence(new Sequence(
                            this.memoryMatrixes.hidden_state,
                            new ZeroPad3D(),
                            this.inputMatrix
                        ), new Convolution3D(), this.optimizableMatrixes.assignment_gate_hidden_weight),
                        new Add(),
                        this.optimizableMatrixes.assignment_gate_bias
                    )
                )
            ));
        // Define our output gate
        this.outputGate = new Sigmoid(
            new Sequence(this.inputMatrix, new Convolution3D(), this.optimizableMatrixes.output_gate_input_weight),
            new Add(),
            new Sequence(new Sequence(
                this.memoryMatrixes.hidden_state,
                new ZeroPad3D(),
                this.inputMatrix
            ), new Convolution3D(), this.optimizableMatrixes.output_gate_hidden_weight),
            new Add(),
            new Sequence(
                this.optimizableMatrixes.output_gate_cell_weight, new Hadamard(), this.cell_state
            ),
            new Add(),
            this.optimizableMatrixes.output_gate_bias
        );
        // We insert the input matrix or sequence to ensure everything is defined this then allows for all inputMatrix references to be defined as well
        this.sequence = new Sequence(this.inputMatrix, new Equals(), input,
            new Break(),
            this.memoryMatrixes.hidden_state,
            new Equals(),
            new Sequence(
                this.outputGate, new Hadamard(), new Tanh(this.memoryMatrixes.cell_state)
            )
        );
    }
}
module.exports = {
    ConvLSTM3D
}