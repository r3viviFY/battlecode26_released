const fs = require("fs");
const { Matrix } = require("../network_generator/variables/matrix");
class Javaify {
    /**
     * Manages the linking of classes and creating proper java files
     */
    constructor({
        packageName, generator, outputDirectory = "./"
    }) {
        this.packageName = packageName;
        this.generator = generator;
        this.outputDirectory = outputDirectory;
    }
    recursiveCloneModel(model) {
        let result = {};
        for (let key in model) {
            // If it is a Class definition we just assign it normally essentially
            try {
                result[key] = model[key].constructor == Object ? this.recursiveCloneModel(model[key]) : structuredClone(model[key]);
            } catch (e) {
                result[key] = model[key];
            }
        }
        return result;
    }
    computeIntermediateModel(model) {
        /**
         * Computes the memory matrixes and weight matrixes, also creates an intermediatry representation of the model with all layer definitions
         */
        // The intermediate is the structured clone of the model
        let intermediateModel = this.recursiveCloneModel(model), memory = [], optimizable = [], layerCount = 0;
        // Create the input matrix
        intermediateModel.input = new Matrix({
            dimensions: [...model.input.dimensions],
            shouldGenerateReferences: !1,
            randomInitialization: !1,
            id: `${model.name}_input`
        });
        // The reference to the last output for our layers
        let lastOutput = intermediateModel.input;
        for (let layer in model.layers) {
            intermediateModel.layers[layer] = new model.layers[layer].type({
                input: lastOutput,
                name: `${model.name}_${layerCount++}`,
                ...intermediateModel.layers[layer].parameters
            });
            memory.push(...intermediateModel.layers[layer].getMemoryReferences());
            optimizable.push(...intermediateModel.layers[layer].getOptimizableReferences());
            lastOutput = intermediateModel.layers[layer].getSequence();
        }
        return {
            model: intermediateModel,
            memory,
            optimizable,
        }
    }
    compileIntermediateModel(model, compile_hook = ()=>{}) {
        compile_hook(model.model, model.memory, model.optimizable);
        return {
            compilation: this.generator.compile({
                className: model.model.name,
                memory: model.memory,
                inputMatrix: model.model.input,
                sequence: model.model.layers[Object.keys(model.model.layers).at(-1)].getSequence()
            }),
            memory: model.memory,
            optimizable: model.optimizable
        }
    }
    outputMultiModels(models, callback_hook = (intermediateModels, totalMemory, totalOptimizable)=>{}){
        let intermediateModels = [], totalMemory = [], totalOptimizable = [];
        for(let reactantModel of models){
            let {model, memory, optimizable} = this.computeIntermediateModel(reactantModel);
            intermediateModels.push({model, memory, optimizable});
            totalMemory.push(...memory);
            totalOptimizable.push(...optimizable);
        }
        callback_hook(intermediateModels, totalMemory, totalOptimizable);
        for(let intermediateModel of intermediateModels){
            intermediateModel.compilation = this.compileIntermediateModel(intermediateModel).compilation
            this.outputFile({
                compilation: intermediateModel.compilation,
                outputDirectory: this.outputDirectory
            });
        }
    }
    outputModelDefinition(model) {
        this.outputFile({
            compilation: this.compileModelDefinition(model).compilation,
            outputDirectory: this.outputDirectory
        });
    }

    compileModelDefinition({ model, compile_hook = () => { } }) {
        /**
         * Returns a generator.compile compliation along with all the memory matrixes and weight matrixes
         */
        return this.compileIntermediateModel(
            this.computeIntermediateModel(model),
            compile_hook
        );
    }
    compileSwitchStatement({
        switchCondition,
        caseCallback
    }){
        /**
         * Expects case callback to return the following three things
         * {
         * label,
         * body,
         * stop,
         * }
         */
        let compiledString = `switch(${switchCondition}){`;
        for(let i = 0;;i++){
            let {label, body, stop} = caseCallback(i);
            compiledString += `case ${label}:
            ${body}
            `
            if(stop) break;
        }
        compiledString += "}";
        return {
            compiledString
        }

    }
    compileLoopedArguments({
        loopCallback
    }){
        let argumentArray = [];
        for(let i = 0;;i++){
            let {arg, stop} = loopCallback(i);
            argumentArray.push(arg);
            if(stop) break;
        }
        return {
            compiledString: argumentArray.join(",")
        }
    }
    compileInputFromArrayDefinition({
        arrayReference,
        arraySize
    }){
        return this.compileLoopedArguments({
            loopCallback(index){
                return {
                    arg: `${arrayReference}[${index}]`,
                    stop: index == arraySize - 1
                }
            }
        });
    }
    compileUnrolledLoop({
        initialCode = "",
        maximumSize,
        lengthReference,
        loopCallback
    }) {
        /**
         * Sets up our initial code what our maximum size is AKA upper bound, we also by DEFAULT minus 1 from the length reference
         */
        let compiledString = initialCode;
        compiledString += this.compileSwitchStatement({
            switchCondition: `Math.min(${maximumSize},${lengthReference}) - 1`,
            caseCallback(index){
                let label = maximumSize - 1 - index;
                return {
                    label,
                    body: loopCallback(label),
                    stop: label == 0
                }
            }
        }).compiledString
        return {
            compiledString
        }
    }

