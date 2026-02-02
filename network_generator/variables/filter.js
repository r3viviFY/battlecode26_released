const {Matrix} = require("./matrix");
class FilterMatrix extends Matrix{
    constructor({
        dimensions, 
        id = null
    }){
        super({
            dimensions: dimensions,
            id: id,
            shouldGenerateReferences: !0
        })
    }
}
module.exports = {
    FilterMatrix
}