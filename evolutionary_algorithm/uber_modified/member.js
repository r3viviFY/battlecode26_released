const { Member } = require("../uber/member");

class UberMember extends Member{
    reproduce(){
        let child = new UberMember(this.gene_keys, this.nudges, this.always_nudge, this.gene_range);
        for(let key in child.genes){
            child[key] = this.genes[key] + this.getGaussianRandom();
        }
        return child;
    }
}
module.exports = {
    Member: UberMember
}