    outputEgocentricMapLocations({
        locationReference = null,
        radius
    }) {
        /**
         * Outputs an egocentric view given a location reference if it is null we define a new Maplocation with the robot controller current location
         */
        if (radius < 1 || radius != ~~radius) throw "Radius must be greater than 1 and non fractional";
        let compiledString = "";
        let mapLocationMatrix = new Matrix({
            dimensions: [radius * 2 + 1, radius * 2 + 1],
            id: locationReference,
            randomInitialization: !1,
        });
        locationReference ??= (compiledString += `MapLocation ${mapLocationMatrix.id} = rc.getLocation();`, mapLocationMatrix.id);
        // Overwrite the center location to reference our ego centric location
        mapLocationMatrix.references[radius][radius] = locationReference;
        // Iterate over our locations and add the dy dx using .translate
        for (let x = 0; x < mapLocationMatrix.dimensions[0]; x++) {
            for (let y = 0; y < mapLocationMatrix.dimensions[1]; y++) {
                let reference = mapLocationMatrix.references[x][y];
                // Skip our location reference
                if (reference == locationReference) continue;
                compiledString += `MapLocation ${reference} = ${locationReference}.translate(${x - radius}, ${y - radius});`
            }
        }
        return {
            compiledString,
            mapLocationMatrix
        }
    }
    outputRobotPlayer({constants, run, functions}){
        /**
         * Outputs a robot player with all the constants defined and functions as well, this means our pipeline is even more efficient and less messy
         * THE RUN CODE IS AUTOMATICALLY ENCAPUSALTED IN AN INFINITE LOOP
         */
        fs.writeFileSync(`${this.outputDirectory}/RobotPlayer.java`,`
        package ${this.packageName};
        import ${this.packageName}.*;
        import battlecode.common.*;
        public class RobotPlayer{
            // Static variable definitions
            ${constants.map((constant)=>constant.definition).join(";")};
            public static void run(RobotController rc) throws GameActionException {
                while(true){
                    try{
                    ${run}
        }catch(GameActionException e){
            e.printStackTrace();
            // Do nothing
        }finally{
                    Clock.yield();
        }
                }
            }
            ${functions.map((functions)=>functions.compile()).join("\n")}
        }
        `);
    }
    outputFile({
        compilation,
        outputDirectory = this.outputDirectory
    }) {
        /**
         * Basically does string transformations to already compiled code from the generator
         */
        let path = `${outputDirectory}/${compilation.className}.java`;
        let compiledClass = compilation.compiledClass;
        // First optimization is to convert weights and biases into static final doubles
        compiledClass = compiledClass.replaceAll(/static [A-Za-z0-9_]+ = [0-9\.\-]+/g, (reference) => {
            let name = reference.split(" = ")[0].replace("static ", "");
            return reference.replace("static ", `static ${compilation.memoryReferences.has(name) ? "" : "final "}double `);
        });
        // Second is to convert the static activation function to a public static void
        compiledClass = compiledClass.replace("static activate", "public static void activate");
        // Third to convert the argument list to typed with doubles
        compiledClass = compiledClass.replace(/\(([A-Za-z0-9_]+,?)+\)/, (input) => {
            return `(${input.replaceAll(/\(|\)/g, "").split(",").map((
                statement
            ) => `double ${statement}`
            ).join(",")})`;
        });
        // Fourth convert orphan results to static doubles
        compiledClass = compiledClass.replaceAll(/static [A-Za-z0-9_]+;/g, (reference) => {
            return reference.replace("static ", `static double `);
        });
        // Lastly is to replace all the let statements with doubles
        compiledClass = compiledClass.replaceAll(/let [A-Za-z0-9_]+ =/g, (e) => {
            return `double ${e.slice(4)}`;
        });
        fs.writeFileSync(
            path, `package ${this.packageName};
            ${compiledClass}`
        );
    }
}
module.exports = {
    Javaify
}