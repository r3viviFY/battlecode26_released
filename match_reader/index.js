const { Matrix } = require("../network_generator/variables/matrix");
const { CheesePickup, CheeseTransfer, RobotType, RatAttack, RatNap } = require("./battlecode/schema");
const { unionToAction, Action } = require("./battlecode/schema/action");
const { Game } = require("./game");
const fs = require("fs");
let game = Game.loadFullGameRaw(
    fs.readFileSync("./replay.bc26")
);
let ownTeam = game.getTeamByPackageName("implementation_tester");

game.forEachMatch((match) => {
    let size = match.map.size();
    let heatMap = new Matrix(
        {
            dimensions: [size.x(), size.y()],
            randomInitialization: !1
        }
    );
    match.rounds.forEach((round) => {
        for (let i = 0; i < round.turnsLength(); i++) {
            let turn = round.turns(i);
            if(match.bodies[turn.robotId()] == undefined || match.bodies[turn.robotId()].team != ownTeam.teamId()) continue;
            heatMap.matrix[turn.x()][turn.y()]++;
        }
    });
    let flattened = heatMap.matrix.flat(Infinity);
    let average = flattened.reduce((previous, current)=>previous + current, 0) / heatMap.numElements();
    let variance = flattened.reduce((previous, current)=>previous + (current - average) ** 2, 0) / (heatMap.numElements() - 1);
    console.log(average, variance);
});