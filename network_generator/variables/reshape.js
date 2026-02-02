const { Matrix } = require("./matrix");
class ReshapeMatrix extends Matrix {
    constructor({ dimensions, id = null }) {
        super({
            dimensions: dimensions,
            id: id,
            randomInitialization: false,
            shouldGenerateReferences: false
        });
    }
}
module.exports = {
    ReshapeMatrix
}