const { ResultMatrix } = require("../variables/result");
const { Operator } = require("./operator")
class Multiply extends Operator {
    constructor() {
        super(Operator.OperatorTypes.MULTIPLY);
    }
    static compile(a, b) {
        /**
         * Taken from the version on stack overflow
         */
        // Matrix result is MxP for MxN and NxP
        let resultMatrix = new ResultMatrix({
            dimensions: [a.dimensions[0], b.dimensions[1]]
        });
        let compiledString = "";
        for (let i = 0; i < a.dimensions[0]; i++) {
            for (let j = 0; j < b.dimensions[1]; j++) {
                let sum = [];
                for (let k = 0; k < a.dimensions[1]; k++) {
                    if(a.references[i][k] == "0" || b.references[k][j] == "0") continue;
                    sum.push(`(${a.references[i][k]} * ${b.references[k][j]})`);
                }
                compiledString += `let ${resultMatrix.references[i][j]} = ${sum.join("+")};`;
            }
        }
        return {
            compiledString,
            resultMatrix
        };
    }
}
module.exports = {
    Multiply
}