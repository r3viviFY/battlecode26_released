const { Member } = require("../base_algorithm/member");

class GaussianMember extends Member{
    /**
     * Doesn't respect gene_rangs nor nudges
     */
    constructor(gene_keys, nudges, always_nudge, gene_range){
        super(gene_keys, nudges, always_nudge, gene_range);
        for(let key in this.gene_keys){
            this.genes[key] = this.getGaussianRandom();
        }
    }
    mutate(mutationRate){
        /**
         * We treat this rate as the impact of mutations
         */
        for(let key in this.genes){
            if(Math.random() > mutationRate) continue;
            this.genes[key] = this.genes[key] + this.getGaussianRandom(
                0, 0.2 * (1- this.fitness)
            )
        }
    }
    getGaussianRandom(mean = 0, stdev = 1) {
        /**
         * Got from https://stackoverflow.com/questions/25582882/javascript-math-random-normal-distribution-gaussian-bell-curve
         */
        const u = 1 - Math.random(); // Converting [0,1) to (0,1]
        const v = Math.random();
        const z = Math.sqrt(-2.0 * Math.log(u)) * Math.cos(2.0 * Math.PI * v);
        // Transform to the desired mean and standard deviation:
        return z * stdev + mean;
    }
}
module.exports = {
    Member: GaussianMember
}