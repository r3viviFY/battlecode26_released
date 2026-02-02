const { transposeArray } = require("../util");
const { Matrix } = require("../variables/matrix");
const { ResultMatrix } = require("../variables/result");
const {Operator} = require("./operator");
class Expand extends Operator{
    constructor(){
        super(Operator.OperatorTypes.EXPAND);
    }
    static compile(a,b){
        // We do this because it's easier to work with row centric arrays
        let transposedFiller = !1,
        resultMatrix = new ResultMatrix({
            dimensions: [...b.dimensions]
        });
        resultMatrix.clearReferences();
        // We convert a and b into a transposed array of there references
        a.dimensions[0] != 1 && (a = transposeArray(a.references), b = transposeArray(b.references), transposedFiller = !0);
        for(let i in (transposedFiller ? b : b.references)) resultMatrix.references.push(transposedFiller ? a[0] : a.references[0]);
        // If we transposed the original references we do it again to get back the original dimensions
        transposedFiller && (resultMatrix.references = transposeArray(resultMatrix.references));
        return {
            compiledString: "",
            resultMatrix
        }
    }
};
module.exports = {
    Expand
}