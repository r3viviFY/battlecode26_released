const config = require('../config.json')
class Member {
    static ID = 0;
    constructor(gene_keys, nudges) {
        this.id = Member.ID++;
        this.gene_keys = gene_keys;
        this.nudges = nudges
        this.genes = {};
        this.fitness = 0;
        for (let key of gene_keys) {
            this.genes[key] = Math.random() * (config.evolution_parameters.gene_range.max - config.evolution_parameters.gene_range.min) + config.evolution_parameters.gene_range.min;
        }
        this.nudgeGenome();
    }
    nudgeGenome() {
        // Do this to hopefully narrow the search for broad parameters
        for (let key in this.nudges) {
            // Only nudge if we have too
            if (this.genes[key] <= this.nudges[key].cap + this.nudges[key].offset && this.genes[key] >= this.nudges[key].offset) continue;
            this.genes[key] = this.genes[key] * this.nudges[key].cap + this.nudges[key].offset
        }
    }
    static hashFromStructuredClone(clone) {
        return JSON.stringify(Array.from(clone.genes.values()))
    }
    static fromStructuredClone(clone) {
        let result = new Member(clone.gene_keys, clone.nudges ?? config.evolution_parameters.nudge, clone.always_nudge ?? config.evolution_parameters.always_nudge);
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
            if (Math.random() >= mutationRate) continue;
            this.genes[key] = this.getGaussianRandomInRange(this.genes[key], 0.2 * ((1 - this.fitness)))
            break
        }
        if (config.evolution_parameters.always_nudge) this.nudgeGenome();
    }
    getGaussianRandomInRange(mean, stdev, range = [0, 1]) {
        while (!0) {
            let num = this.getGaussianRandom(mean, stdev)
            if (range[0] <= num <= range[1]) {
                return num
            }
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
    getMeanFunctionOfStddev(parent, key, multiplier) {
        /*Returns a function that gives the mean as the function of standard deviation such that the guassian distribution generated has the point (parent gene, parent fitness) on it*/
        // Multiplier is either a negative or positive number
        let func = {
            func: (x) => parent.genes[key] + multiplier * x * Math.sqrt(-2 * Math.log(parent.fitness * x * Math.sqrt(Math.PI * 2))),
            deriv: (x) => -(multiplier) * (Math.log((parent.fitness ** 2) * x * Math.E * 2 * Math.PI)) / (Math.sqrt(-2 * Math.log(parent.fitness * x) - Math.log(Math.PI * 2)))
        }
        // This is the bottom of the function  as x -> 0 for positive multipliers
        let min = parent.genes[key];
        // This is the maximum of the function for positive multipliers
        let max = func.func(1 / (parent.fitness * Math.sqrt(2 * Math.PI * Math.E)))
        // Swap them depending on whether we are flipped or not
        func.min = multiplier >= 0 ? min : max
        func.max = multiplier >= 0 ? max : min
        return func
    }
    secantMethod(u1, u2, initialGuess, secondGuess) {
        let guesses = [initialGuess, secondGuess]
        let iterations = 100;
        while (iterations--) {
            let x_n_minus_2 = guesses.at(-2);
            let x_n_minus_1 = guesses.at(-1);
            let f_n_1 = u1.func(x_n_minus_1) - u2.func(x_n_minus_1)
            let f_n_2 = u1.func(x_n_minus_2) - u2.func(x_n_minus_2)
            console.log(f_n_1, f_n_2, x_n_minus_1, x_n_minus_2)
            guesses.push((
                x_n_minus_2 * f_n_1 - x_n_minus_1 * f_n_2
            ) / (
                    f_n_1 - f_n_2
                ))
        }
        console.log(guesses.at(-1))
        throw new Error();
    }
    newtonApprox(u1, u2, guess) {
        /**
         * Does a newton approximation for our Mean function https://scribbler.live/2024/04/08/Newton-Raphson-with-JavaScript-Code.html
         * */
        const TOLERANCE = 1e-6
        const MAX_GENERATIONS = 100000
        // Our initial guess
        let initial = guess;
        let generations = 0;
        let error = Number.POSITIVE_INFINITY
        while (error > TOLERANCE && generations++ < MAX_GENERATIONS) {
            let guess = initial - (u1.func(initial) - u2.func(initial)) / (u1.deriv(initial) - u2.deriv(initial));
            error = Math.abs(guess - initial)
            if (guess <= 0) break;
            initial = guess
        }
        return initial
    }
    findIntersectionGuesses(u1, u2, increment) {
        let first = u1.func(increment) - u2.func(increment);
        let intersectionGuesses = [];
        for (let i = increment * 2; i < 1; i += increment) {
            let guess = u1.func(i) - u2.func(i);
            if (isNaN(guess)) continue;
            if (Math.sign(guess) !== Math.sign(first) && !isNaN(guess) && !isNaN(first)) {
                intersectionGuesses.push(i)
            }
            first = guess;
        }
        return intersectionGuesses
    }
    gaussianReproduction(partner) {
        let child = new Member(this.gene_keys, this.nudges);
        for (let key in child.genes) {
            let intersections = []
            for (let num of [-1, 1]) {
                for (let num2 of [-1, 1]) {
                    let u1 = this.getMeanFunctionOfStddev(this, key, num);
                    let u2 = this.getMeanFunctionOfStddev(partner, key, num2)
                    // Determine of there is a possible intersection via min max basically saying if there is no overlap of our functions than there can't possibiliy be an intersection
                    if (u1.min > u2.max || u2.min > u1.max) continue
                    let guesses = this.findIntersectionGuesses(u1, u2, 1 / 100000);
                    for (let guess of guesses) {
                        let result = this.newtonApprox(u1, u2, guess)
                        if (isNaN(result)) {
                            continue
                        }
                        intersections.push([u1.func(result),result, Math.abs(u1.func(result) - u2.func(result))])
                    }
                }
            }
            if (!intersections.length) {
                // Fall back to arithmetic crossover
                let random = Math.random()
                child.genes[key] = random * this.genes[key] + (1 - random) * partner.genes[key];
                continue;
            }
            let min = intersections.sort((a,b)=>a[1] - b[1])[0]
            child.genes[key] = this.getGaussianRandomInRange(min[0],min[1])
        }
        if (config.evolution_parameters.always_nudge) child.nudgeGenome();
        return child
    }
    reproduce(partner) {
        let child = new Member(this.gene_keys, this.nudges);
        for (let key in child.genes) {
            child.genes[key] = (this.fitness * this.genes[key]) + (partner.fitness * partner.genes[key])
        }
        child.normalize();
        if (config.evolution_parameters.always_nudge) child.nudgeGenome();
        return child;
    }
}
module.exports = {
    Member
}