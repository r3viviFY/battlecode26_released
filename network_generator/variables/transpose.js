const {Matrix} = require("./matrix");
class TransposeMatrix extends Matrix{
    constructor(){
        super({
            dimensions:[1,1,1],
            shouldGenerateReferences: false
        })
    }
}
module.exports = {
    TransposeMatrix
}