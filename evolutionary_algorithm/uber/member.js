const { Member } = require("../base_algorithm/member");

class UberMember extends Member{
    mutate(mutationRate){
        /**
         * This is a stub we don't actually mutate at all
         */
    }
    reproduce(mutateRate){
        /**
         * Mutates and returns a child with the new parameters
         */
        let child = new UberMember(this.gene_keys, this.nudges, this.always_nudge, this.gene_range);
        let noise = mutateRate * this.getGaussianRandom();
        for(let key in child.genes){
            child[key] = this.genes[key] + noise;
        }
        return child;
    }

}
module.exports = {
    Member: UberMember
}