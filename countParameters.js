const { Javaify } = require("./javaify/javaify");
const {Generator} = require("./network_generator/compiler/generator");
// Change the model import to get the parameter counts
const {models} = require("./model_definitions");
const fs = require("fs");
const javaify = new Javaify({
    packageName: "not_used",
    generator: new Generator()
});
let optimizableParameters = 0;
for(let model of models){
    let {optimizable} = javaify.computeIntermediateModel(model);
    for(let matrix of optimizable){
        optimizableParameters += matrix.numElements();
    }
}
console.log(`The models have a sum total of ${optimizableParameters} optimizable parameters`);


