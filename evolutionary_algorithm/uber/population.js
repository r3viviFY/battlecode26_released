const { Population } = require("../base_algorithm/population");
/**
 * Implementing this https://arxiv.org/pdf/1712.06567
 */
class UberPopulation extends Population{
    mate(){
        // Normalize
        this.normalizePopulation();
        // Sort the population
        this.sortPopulation();
        // Get rid of the bottom portion these are our elite to be reproduced from
        this.population.splice(-Math.floor(this.population.length * (1 - this.elitism)));
        // The children array
        let children = [];
        for(let i = 0; i < this.n - this.population.length; i++){
            let parent = this.population[Math.floor(Math.random() * this.population.length)];
            children.push(parent.reproduce(this.mutation_rate));
        }
        this.population.push(...children);
        this.resetFitness();
        this.generation++;
    }
}
module.exports = {
    Population: UberPopulation
}