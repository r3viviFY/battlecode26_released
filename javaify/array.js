const { StaticConstant } = require("./constant");

class StaticArray extends StaticConstant{
    constructor({
        name, definition, length
    }){
        super({
            name, definition
        });
        this.length = length;
    }
    get(index){
        /**
         * Treats the static variable like an array essentially returns variable[index]
         */
        return `${this.name}[${index}]`
    }
}
module.exports = {
    StaticArray
}