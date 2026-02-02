const { Member } = require("../base_algorithm/member");

class UberArithmetic extends Member{
    mutate(mutationRate){
        // Mutates based of the same noise
        let noise = this.getGaussianRandom() * 0.01;
        for(let key in this.genes){
            // Roughly mutationRate * 100 % chance to change each gene
            if(mutationRate >= Math.random()) continue;
            // Add some Gaussian noise for mutation
            this.genes[key] += noise;
        }
    }
    selfReproduce(){
        let child = new this.constructor(this.gene_keys, this.nudges, this.always_nudge, this.gene_range);
        child.mutate(1);
        this.always_nudge && child.nudgeGenome();
        return child;
    }
    reproduce(partner){
        let child = new this.constructor(this.gene_keys, this.nudges, this.always_nudge, this.gene_range);
            for (let key in child.genes) {
                let random = Math.random();
                child.genes[key] = random * this.genes[key] + (1 - random) * partner.genes[key]
            }
        this.always_nudge && child.nudgeGenome();
        return child;
    }
}
module.exports = {
    Member: UberArithmetic
}