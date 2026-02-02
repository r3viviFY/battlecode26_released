class StaticFunction {
    constructor({
        signature, name, args,throws = null, body
    }){
        this.signature = signature,
        this.name = name,
        this.args = args,
        this.body = body
        this.throws = throws;
    }
    call(...args){
        return `${this.name}(${args.join(",")})`;
    }
    compile(){
        /**
         * Returns the fully compiled function
         */
        return `static ${this.signature} ${this.name}(${this.args.join(",")}) ${this.throws != null ? `throws ${this.throws}` : ``}{
            ${this.body}
        }`
    }
}
module.exports = {
    StaticFunction
}