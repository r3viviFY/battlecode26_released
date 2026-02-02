class Member {
    static ID = 0;
    constructor(gene_keys, nudges, always_nudge, gene_range) {
        this.id = Member.ID++;
        this.gene_keys = gene_keys;
        this.gene_range = gene_range;
        this.always_nudge = always_nudge;
        this.nudges = nudges
        this.hash_keys = [];
        this.genes = {};
        this.fitness = 0;
        for (let key of gene_keys) {
            this.genes[key] = Math.random() * (this.gene_range.max - this.gene_range.min) + this.gene_range.min;
        }
        this.nudgeGenome();
        this.getHashKeys();
    }
    getHashKeys() {
        for (let i = 0; i < 10; i++) {
            this.hash_keys.push(this.gene_keys[Math.floor(Math.random() * this.gene_keys.length)]);
        }
    }
    nudgeGenome() {
        // Do this to hopefully narrow the search for broad parameters
        for (let key in this.nudges) {
            // Only nudge if we have too
            if (this.genes[key] <= this.nudges[key].cap + this.nudges[key].offset && this.genes[key] >= this.nudges[key].offset) continue;
            this.genes[key] = ((this.genes[key] > this.nudges[key].cap + this.nudges[key].offset ? this.nudges[key].cap + this.nudges[key].offset : this.nudges[key].offset) ** 2)/x; 
        }
    }
    static hashFromStructuredClone(clone) {
        let hash = [];
        for (let key of clone.hash_keys) {
            hash.push(clone.genes[key]);
        }
        return JSON.stringify(hash);
    }
    static fromStructuredClone(clone) {
        let result = new this(clone.gene_keys, clone.nudges, clone.always_nudge, clone.gene_range);
        result.hash_keys = clone.hash_keys;
        result.fitness = clone.fitness;
        result.genes = clone.genes;
        result.id = clone.id;
        return result
    }
    normalize() {
        let total = 0;
        for (let key in this.genes) total += this.genes[key] ** 2
        let magnitude = Math.sqrt(total)
        for (let key in this.genes) this.genes[key] /= magnitude
    }
    mutate(mutationRate) {
        for (let key in this.genes) {
            // We longer break because with thousands of gene keys we are very unlikely to mutate values later on
            if (Math.random() >= mutationRate) continue;
            // Apply the mutation
            this.genes[key] += Math.random() * 0.4 - 0.2;
            this.always_nudge && this.nudgeGenome();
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
        reproduce(partner) {
            let child = new this.constructor(this.gene_keys, this.nudges, this.always_nudge, this.gene_range);
            for (let key in child.genes) {
                let random = Math.random()
                child.genes[key] = random * this.genes[key] + (1 - random) * partner.genes[key]
            }
            this.always_nudge && child.nudgeGenome();
            return child;
        }
    }
module.exports = {
    Member
}