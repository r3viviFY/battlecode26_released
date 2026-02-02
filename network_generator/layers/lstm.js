const { Add } = require("../operators/add");
const { Break } = require("../operators/break");
const { Equals } = require("../operators/equals");
const { Expand } = require("../operators/expand");
const { Hadamard } = require("../operators/hadamard");
const { Multiply } = require("../operators/multiply");
const { Sequence } = require("../sequences/sequence");
const { Sigmoid } = require("../sequences/sigmoid");
const { Tanh } = require("../sequences/tanh");
const { Matrix } = require("../variables/matrix");
const { Layer } = require("./layer");

class LSTMLayer extends Layer {
    /**
     * Implementation follows the one covered in https://arxiv.org/pdf/1506.04214 except input can be 2D
     */
    constructor({
        input,
        name = null,
        weightDimensions,
        miniatureBias = !1,
        horizontalBiasAxis = !0
    }) {
        super(input, Layer.LayerTypes.LSTM, name);
        // Check input size
        this.hasTwoDimensionalInput();
        // Check that our weights are valid
        if (!(weightDimensions instanceof Array) || weightDimensions.length != 2) throw "Please provide an array indicating the dimensions of the the weights, must have a length of two";
        // Check that the weight dimensions and the input dimensions match for matrix multiplication
        if (this.inputMatrix.dimensions[0] != weightDimensions[1]) throw "The column and rows must match for the weight to the input aka MxN (The weight matrix) and NxP (The input matrix) the two N's must be equal";
        this.weightDimensions = weightDimensions;
        // We redefine the inputmatrix to ENSURE that all references are correct
        this.inputMatrix = new Matrix({
            dimensions: [...this.inputMatrix.dimensions],
            shouldGenerateReferences: !1,
            randomInitialization: !1,
            id: `${this.name}_I`
        });
        // We add it to the memory matrixes to ensure that it gets defined
        this.memoryMatrixes.input_matrix = this.inputMatrix
        // Output dimension sizing
        this.outputDimensions = [this.weightDimensions[0], this.inputMatrix.dimensions[1]];
        // Construct the dimensions for each of our biases
        this.biasDimensions = [...this.outputDimensions];
        // Change the dimension depending on the bias, this means that ALL the biases are treated like this
        miniatureBias && (horizontalBiasAxis ? (this.biasDimensions[0] = 1) : (this.biasDimensions[1] = 1));
        // Create a lambda to return the appropriate bias
        let getBias = (bias) => miniatureBias ? new Sequence(bias, new Expand(), new Matrix({
            dimensions: [...this.outputDimensions],
            shouldGenerateReferences: !1
        })) : bias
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
        this.optimizableMatrixes.input_gate_input_weight = new Matrix({
            dimensions: weightDimensions,
            id: `${this.name}_IG_IW`
        });
        this.optimizableMatrixes.input_gate_hidden_weight = new Matrix({
            dimensions: new Array(2).fill(this.outputDimensions[0]),
            id: `${this.name}_IG_HW`
        });
        this.optimizableMatrixes.input_gate_cell_weight = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_IG_CW`
        });
        this.optimizableMatrixes.input_gate_bias = new Matrix({
            dimensions: [...this.biasDimensions],
            id: `${this.name}_IG_B`
        });
        this.optimizableMatrixes.forget_gate_input_weight = new Matrix({
            dimensions: weightDimensions,
            id: `${this.name}_FG_IW`
        });
        this.optimizableMatrixes.forget_gate_hidden_weight = new Matrix({
            dimensions: new Array(2).fill(this.outputDimensions[0]),
            id: `${this.name}_FG_HW`
        });
        this.optimizableMatrixes.forget_gate_cell_weight = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_FG_CW`
        });
        this.optimizableMatrixes.forget_gate_bias = new Matrix({
            dimensions: [...this.biasDimensions],
            id: `${this.name}_FG_B`
        });
        // This isn't an actual gate but this makes sense for assigning cell state
        this.optimizableMatrixes.assignment_gate_input_weight = new Matrix({
            dimensions: weightDimensions,
            id: `${this.name}_AG_IW`
        });
        this.optimizableMatrixes.assignment_gate_hidden_weight = new Matrix({
            dimensions: new Array(2).fill(this.outputDimensions[0]),
            id: `${this.name}_AG_HW`
        });
        this.optimizableMatrixes.assignment_gate_bias = new Matrix({
            dimensions: [...this.biasDimensions],
            id: `${this.name}_AG_B`
        });
        this.optimizableMatrixes.output_gate_input_weight = new Matrix({
            dimensions: weightDimensions,
            id: `${this.name}_OG_IW`
        });
        this.optimizableMatrixes.output_gate_hidden_weight = new Matrix({
            dimensions: new Array(2).fill(this.outputDimensions[0]),
            id: `${this.name}_OG_HW`
        });
        this.optimizableMatrixes.output_gate_cell_weight = new Matrix({
            dimensions: [...this.outputDimensions],
            id: `${this.name}_OG_CW`
        });
        this.optimizableMatrixes.output_gate_bias = new Matrix({
            dimensions: [...this.biasDimensions],
            id: `${this.name}_OG_B`
        });
        // Define our input gate we use the resulting matrix to prevent repeated compilation of the same thing
        this.inputGate = new Sigmoid(
            new Sequence(this.optimizableMatrixes.input_gate_input_weight, new Multiply(), this.inputMatrix),
            new Add(),
            new Sequence(this.optimizableMatrixes.input_gate_hidden_weight, new Multiply(), this.memoryMatrixes.hidden_state),
            new Add(),
            new Sequence(
                this.optimizableMatrixes.input_gate_cell_weight, new Hadamard(), this.memoryMatrixes.cell_state
            ),
            new Add(),
            getBias(this.optimizableMatrixes.input_gate_bias)
        );
        // Forget gate is identical to input gate
        this.forgetGate = new Sigmoid(
            new Sequence(this.optimizableMatrixes.forget_gate_input_weight, new Multiply(), this.inputMatrix),
            new Add(),
            new Sequence(this.optimizableMatrixes.forget_gate_hidden_weight, new Multiply(), this.memoryMatrixes.hidden_state),
            new Add(),
            new Sequence(
                this.optimizableMatrixes.forget_gate_cell_weight, new Hadamard(), this.memoryMatrixes.cell_state
            ),
            new Add(),
            getBias(this.optimizableMatrixes.forget_gate_bias)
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
                        new Sequence(this.optimizableMatrixes.assignment_gate_input_weight, new Multiply(), this.inputMatrix),
                        new Add(),
                        new Sequence(this.optimizableMatrixes.assignment_gate_hidden_weight, new Multiply(), this.memoryMatrixes.hidden_state),
                        new Add(),
                        getBias(this.optimizableMatrixes.assignment_gate_bias)
                    )
                )
            ));
        // Define our output gate
        this.outputGate = new Sigmoid(
            new Sequence(this.optimizableMatrixes.output_gate_input_weight, new Multiply(), this.inputMatrix),
            new Add(),
            new Sequence(this.optimizableMatrixes.output_gate_hidden_weight, new Multiply(), this.memoryMatrixes.hidden_state),
            new Add(),
            new Sequence(
                this.optimizableMatrixes.output_gate_cell_weight, new Hadamard(), this.cell_state
            ),
            new Add(),
            getBias(this.optimizableMatrixes.output_gate_bias)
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
    LSTMLayer
}