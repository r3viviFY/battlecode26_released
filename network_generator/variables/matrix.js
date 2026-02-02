class Matrix {
    static IDENTITY = 0;
    static IDENTITIES = new Set();
    constructor({ dimensions, shouldGenerateReferences = true, randomInitialization = true, id = null}) {
        // Dimensions are (x,y,z) maximum if there are more than three dimensions throw and error
        if (dimensions.length > 3 || dimensions.filter((e) => e < 1).length) throw "Invalid dimensions";
        if (id != null && /[^A-Za-z0-9_]/g.test(id)) throw "Please provide a valid id with no spaces, special characters except _";
        // This tells our expression compiler whether or not to create local variables for each matrix value while compiling aka do we generate references or not
        this.shouldGenerateReferences = shouldGenerateReferences;
        this.dimensions = dimensions;
        // Initializes an empty zeroed array with dimensions hardcoded because I'm lazy lol nah actually because I couldn't think of a method to do it not recursively
        this.matrix = new Array(dimensions[0]).fill(0);
        // If we have another dimension create the second dimension of arrays
        dimensions.length >= 2 && (this.matrix = this.matrix.map((value) => new Array(this.dimensions[1]).fill(0)));
        dimensions.length == 3 && (this.matrix = this.matrix.map((value) => value.map((innerValue) => new Array(this.dimensions[2]).fill(0))));
        randomInitialization && this.initializeRandom(this.matrix);
        this.id = this.setID(id);
        this.references = structuredClone(this.matrix); 
        this.initializeReferences(this.references, [0]);
    }
    generateReferences(){
        return this._generateReferences(this.matrix, this.references);
    }
    _generateReferences(matrix, references){
        let variables = "";
        for(let index in matrix){
            if(typeof matrix[index] != "object"){
                variables += `let ${references[index]} = ${matrix[index]};`;
                continue;
            }
            variables += this._generateReferences(matrix[index], references[index])
        }
        return variables;   
    }
    overwriteMatrix(flattenedSlice){
        this._overwriteMatrix(this.matrix, flattenedSlice)
    }
    _overwriteMatrix(matrix, flattenedSlice){
        for(let index in matrix){
            if(typeof matrix[index] != "object"){
                matrix[index] = flattenedSlice.shift(1);
                continue;
            }
            this._overwriteMatrix(matrix[index], flattenedSlice);
        }
    }
    initializeReferences(matrix, id){
        for(let index in matrix){
            if(typeof matrix[index] != "object"){
                matrix[index] = `${this.id}_${id[0]++}`;
                continue;
            }
            this.initializeReferences(matrix[index], id);
        }
    }
    setID(id){
        id ??= "RES" + Matrix.IDENTITY++;
        if(Matrix.IDENTITIES.has(id)) throw "Please provide a unique name for this matrix";
        Matrix.IDENTITIES.add(id);
        return id;
        
    }
    static clearID(){
        Matrix.IDENTITIES.clear();
        Matrix.IDENTITY = 0;
    }
    initializeRandom(matrix){
        /**
         * Recursively initializes a matrix with random values
         */
        for(let index in matrix){
            if(typeof matrix[index] != "object"){
                matrix[index] = Math.random();
                continue;
            }
            this.initializeRandom(matrix[index]);
        }
    }
    numElements(){
        // Returns the size of the matrix
        return this.dimensions.reduce((previous, current)=>previous * current,1);
    }
    clearReferences(){
        this.references = [];
    }
    print(){
        console.log(this.matrix)
    }

}
module.exports = {
    Matrix
}