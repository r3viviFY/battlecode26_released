const { Population } = require("../evolutionary_algorithm/uber_arithmetic/population.js");
const { WorkerPool } = require("./workerPool");
const config = require('../config.json');
const {Member} = require("../evolutionary_algorithm/uber_arithmetic/member.js");
const fs = require("fs");
const { spawn } = require("child_process");
class Evaluator {
    constructor({
        threads = config.threads,
        checkPointInterval = config.checkpointInterval,
        folder_path = config.generation_path,
        max_rounds = config.max_rounds,
        opponent_name = config.opponent_name,
        training_maps = config.training_maps,
        num_maps = config.num_maps
    }) {
        this.num_maps = num_maps;
        this.folder_path = folder_path
        this.threads = threads;
        this.checkPointInterval = checkPointInterval;
        this.max_rounds = max_rounds;
        this.opponent_name = opponent_name;
        this.training_maps = training_maps;
        this.pool = new WorkerPool(this.threads);
        this.population = new Population({
            gene_keys: config.evolution_parameters.gene_keys,
            n: config.evolution_parameters.n,
            mutation_rate: config.evolution_parameters.mutation_rate,
            elitism: config.evolution_parameters.elitism,
            reproduction_combinations: config.evolution_parameters.reproduction_combinations,
            new_children: config.evolution_parameters.new_children,
            immigration_influx: config.evolution_parameters.immigration_influx,
            nudges: config.evolution_parameters.nudge,
            memberConstructor: Member
        });
        
    }

    async dispatchPopulation() {
        return new Promise((resolve) => {
            let populationSlices = [];
            let population = this.population.getMembers();
            let populationSections = 1;
            while (population.length > populationSections) {
                populationSlices.push(population.splice(-populationSections))
            }
            // The idea here is we slice up the population to distribute to the worker threads
            populationSlices.push(population.splice(-population.length));
            let maps = [];
            // Select our random maps for this round
            for(let i = 0; i < this.num_maps; i++){
                while(!0){
                let map = this.training_maps[Math.floor(Math.random() * this.training_maps.length)];
                if(maps.includes(map)) continue;
                maps.push(map, map);
                break;
                }
            }
            console.log("Playing on: " + maps);
            let completedSlices = 0;
            for (let slice of populationSlices) {
                this.pool.runTask({
                    populationSlice: slice,
                    max_rounds: this.max_rounds,
                    opponent_name: this.opponent_name,
                    training_maps: maps
                }, (err, results) => {
                    if(err != null) throw err;
                    // Re insert our population members
                    for (let result of results) {
                        population.push(Member.fromStructuredClone(result))
                    }
                    if (++completedSlices == populationSlices.length) {
                        resolve();
                    }
                })
            }
        });
    }
    saveBestFromCheckPoint(path){
        let file = JSON.parse(fs.readFileSync(path));
        file.population.sort((member, member2) => member2.fitness - member.fitness);
        this.pool.runTask({
                    populationSlice: [file.population[0]],
                    max_rounds: this.max_rounds,
                    opponent_name: this.opponent_name,
                    training_maps: [this.training_maps[0], this.training_maps[0]]
                }, (err, results) => {
                    if(err != null) throw err;
                    // Not that we have saved it
                    console.log("Saved best performer");
                })
    }
    loadCheckpoint(path) {
        let file = JSON.parse(fs.readFileSync(path));
        this.population.population = [];
        let largestID = 0;
        file.population.sort((member, member2) => member2.fitness - member.fitness)
        for (let member of file.population.slice(0, config.evolution_parameters.n)) {
            if (member.id > largestID) largestID = member.id
            this.population.population.push(Member.fromStructuredClone(member))
        }
        this.population.resetFitness()
        Member.ID = largestID + 1

    }
    saveCheckpoint(max, average, min) {
        // Evaluation result is either a float OR it's NaN
        fs.writeFileSync(`${this.folder_path}${this.population.generation}.json`, JSON.stringify({
            data: {
                max: max,
                average: average,
                min: min,
            },
            population: this.population.getMembers()
        }))
    }
    async run(generations = config.evolution_parameters.max_generations) {
        while (generations--) {
            // Define the evaluation result early 
            await this.dispatchPopulation();
            // Make sure no zombie daemons exist
            await new Promise((r)=>spawn("./gradlew", ["--stop"], {
                cwd: "./battlecode26",
                stdio: "ignore"
            }).on("exit",r));
            // Make sure that no java processes are hanging around
            await new Promise((r)=>spawn("killall", ["java"], {
                stdio: "ignore"
            }).on("exit",r));
            // Sort the population
            this.population.sortPopulation();
            //Display generation statistics
            console.log(`Generation: ${this.population.generation}`)
            console.log(`Max: ${this.population.getMembers()[0].fitness}`)
            console.log(`Average: ${this.population.getMembers().reduce((total, member) => total + member.fitness, 0) / this.population.population.length}`)
            console.log(`Min: ${this.population.getMembers().at(-1).fitness}`);
            // Save a checkpoint
            if(!(generations % this.checkPointInterval)) this.saveCheckpoint(this.population.getMembers()[0].fitness, this.population.getMembers().reduce((total, member) => total + member.fitness, 0) / this.population.population.length, this.population.getMembers().at(-1).fitness)
            // Mate the population
            this.population.mate()
        }
        console.log("Completed evolution! Please visualize for further data.")
    }
}
module.exports = {
    Evaluator
}