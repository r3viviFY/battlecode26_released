const { Population } = require("../base_algorithm/population");

class UberArithmeticPopulation extends Population{
    mate(){
        // Normalize the population
        this.normalizePopulation();
        // Sort the population by fitness and then cut the corresponding bottom percentile 
        this.sortPopulation();
        // Calculate the amount to remove for immigration
        let immigrationRemoval = Math.floor(this.population.length * this.immigration_influx)
        // Calculate the amount of population to remove for reproduction
        let reproductionRemoval = Math.floor(this.population.length * this.new_children)
        // Remove the least performant section of the population preventing reproduction
        this.population.splice(-(immigrationRemoval + reproductionRemoval))
        // Immigrant pool
        let immigrants = [];
        // Introduce the immigrants
        for(let i = 0; i<immigrationRemoval;i++){
            // Make the immigrants a noisy value of our best performing
            immigrants.push(new this.memberConstructor(this.gene_keys, this.nudges, this.always_nudge, this.gene_range));
        } 
        // Add in our immigrants
        this.population.push(...immigrants);
        // Begin mating
        let matingPool = this.getSortedMatingPool();
        // Replenish the population
        for(let i = 0; i < reproductionRemoval;i++){
            this.population.push(this.tournamentSelection(matingPool))
        }
        //Mutate the population from the elitism amount to the newly added population to prevent double mutation
        for(let i = Math.floor(this.population.length * this.elitism); i <= this.population.length - reproductionRemoval; i++){
            this.population[i].mutate(this.mutation_rate)
        }
        this.generation++;
        // Don't reset fitness
        this.resetFitness();
    }
}
module.exports = {
    Population: UberArithmeticPopulation
}