class StaticConstant {
    /**
     * Essentially defines a shim for a static constant to make things easier to read, though technically they don't have to be constant lmao
     */
    constructor({
        name, definition
    }){
        if(!definition.includes("=") && !definition.includes("enum ")) throw "Definition must include an assigment or an enum";
        this.name = name;
        this.enum = /enum [A-Za-z0-9_]+/.test(definition);
        // We remove semicolons for consistency for definitions because we want to use join to add them back
        this.definition = `static ${definition.replace(";","")}`;

    }
    reset(){
        if(this.enum) throw "Cannot reset a enum";
        // Simply returns the first match to the variable assignment pattern
        return this.definition.match(/[a-zA-Z0-9_]+ ?= ?[^;]+/)[0];
    }
    compile(){
        return this.definition + ";"
    }
    ref(){
        return this.name;
    }
}
module.exports = {
    StaticConstant
}