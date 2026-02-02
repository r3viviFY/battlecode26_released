const {
    evolution_parameters
} = require("../config.json");
/**
 * Genetic algorithm heavily inspired by https://codemyroad.wordpress.com/2013/04/14/tetris-ai-the-near-perfect-player/
 */
class Population {
    constructor({
        gene_keys = evolution_parameters.gene_keys,
        n = evolution_parameters.n,
        mutation_rate = evolution_parameters.mutation_rate,
        elitism = evolution_parameters.elitism,
        reproduction_combinations = evolution_parameters.reproduction_combinations,
        new_children = evolution_parameters.new_children,
        immigration_influx = evolution_parameters.immigration_influx,
        nudges = evolution_parameters.nudge,
        always_nudge = evolution_parameters.always_nudge,
        gene_range = evolution_parameters.gene_range,
        memberConstructor
    }) {
        this.gene_keys = gene_keys, this.n = n, this.mutation_rate = mutation_rate, this.elitism = elitism, this.reproduction_combinations = reproduction_combinations, this.new_children = new_children, this.immigration_influx = immigration_influx, this.nudges = nudges;
        this.gene_range = gene_range;
        this.always_nudge = always_nudge;
        this.population = [];
        this.generation = 0;
        this.memberConstructor = memberConstructor;
        for (let i = 0; i < n; i++) this.population.push(new memberConstructor(this.gene_keys, this.nudges, this.always_nudge, this.gene_range))
    }
    sortPopulation(){
        // Sort it in descending order
        this.population.sort((a,b)=>b.fitness - a.fitness)
    }
    getMembers(){
        return this.population
    }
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
        // Introduce the immigrants
        for(let i = 0; i<immigrationRemoval;i++) this.population.push(new this.memberConstructor(this.gene_keys, this.nudges, this.always_nudge, this.gene_range))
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
    normalizePopulation(){
        let max = this.population.reduce((a,b)=>Math.max(a.fitness ?? a,b.fitness ?? b), -Infinity);
        let min = this.population.reduce((a,b)=>Math.min(a.fitness ?? a, b.fitness ?? b),Infinity);
        // If everyone achieved the same fitness have everyone reproduce equally
        if(max == min){
            // Also we just refill the population this does random search
            for(let i = 0; i < this.population.length; i++){
                this.population[i] = new this.memberConstructor(this.gene_keys, this.nudges, this.always_nudge, this.gene_range);
            }
            this.population.forEach(e=>e.fitness = 1);
            return;
        }
        this.population.forEach(e=>e.fitness = (
            e.fitness - min
        ) / (max - min));
    }
    resetFitness(){
        this.population.forEach(e=>e.fitness = 0);
    }
    tournamentSelection(pool){
        let indices = [...Object.keys(pool)], firstParentIndice = null, secondParentIndice = null;
        for(let i = 0; i < indices.length; i++){
            indices[i] = {
                index: i,
                id: pool[i].id
            }
        }
         // Do this to prevent abiotic reproduction aka producing children from self
        let drainPool = (id) =>{
            return;
            indices = indices.filter((indice_data)=>{
                return indice_data.id != id
            });
        }
        // Continue tournament selection if the two id's are equal
        while(firstParentIndice == null || secondParentIndice == null ){//|| firstParentIndice.id == secondParentIndice.id){
        // Select a n portion of the population at random
        for(let i = 0; i < Math.floor(pool.length * this.reproduction_combinations); i++){
            let chosenMember = indices.splice(Math.floor(Math.random() * indices.length), 1)[0];
            if(chosenMember == undefined && firstParentIndice != null && secondParentIndice != null) break;
            if(firstParentIndice == null || chosenMember.index < firstParentIndice.index){
                // Set the second parent to the first parent
                secondParentIndice = firstParentIndice
                // We basically just need to ensure the two members are the best out of the population
                firstParentIndice = chosenMember
                drainPool(firstParentIndice.id)
            }else if(secondParentIndice == null || chosenMember.index < secondParentIndice.index){
                secondParentIndice = chosenMember
                drainPool(secondParentIndice.id)
            }
        }
    }
        let child = pool[firstParentIndice.index].reproduce(pool[secondParentIndice.index]);
        child.mutate(this.mutation_rate)
        return child
    }
    getSortedMatingPool(){
        let pool = [];
        for(let member of this.population){
            // Add to the pool proportional to our member fitness
            pool.push(...new Array(Math.floor(member.fitness * 100)).fill(member))
        }
        // Sort the pool by fitness
        pool.sort((a,b)=>b.fitness - a.fitness)
        return pool
    }
}
module.exports = {
    Population
}