const {Evaluator} = require("./evaluater/evaluater");
const evaluation = new Evaluator({});
//evaluation.loadCheckpoint("./generations/58.json");
(async ()=>{
await evaluation.run();
})();