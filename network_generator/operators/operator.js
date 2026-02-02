const { ConstantMatrix } = require("../variables/constant");
const { Matrix } = require("../variables/matrix");
const { ResultMatrix } = require("../variables/result");


class Operator{
    /**
     * The base class to represent an matrix operation
     */
    static OperatorTypes = {}
    constructor(type){
        if(Operator.OperatorTypes[type] == undefined) throw "Please provide a valid type";
        this.type = type;
    }
    static invalidConsequentMessage = "Expected a regular matrix or resultant matrix to postcede the operator";
    static expectedConsequent(a){
        /**
         * This function is to be overriden for special operators that require special consequents not covered by is matrix
         */
        return a instanceof Matrix || a instanceof ResultMatrix || a instanceof ConstantMatrix
    }
    static overwriteReferences(a, func){
        for(let y in a.references){
            for(let x in a.references[y]) a.references[y][x] = func(y,x);
        }
    }
    static compile(){
        throw "This function needs to be overridden"
    }
}
Operator.OperatorTypes[Operator.OperatorTypes[0] = "MULTIPLY"] = 0;
Operator.OperatorTypes[Operator.OperatorTypes[1] = "ADD"] = 1;
Operator.OperatorTypes[Operator.OperatorTypes[2] = "SUB"] = 2;
Operator.OperatorTypes[Operator.OperatorTypes[3] = "HADAMARD"] = 3;
Operator.OperatorTypes[Operator.OperatorTypes[4] = "RESHAPE"] = 4;
Operator.OperatorTypes[Operator.OperatorTypes[5] = "CONVOLUTION3D"] = 5;
Operator.OperatorTypes[Operator.OperatorTypes[6] = "TRANSPOSE"] = 6;
Operator.OperatorTypes[Operator.OperatorTypes[7] = "FLATTEN"] = 7;
Operator.OperatorTypes[Operator.OperatorTypes[8] = "ADDLAYER"] = 8;
Operator.OperatorTypes[Operator.OperatorTypes[9] = "EXPAND"] = 9;
Operator.OperatorTypes[Operator.OperatorTypes[10] = "ZEROPAD"] = 10;
Operator.OperatorTypes[Operator.OperatorTypes[11] = "EQUALS"] = 11;
// This functions as a break in the flow basically allows us to write one expression have it evaluated and start a new expression without inheriting the old expression
Operator.OperatorTypes[Operator.OperatorTypes[12] = "BREAK"] = 12;
Operator.OperatorTypes[Operator.OperatorTypes[13] = "ZEROPAD3D"] = 13;

module.exports = {
    Operator,
}