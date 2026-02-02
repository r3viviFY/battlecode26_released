const { multiplyMatrices, addMatrices } = require('../network_generator/util');
const { Matrix } = require('../network_generator/variables/matrix');
const { Member } = require('./uber_arithmetic/member');
const {Population} = require('./uber_arithmetic/population');

let population = new Population({
    memberConstructor: Member
})
function spherical(member){
    return (-((member.genes.a * 2 - 1) ** 2 + (member.genes.b * 2 - 1) ** 2) + 10)/10
}
function rastrigin(member){
    return (-(20 + ((member.genes.a * 8 - 4) ** 2 - 10 * Math.cos(2 * Math.PI * (member.genes.a * 8 - 4))) + ((member.genes.b * 8 - 4) ** 2 - 10 * Math.cos(2 * Math.PI * (member.genes.b * 8 - 4)))) + 300) / 300
}
function noisyRastrigin(member){
    let value = 10 * member.gene_keys.length;
    let noise = Math.random() * 0.5 - 0.25;
    noise = 0;
    for(let i = 0; i < member.gene_keys.length; i++){
        let key = member.gene_keys[i];
        value += ((member.genes[key] * 8 - 4 + noise) ** 2 - 10 * Math.cos(2 * Math.PI * (member.genes[key] * 8 - 4 + noise)));
    }
    return -value;
}
let neuralNetworkTransformation = new Matrix({
    dimensions: [10, 1]
});
let input = new Matrix(
        {
            dimensions: [1, 100]
        }
    );
function neuralNetworkTest(member){
    let weight = new Matrix({
        dimensions: [100, 10]
    });
    let bias = new Matrix({
        dimensions: [1,10]
    });
    let genes = Object.values(member.genes);
    weight.overwriteMatrix(genes.splice(-weight.numElements()));
    bias.overwriteMatrix(genes.splice(-bias.numElements()));
    let result = multiplyMatrices(addMatrices(
        multiplyMatrices(
            input.matrix, weight.matrix
        ), bias.matrix
    ), neuralNetworkTransformation.matrix);
    return Math.abs(result[0][0]);
}
for(;;){
    for(let member of population.getMembers()){
        member.fitness = -neuralNetworkTest(member);
    }
    population.sortPopulation()
    console.log(`Generation: ${population.generation}`)
    console.log(`Max: ${population.getMembers()[0].fitness}`)
    console.log(`Average: ${population.getMembers().reduce((total, member) => total + member.fitness, 0) / population.getMembers().length}`)
    console.log(`Min: ${population.getMembers().at(-1).fitness}`)
    population.mate();
    if(population.generation == 1000) break;
}