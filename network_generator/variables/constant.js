const { Matrix } = require("./matrix");

class ConstantMatrix extends Matrix{
    constructor({
        dimensions,
        constant
    }){
        super({
            dimensions: dimensions,
            shouldGenerateReferences: !1,
            randomInitialization: !1
        });
        this.overwriteReferences(this.references, constant);
    }
    overwriteReferences(references, value){
        for(let index in references){
            if(typeof references[index] != "object"){
                references[index] = value;
                continue;
            }
            this.overwriteReferences(references[index], value);
        }
    }
}
module.exports = {
    ConstantMatrix
}