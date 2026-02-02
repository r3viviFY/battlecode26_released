class Sequence {
    /**
     * This represents a sequence of operations like a x b or (axb)xc etc.
     * new Sequence(Matrix(a), Multiply(), Matrix(b)) <- Aiming for this type of behaviour?
     */
    static SequenceTypes = {}
    constructor(...args) {
        this.sequence = args
        this.type = Sequence.SequenceTypes.BASIC;
    }
    _compileOperation(references, operator = (x)=>""){
        /**
         * Compiles references recursivly
         */
        let compiledString = "";
        for(let i in references){
            if(typeof references[i] != "object"){
                compiledString += operator(references[i]);
                continue;
            }
            compiledString += this._compileOperation(references[i], operator);
        }
        return compiledString;
    }
    applyOperation(resultMatrix, operation = (x)=>""){
        return this._compileOperation(resultMatrix.references, operation);
    }
    get(i){
        return this.sequence[i];
    }
    length(){
        return this.sequence.length;
    }
    setType(type) {
        if(!(type in Sequence.SequenceTypes)) throw "Valid sequence type must be provided"
        this.type = type;
    }
}
Sequence.SequenceTypes[Sequence.SequenceTypes[0] = "BASIC"] = 0;
Sequence.SequenceTypes[Sequence.SequenceTypes[1] = "SIGMOID"] = 1;
Sequence.SequenceTypes[Sequence.SequenceTypes[2] = "RELU"] = 2;
Sequence.SequenceTypes[Sequence.SequenceTypes[3] = "TANH"] = 3;
Sequence.SequenceTypes[Sequence.SequenceTypes[4] = "MISH"] = 4;
Sequence.SequenceTypes[Sequence.SequenceTypes[5] = "SCALEDSIGMOID"] = 5;
module.exports = {
    Sequence
}