const config = require('../config.json')
class Member{
    static ID = 0;
    constructor(gene_keys, nudges){
        this.id = Member.ID++;
        this.gene_keys = gene_keys;
        this.nudges = nudges
        this.genes = {};
        this.fitness = 0;
        for(let key of gene_keys){
            this.genes[key] = Math.random() * (config.evolution_parameters.gene_range.max - config.evolution_parameters.gene_range.min) + config.evolution_parameters.gene_range.min;
        }
        this.nudgeGenome();
    }
    nudgeGenome(){
        // Do this to hopefully narrow the search for broad parameters
        for(let key in this.nudges){
            // Only nudge if we have too
            if(this.genes[key] <= this.nudges[key].cap + this.nudges[key].offset && this.genes[key] >= this.nudges[key].offset) continue;
            this.genes[key] = this.genes[key] * this.nudges[key].cap + this.nudges[key].offset
        }
    }
    static hashFromStructuredClone(clone){
        return JSON.stringify([clone.genes.cash, clone.genes.rebalance_period])
    }
    static fromStructuredClone(clone){
        let result = new Member(clone.gene_keys, clone.nudges ?? config.evolution_parameters.nudge, clone.always_nudge ?? config.evolution_parameters.always_nudge);
        result.fitness = clone.fitness;
        result.genes = clone.genes;
        result.id = clone.id;
        return result
    }
    normalize(){
        let total = 0;
        for(let key in this.genes) total += this.genes[key] ** 2
        let magnitude = Math.sqrt(total)
        for(let key in this.genes) this.genes[key] /= magnitude
    }
    mutate(mutationRate){
        for(let key in this.genes){
            if(Math.random() >= mutationRate) continue;
            this.genes[key] += Math.random() * 0.4 - 0.2
            // Make sure genes can't be negative
            this.genes[key] = Math.abs(this.genes[key])
            // Make sure genes cannot be greater than 1
            this.genes[key] = Math.min(1 / this.genes[key],this.genes[key])
            break
        }
        if(config.evolution_parameters.always_nudge) this.nudgeGenome();
    }
    reproduce(partner){
        let child = new Member(this.gene_keys, this.nudges);
        for(let key in child.genes){
            let random = Math.random()
            child.genes[key] = random * this.genes[key] + (1 - random) * partner.genes[key]
        }
        if(config.evolution_parameters.always_nudge) child.nudgeGenome();
        return child;
    }
}
module.exports = {
    Member
}