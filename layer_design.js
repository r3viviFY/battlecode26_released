const { Javaify } = require("./javaify/javaify");
const { Generator } = require("./network_generator/compiler/generator");
const { models } = require("./model_definitions");
const { StaticFunction } = require("./javaify/function");
const { StaticConstant } = require("./javaify/constant");
const { StaticArray } = require("./javaify/array");
const generator = new Generator(), javaify = new Javaify({
    packageName: "implementation_tester",
    outputDirectory: "./battlecode26/src/implementation_tester",
    generator: generator
});
/**
 * PRNG to have random numbers without cost
 * https://stackoverflow.com/questions/521295/seeding-the-random-number-generator-in-javascript
 */
function splitmix32(seed) {
    return function () {
        seed |= 0;
        seed = seed + 0x9e3779b9 | 0;
        let t = seed ^ seed >>> 16;
        t = Math.imul(t, 0x21f0aaad);
        t = t ^ t >>> 15;
        t = Math.imul(t, 0x735a2d97);
        return ((t = t ^ t >>> 15) >>> 0) / 4294967296;
    }
}
const DIRECTIONS = [
    "Direction.CENTER",
    "Direction.NORTH",
    "Direction.NORTHEAST",
    "Direction.EAST",
    "Direction.SOUTHEAST",
    "Direction.SOUTH",
    "Direction.SOUTHWEST",
    "Direction.WEST",
    "Direction.NORTHWEST",
], MAX_ROBOTS_PROCESSED = 20, MAX_TILES_PROCESSED_PER_CALL = 8, MAP_ENCODING_WIDTH = 9, ROBOT_VISION_RADIUS = 4, KING_MESSAGE_SLOTS = 3, MAX_KINGS = 5, MAX_ADJACENT_SIZE = 8, CHEESE_RATE_TURNS = 4, SEED = 1000, MAX_NUMBERS = 2000, MAX_ROUNDS = 2000;
let compiledModels, find_model = (name) => compiledModels.filter(model => model.model.name == name)[0], getFlattenedModelResults = (name) => find_model(name).compilation.resultMatrix.references.flat(Infinity), getFlattenedModelResultsWithStaticName = (name) => getFlattenedModelResults(name).map((value) => `${name}.${value}`), random = splitmix32(SEED);
// We need to access the compilations to get the results from each array
javaify.outputMultiModels(models, (intermediateModels) => {
    compiledModels = intermediateModels;
});
// static variable definitions
const turnCount = new StaticConstant({
    name: "turnCount",
    definition: "int turnCount = 0;"
}), rc = new StaticConstant({
    name: "rc",
    definition: "RobotController rc = null;"
}), enemyRobots = new StaticArray({
    name: "enemyRobots",
    definition: "RobotInfo[] enemyRobots = new RobotInfo[8];",
    length: MAX_ADJACENT_SIZE
}), enemyRobotsLength = new StaticConstant({
    name: "enemyRobotsLength",
    definition: "int enemyRobotsLength = 0;"
}), allRobots = new StaticArray({
    name: "allRobots",
    definition: "RobotInfo[] allRobots = new RobotInfo[8];",
    length: MAX_ADJACENT_SIZE
}), allRobotsLength = new StaticConstant({
    name: "allRobotsLength",
    definition: "int allRobotsLength = 0;"
}), ratKings = new StaticArray({
    name: "ratKings",
    definition: "RobotInfo[] ratKings = new RobotInfo[8];",
    length: MAX_ADJACENT_SIZE
}), ratKingsLength = new StaticConstant({
    name: "ratKingsLength",
    definition: "int ratKingsLength = 0;"
}), passableLocations = new StaticArray({
    name: "passableLocations",
    definition: "MapInfo[] passableLocations = new MapInfo[8];",
    length: MAX_ADJACENT_SIZE
}), passableLocationsLength = new StaticConstant({
    name: "passableLocationsLength",
    definition: "int passableLocationsLength = 0;"
}), visibleCheeseLocations = new StaticArray({
    name: "visibleCheeseLocations",
    definition: "MapInfo[] visibleCheeseLocations = new MapInfo[8];",
    length: MAX_ADJACENT_SIZE
}), visibleCheeseLocationsLength = new StaticConstant({
    name: "visibleCheeseLocationsLength",
    definition: "int visibleCheeseLocationsLength = 0;"
}), visibleDirtLocations = new StaticArray({
    name: "visibleDirtLocations",
    definition: "MapInfo[] visibleDirtLocations = new MapInfo[8];",
    length: MAX_ADJACENT_SIZE
}), visibleDirtLocationsLength = new StaticConstant({
    name: "visibleDirtLocationsLength",
    definition: "int visibleDirtLocationsLength = 0;"
}), visiblePassableLocations = new StaticArray({
    name: "visiblePassableLocations",
    definition: "MapInfo[] visiblePassableLocations = new MapInfo[8];",
    length: MAX_ADJACENT_SIZE
}), visiblePassableLocationsLength = new StaticConstant({
    name: "visiblePassableLocationsLength",
    definition: "int visiblePassableLocationsLength = 0;"
}), mapEncoding = new StaticArray({
    name: "mapEncoding",
    definition: `double[] mapEncoding = new double[${MAP_ENCODING_WIDTH ** 2}];`,
    length: MAP_ENCODING_WIDTH ** 2
}), robotEncoding = new StaticArray({
    name: "robotEncoding",
    definition: `double[] robotEncoding = new double[${MAX_ROBOTS_PROCESSED}];`,
    length: MAX_ROBOTS_PROCESSED
}), squeak = new StaticConstant({
    name: "squeak",
    definition: "float squeak = 0f;"
}), kingIndex = new StaticConstant({
    name: "kingIndex",
    definition: "int kingIndex = -1;"
}), lastRobotPassSize = new StaticConstant({
    name: "lastRobotPassSize",
    definition: "int lastRobotPassSize = 0;"
}), lastCheeseValue = new StaticConstant({
    name: "lastCheeseValue",
    definition: "int lastCheeseValue = GameConstants.INITIAL_TEAM_CHEESE;"
}), ratKingStates = new StaticConstant({
    name: "ratKingStates",
    definition: `enum ratKingStates {
        BREED,
        RUN,
        EXPLORE,
        DO_NOTHING
    };`
}), ratKingState = new StaticConstant({
    name: "ratKingState",
    definition: `${ratKingStates.ref()} ratKingState = ${ratKingStates.ref()}.BREED;`
}), ratKingCount = new StaticConstant({
    name: "ratKingCount",
    definition: "int ratKingCount = 0;"
}), randomGeneratorStep = new StaticConstant({
    name: "randomGeneratorStep",
    definition: "int randomGeneratorStep = 0;"
});
// function definitions
const bugNav = new StaticFunction({
    signature: "void",
    name: "bugNav",
    args: ["Direction dir"],
    throws: "GameActionException",
    body: `
    // The dumbest most simple bugnav known to man lmao also for kings and WE don't account for that kings are 3x3 LOL we will get stuck in every hole known to man but that's called intentional LOL
    if(rc.canMove(dir)){
                        rc.move(dir);
                        return;
                    }
                    if(rc.canMove(dir.rotateLeft())){
                        rc.move(dir.rotateLeft());
                        return;
                    }
                    if(rc.canMove(dir.rotateRight())){
                        rc.move(dir.rotateRight());
                        return;
                    }
                        if(rc.canMove(dir)){
                        rc.move(dir);
                        return;
                    }
                    if(rc.canMove(dir.rotateLeft().rotateLeft())){
                        rc.move(dir.rotateLeft().rotateLeft());
                        return;
                    }
                    if(rc.canMove(dir.rotateRight().rotateRight())){
                        rc.move(dir.rotateRight().rotateRight());
                        return;
                    }
    `

}), randomGenerator = new StaticFunction({
    signature: "double",
    name: "randomGenerator",
    args: [],
    body: `
    ${javaify.compileSwitchStatement({
        switchCondition: randomGeneratorStep.ref(),
        caseCallback(index) {
            return {
                label: index,
                body: `
                ${randomGeneratorStep.ref()}++;
                return ${random()};
                `,
                stop: index == MAX_NUMBERS - 1
            }
        }
    }).compiledString}
    ${randomGeneratorStep.reset()};
    return 0.0;
    `
}), reportKingLocation = new StaticFunction({
    signature: "void",
    name: "reportKingLocation",
    args: [],
    throws: "GameActionException",
    body: `
        int roundNum = rc.getRoundNum();
        int curRoundKeepAlive = (roundNum % 1023) + 1;
        int lastRoundKeepAlive = ((roundNum - 1) % 1023) + 1;
        ${ratKingCount.reset()};
        // Clear out our dead kings
        for(int i = 0; i < ${MAX_KINGS}; i++){
            int index = i * ${KING_MESSAGE_SLOTS};
            // Read the keep alive
            int keepAlive = rc.readSharedArray(index);
            // Check if it is this rounds keep alive or last rounds
            if(keepAlive == curRoundKeepAlive || keepAlive == lastRoundKeepAlive){
            // Increment our rat king counter
            ${ratKingCount.ref()}++;
            continue;
}
            // If we don't have an index we assign a new one
            if(${kingIndex.ref()} == -1){ 
            // Increment it again because we were skipped in the above increment
            ${ratKingCount.ref()}++;
            ${kingIndex.ref()} = index;
            }
            // Overwrite the values regardless because we have infinite bytecode
            rc.writeSharedArray(index ,0);
            rc.writeSharedArray(index + 1, 0);
            rc.writeSharedArray(index + 2, 0);
        }
        // Update our position and keepAlive
        rc.writeSharedArray(${kingIndex.ref()} ,curRoundKeepAlive);
        rc.writeSharedArray(${kingIndex.ref()} + 1, rc.getLocation().x);
        rc.writeSharedArray(${kingIndex.ref()} + 2, rc.getLocation().y);
    `
}), executeKingState = new StaticFunction({
    signature: "void",
    name: "executeKingState",
    args: [],
    throws: "GameActionException",
    body: `
    MapLocation self = rc.getLocation();
    MapInfo[] tiles;
    Direction[] direction = {
            Direction.EAST,
            Direction.NORTH,
            Direction.NORTHWEST,
            Direction.NORTHEAST,
            Direction.WEST,
            Direction.SOUTH,
            Direction.SOUTHEAST,
            Direction.SOUTHWEST
        };
        switch(${ratKingState.ref()}){
            case BREED:
                for(Direction dir : direction){
                    if(!rc.canBuildRat(self.add(dir).add(dir))) continue;
                    rc.buildRat(self.add(dir).add(dir));
                }
                break;
            case DO_NOTHING:
                Direction randomTurn = direction[(int) (${randomGenerator.call()} * direction.length)];
                Direction randomMove = direction[(int) (${randomGenerator.call()} * direction.length)];
                if(rc.canTurn(randomTurn)) rc.turn(randomTurn);
                if(rc.canMove(randomMove)) rc.move(randomMove);
                tiles = rc.senseNearbyMapInfos();
                for(MapInfo tile : tiles){
                    if(rc.canPickUpCheese(tile.getMapLocation())){
                        rc.pickUpCheese(tile.getMapLocation());
                    }
                }
                break;
            case RUN:
                RobotInfo[] enemyRobots = rc.senseNearbyRobots(-1, rc.getTeam().opponent());
                RobotInfo[] cats = rc.senseNearbyRobots(-1, Team.NEUTRAL);
                RobotInfo closestRobot = null;
                int closestRobotDistance = Integer.MAX_VALUE;
                // We run away from cats more
                if(cats.length > 0){
                    //Get the closest cat
                    for(RobotInfo cat : cats){
                        if(cat.getLocation().distanceSquaredTo(rc.getLocation()) < closestRobotDistance){
                            closestRobotDistance = cat.getLocation().distanceSquaredTo(rc.getLocation());
                            closestRobot = cat;
                        }
                    }
                }else{
                    for(RobotInfo robot : enemyRobots){
                        if(robot.getLocation().distanceSquaredTo(rc.getLocation()) < closestRobotDistance){
                            closestRobotDistance = robot.getLocation().distanceSquaredTo(rc.getLocation());
                            closestRobot = robot;
                        }
                    }
                }
                if(closestRobot != null){
                    Direction runAway = closestRobot.getLocation().directionTo(rc.getLocation());
                    ${bugNav.call("runAway")};
                }
                break;
            case EXPLORE:
                // Basically run towards the center of the map LOL if we don't see a cheese mine
                MapLocation target = new MapLocation(rc.getMapWidth() / 2, rc.getMapHeight() / 2);
                tiles = rc.senseNearbyMapInfos();
                int closestTile = Integer.MAX_VALUE;
                for(MapInfo tile : tiles){
                    if(tile.hasCheeseMine() && tile.getMapLocation().distanceSquaredTo(rc.getLocation()) < closestTile){
                        target = tile.getMapLocation();
                        closestTile = tile.getMapLocation().distanceSquaredTo(rc.getLocation());
                    }
                }
                ${bugNav.call("rc.getLocation().directionTo(target)")};
                break;
        }
    `
}), chooseKingState = new StaticFunction({
    signature: "void",
    name: "chooseKingState",
    args: [],
    throws: "GameActionException",
    body: `
    // We calculate our cheese rate to determine if we are able to breed or not
    if(${turnCount.ref()} % ${CHEESE_RATE_TURNS} == 0){
        double cheeseRate = (rc.getAllCheese() - ${lastCheeseValue.ref()}) / ${CHEESE_RATE_TURNS};
        // Formula is as follows rc.getAllCheese() - current cost of a rat + cheese rate if this is over our number of kings * 2 * 1000 so there base rate + a margin of 1000
        if(rc.getAllCheese() - rc.getCurrentRatCost() + cheeseRate >= ${ratKingCount.ref()} * 2 * 100){
            ${ratKingState.ref()} = ${ratKingStates.ref()}.BREED;
        } else ${ratKingState.ref()} = ${ratKingStates.ref()}.DO_NOTHING;
        // We reset the counter
        ${lastCheeseValue.ref()} = rc.getAllCheese();
    }
    if(rc.senseNearbyRobots(-1, rc.getTeam().opponent()).length > 0 || rc.senseNearbyRobots(-1, Team.NEUTRAL).length > 0) ${ratKingState.ref()} = ${ratKingStates.ref()}.RUN;
    else if(${ratKingState.ref()} == ${ratKingStates.ref()}.RUN) ${ratKingState.ref()} = ${ratKingStates.ref()}.DO_NOTHING;
    if(${ratKingState.ref()} == ${ratKingStates.ref()}.DO_NOTHING){
        MapInfo[] mapInfos = rc.senseNearbyMapInfos();
        boolean foundCheeseMine = false;
        for(MapInfo tile : mapInfos){
            if(tile.hasCheeseMine() && tile.getMapLocation().distanceSquaredTo(rc.getLocation()) <= 6){
                foundCheeseMine = true;
                break;
            }
        }
        if(!foundCheeseMine){
            ${ratKingState.ref()} = ${ratKingStates.ref()}.EXPLORE;
        }else ${ratKingState.ref()} = ${ratKingStates.ref()}.DO_NOTHING;
    }
    `
}), runKing = new StaticFunction(
    {
        signature: "void",
        name: "runKing",
        args: [],
        throws: "GameActionException",
        body: `
        System.out.println(${ratKingState.ref()}.name());
        // Report king location
        ${reportKingLocation.call()};
        ${chooseKingState.call()};
        ${executeKingState.call()};
        `
    }
), clearBabyRatVariables = new StaticFunction({
    signature: "void",
    name: "clearBabyRatVariables",
    args: [],
    body: `
    ${enemyRobots.reset()};
    ${enemyRobotsLength.reset()};
    ${allRobots.reset()};
    ${allRobotsLength.reset()};
    ${ratKings.reset()};
    ${ratKingsLength.reset()};
    ${passableLocations.reset()};
    ${passableLocationsLength.reset()};
    ${visibleCheeseLocations.reset()};
    ${visibleCheeseLocationsLength.reset()};
    ${visibleDirtLocations.reset()};
    ${visibleDirtLocationsLength.reset()};
    ${visiblePassableLocations.reset()};
    ${visiblePassableLocationsLength.reset()};
    ${robotEncoding.reset()};
    ${lastRobotPassSize.reset()};
    if(${turnCount.ref()} % 4 == 0) ${mapEncoding.reset()};
    `

}), scoreMapInfo = new StaticFunction({
    signature: "double",
    name: "scoreMapInfo",
    args: ["MapInfo map"],
    body: `if(map.isWall()) return 1.0;
        if(map.hasCheeseMine()) return 2.0;
        if(map.isDirt()) return 3.0 + map.getCheeseAmount() / 1000;
        return 4.0 + map.getTrap().ordinal() + map.getCheeseAmount() / 1000;`
}), scoreRobotInfo = new StaticFunction({
    signature: "double",
    name: "scoreRobotInfo",
    args: ["RobotInfo robot"],
    body: `
    RobotEncoder.activate(robot.getTeam().isPlayer() ? 0d : 1d, (double) robot.getHealth(), (double) robot.getLocation().x, (double) robot.getLocation().y, (double) robot.getDirection().ordinal(), (double) robot.getType().ordinal(), (double) robot.getRawCheeseAmount(), robot.getCarryingRobot() != null ? 1d: 0d);
    return ${getFlattenedModelResultsWithStaticName("RobotEncoder")[0]};
    `
}), encodeAvailableMapInfo = new StaticFunction(
    {
        signature: "void",
        name: "encodeAvailableMapInfo",
        args: [],
        throws: "GameActionException",
        body: `
        MapInfo[] sensedMap = rc.senseNearbyMapInfos();
        ${visibleCheeseLocations.reset()};
        ${visibleCheeseLocationsLength.reset()};
        ${visibleDirtLocations.reset()};
        ${visibleDirtLocationsLength.reset()};
        ${visiblePassableLocations.reset()};
        ${visiblePassableLocationsLength.reset()};
        ${javaify.compileUnrolledLoop({
            maximumSize: MAX_TILES_PROCESSED_PER_CALL,
            lengthReference: `sensedMap.length`,
            loopCallback(index) {
                let tile = `sensedMap[${index}]`;
                let robotLocation = `rc.getLocation()`;
                let tileLocation = `${tile}.getMapLocation()`;
                let mapEncodingLocation = mapEncoding.get(`(${tileLocation}.x - ${robotLocation}.x + ${ROBOT_VISION_RADIUS}) * ${MAP_ENCODING_WIDTH} + ${tileLocation}.x -${robotLocation}.x +${ROBOT_VISION_RADIUS}`);
                return `
                ${mapEncodingLocation} = ${scoreMapInfo.call(tile)};
                if(${tileLocation}.isAdjacentTo(rc.getLocation())){
                    if(${tile}.isPassable()){
                        ${passableLocations.get(`${passableLocationsLength.ref()}++`)} = ${tile};
                        if(!${tile}.hasCheeseMine()) ${visiblePassableLocations.get(`${visiblePassableLocationsLength.ref()}++`)} = ${tile};
                    }
                    if(${tile}.getCheeseAmount() > 0) ${visibleCheeseLocations.get(`${visibleCheeseLocationsLength.ref()}++`)} = ${tile};
                    if(${tile}.isDirt()) ${visibleDirtLocations.get(`${visibleDirtLocationsLength.ref()}++`)} = ${tile};
                }
                `;
            }
        }).compiledString}
        `
    }
), encodeAvailableRobotInfo = new StaticFunction({
    signature: "void",
    name: "encodeAvailableRobotInfo",
    args: [],
    body: `
    RobotInfo[] sensedRobots = rc.senseNearbyRobots();
    int length = Math.min(sensedRobots.length + ${lastRobotPassSize.ref()}, Math.min(${MAX_ROBOTS_PROCESSED} - ${lastRobotPassSize.ref()}, sensedRobots.length));
    ${enemyRobots.reset()};
${enemyRobotsLength.reset()};
${allRobots.reset()};
${allRobotsLength.reset()};
${ratKings.reset()};
    ${ratKingsLength.reset()};
    ${javaify.compileSwitchStatement({
        switchCondition: "length - 1",
        caseCallback(index) {
            let label = MAX_ROBOTS_PROCESSED - index;
            let robot = `sensedRobots[${label}]`;
            return {
                label,
                body: `
                ${robotEncoding.get(`${label} + ${lastRobotPassSize.ref()}`)} = ${scoreRobotInfo.call(robot)};
                if(${robot}.getLocation().isAdjacentTo(rc.getLocation()) || (${robot}.getType() == UnitType.RAT_KING && ${robot}.getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                    if(${robot}.getTeam().isPlayer() && ${robot}.getType() == UnitType.RAT_KING){
                        ${ratKings.get(`${ratKingsLength.ref()}++`)} = ${robot};
                    }else{
                    if(!${robot}.getTeam().isPlayer()) ${enemyRobots.get(`${enemyRobotsLength.ref()}++`)} = ${robot};
                    if(${robot}.getType() != UnitType.RAT_KING) ${allRobots.get(`${allRobotsLength.ref()}++`)} = ${robot};
                    } 
                }
                `,
                stop: index == MAX_ROBOTS_PROCESSED
            }
        }
    }).compiledString}
    ${lastRobotPassSize.ref()} = sensedRobots.length;
    `
}), turnToNewDirection = new StaticFunction({
    signature: "void",
    name: "turnToNewDirection",
    args: [],
    throws: "GameActionException",
    body: `
    TurnEncoder.activate((double)${squeak.ref()},${getFlattenedModelResultsWithStaticName("TurnEncoder")[0]},${scoreRobotInfo.call(`rc.senseRobot(rc.getID())`)}, ${getFlattenedModelResultsWithStaticName("MainEncoder").join(",")});
    ${javaify.compileSwitchStatement({
        switchCondition: `(int) Math.floor(${getFlattenedModelResultsWithStaticName("TurnEncoder")[0]} * 7)`,
        caseCallback(index) {
            return {
                label: index,
                body: `
                if(rc.canTurn(${DIRECTIONS[index]})) rc.turn(${DIRECTIONS[index]});
                break;
                `,
                stop: index == 7
            }
        }
    }).compiledString}
    `
}), encodeSharedArrayRatKing = new StaticFunction({
    signature: "double",
    name: "encodeSharedArrayRatKing",
    args: ["int index"],
    throws: "GameActionException",
    body: `int slotIndex = index * ${KING_MESSAGE_SLOTS};
    // If this slot is empty return zero
    if(rc.readSharedArray(slotIndex) == 0) return 0d;
    PositionEncoder.activate((double) rc.readSharedArray(slotIndex + 1), (double) rc.readSharedArray(slotIndex + 2));
    return ${getFlattenedModelResultsWithStaticName("PositionEncoder")[0]};
    `
}), robotHeuristic = new StaticFunction({
    signature: "double",
    name: "robotHeuristic",
    args: ["RobotInfo robot", "double moveType"],
    body: `
    RobotHeuristic.activate(${scoreRobotInfo.call("robot")}, moveType);
    return ${getFlattenedModelResultsWithStaticName("RobotHeuristic")[0]};
    `
}), tileHeuristic = new StaticFunction({
    signature: "double",
    name: "tileHeuristic",
    args: ["MapInfo tile", "double moveType"],
    body: `
    TileHeuristic.activate(${scoreMapInfo.call("tile")}, moveType);
    return ${getFlattenedModelResultsWithStaticName("TileHeuristic")[0]};
    `
}), chooseBestRobot = new StaticFunction({
    signature: "RobotInfo",
    name: "chooseBestRobot",
    args: ["RobotInfo[] robots", "int length", "double moveType"],
    body: `
    RobotInfo bestRobot = null; 
    double bestScore = Double.NEGATIVE_INFINITY;
    double score;
    ${javaify.compileUnrolledLoop(
        {
            maximumSize: 8,
            lengthReference: "length",
            loopCallback(index) {
                return `
                score = ${robotHeuristic.call(`robots[${index}]`, `moveType`)};
                if(score > bestScore){
                    bestScore = score;
                    bestRobot = robots[${index}];
                }
                `;
            }
        }
    ).compiledString}
    return bestRobot;
    `
}), chooseBestTile = new StaticFunction({
    signature: "MapInfo",
    name: "chooseBestTile",
    args: ["MapInfo[] tiles", "int length", "double moveType"],
    body: `
    MapInfo bestTile = null; 
    double bestScore = Double.NEGATIVE_INFINITY;
    double score;
    ${javaify.compileUnrolledLoop(
        {
            maximumSize: 8,
            lengthReference: "length",
            loopCallback(index) {
                return `
                score = ${tileHeuristic.call(`tiles[${index}]`, `moveType`)};
                if(score > bestScore){
                    bestScore = score;
                    bestTile = tiles[${index}];
                }
                `;
            }
        }
    ).compiledString}
    return bestTile;`}),
    chooseAction = new StaticFunction({
        signature: "void",
        name: "chooseAction",
        args: [],
        throws: "GameActionException",
        body: `
    RobotInfo robot;
    MapInfo tile;
    ActionNetwork.activate(${getFlattenedModelResultsWithStaticName("MainEncoder").join(",")},${getFlattenedModelResultsWithStaticName("ActionNetwork")[0]});
    switch((int) Math.floor(${getFlattenedModelResultsWithStaticName("ActionNetwork")[0]} * 11.0)){
        // Do nothing
        case 0:
            break;
        // Attack
        case 1:
            // We don't have any enemies
            if(${enemyRobotsLength.ref()} == 0) break;
            robot = ${chooseBestRobot.call(`${enemyRobots.ref()}`, `${enemyRobotsLength.ref()}`, getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            if(!rc.canAttack(robot.getLocation())) break;
            rc.attack(robot.getLocation(), Math.min(2, rc.getAllCheese()));
            break;
        // Ratnap/Carry
        case 2:
            // We don't have any ratnap targets
            if(${allRobotsLength.ref()} == 0) break;
            robot = ${chooseBestRobot.call(`${allRobots.ref()}`, `${allRobotsLength.ref()}`, getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            if(!rc.canCarryRat(robot.getLocation())) break;
            rc.carryRat(robot.getLocation());
            break;
        // Throw the rat
        case 3:
            if(!rc.canThrowRat()) break;
            rc.throwRat();
            break;
        // Drop the rat
        case 4:
            // We can't drop the rat anywhere
            if(${passableLocationsLength.ref()} == 0) break;
            tile = ${chooseBestTile.call(`${passableLocations.ref()}`, `${passableLocationsLength.ref()}`, getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            // Can't drop him
            if(!rc.canDropRat(rc.getLocation().directionTo(tile.getMapLocation()))) break;
            rc.dropRat(rc.getLocation().directionTo(tile.getMapLocation()));
            break;
        // Become the rat king
        case 5:
            if(!rc.canBecomeRatKing()) break;
            rc.becomeRatKing();
            break;
        // Pickup cheese
        case 6:
            if(${visibleCheeseLocationsLength.ref()} == 0) break;
            tile = ${chooseBestTile.call(`${visibleCheeseLocations.ref()}`, `${visibleCheeseLocationsLength.ref()}`, getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            if(!rc.canPickUpCheese(tile.getMapLocation())) break;
            rc.pickUpCheese(tile.getMapLocation());
            break;
        // Transfer cheese
        case 7:
            if(${ratKingsLength.ref()} == 0) break;
            robot = ${chooseBestRobot.call(`${ratKings.ref()}`, `${ratKingsLength.ref()}`, getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            // We transfer all of our cheese
            if(!rc.canTransferCheese(robot.getLocation(), rc.getRawCheese())) break;
            rc.transferCheese(robot.getLocation(), rc.getRawCheese());
            break;
        // Pickup dirt
        case 8:
            if(${visibleDirtLocationsLength.ref()} == 0) break;
            // Why have I been using template strings lmao
            tile = ${chooseBestTile.call(visibleDirtLocations.ref(), visibleDirtLocationsLength.ref(), getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            if(!rc.canRemoveDirt(tile.getMapLocation())) break;
            rc.removeDirt(tile.getMapLocation());
            break;
        // Place dirt
        case 9:
            if(${visiblePassableLocationsLength.ref()} == 0) break;
            tile = ${chooseBestTile.call(visiblePassableLocations.ref(), visiblePassableLocationsLength.ref(), getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            if(!rc.canPlaceDirt(tile.getMapLocation())) break;
            rc.placeDirt(tile.getMapLocation());
            break;
        // Place cat trap
        case 10:
             if(${visiblePassableLocationsLength.ref()} == 0) break;
            tile = ${chooseBestTile.call(visiblePassableLocations.ref(), visiblePassableLocationsLength.ref(), getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            if(!rc.canPlaceCatTrap(tile.getMapLocation())) break;
            rc.placeCatTrap(tile.getMapLocation());
            break;
        // Place a rat trap
        case 11:
             if(${visiblePassableLocationsLength.ref()} == 0) break;
            tile = ${chooseBestTile.call(visiblePassableLocations.ref(), visiblePassableLocationsLength.ref(), getFlattenedModelResultsWithStaticName("ActionNetwork")[0])};
            if(!rc.canPlaceRatTrap(tile.getMapLocation())) break;
            rc.placeRatTrap(tile.getMapLocation());
            break;
    }
    `
    }), chooseMove = new StaticFunction({
        signature: "void",
        name: "chooseMove",
        throws: "GameActionException",
        args: [],
        body: `
        MovementNetwork.activate(${getFlattenedModelResultsWithStaticName("MainEncoder").join(",")},${getFlattenedModelResultsWithStaticName("MovementNetwork")[0]});
        ${javaify.compileSwitchStatement({
            switchCondition: `(int) Math.floor(${getFlattenedModelResultsWithStaticName("MovementNetwork")[0]} * 8.0)`,
            caseCallback(index) {
                let label = index;
                return {
                    label,
                    body: `
                    if(!rc.canMove(${DIRECTIONS[label]})) break;
                    if(rc.getDirection() == ${DIRECTIONS[label]}) rc.moveForward();
                    else rc.move(${DIRECTIONS[label]});
                    break;
                    `,
                    stop: index == 8
                }
            }
        }).compiledString}
        `
    }), squeakNewInformation = new StaticFunction({
        signature: "void",
        name: "squeakNewInformation",
        args: [],
        throws: "GameActionException",
        body: `
        SqueakEncoder.activate(${getFlattenedModelResultsWithStaticName("MainEncoder").join(",")});
        rc.squeak(Float.floatToIntBits((float) ${getFlattenedModelResultsWithStaticName("SqueakEncoder")[0]}));
        `
    }),
    runBabyRat = new StaticFunction({
        signature: "void",
        name: "runBabyRat",
        args: [],
        throws: "GameActionException",
        body: `
    // Clear our variables
    ${clearBabyRatVariables.call()};
    // Read squeaks
    Message[] squeaks = ${rc.ref()}.readSqueaks(${rc.ref()}.getRoundNum());
    // This reassignment technique could essentially be viewed as orders based off of a spawn hierarchy
    if(squeaks.length > 0) ${squeak.ref()}=Float.intBitsToFloat(squeaks[0].getBytes());
    // Save our direction
    Direction previousDir = rc.getDirection();
    // Compute the first pass for our map
    ${encodeAvailableMapInfo.call()};
    ${encodeAvailableRobotInfo.call()};
    // Compute the new direction to turn
    ${turnToNewDirection.call()};
    // If it is a different direction, this is so the visible robots aren't duplicated
    if(rc.getDirection() != previousDir){
        // encode the new robot info
        ${encodeAvailableRobotInfo.call()};
        // encode the new map info
        ${encodeAvailableMapInfo.call()};
    }
    MapConvolutionEncoder.activate(${javaify.compileInputFromArrayDefinition({
            arrayReference: mapEncoding.ref(),
            arraySize: mapEncoding.length
        }).compiledString});
    MainEncoder.activate(
    ${getFlattenedModelResultsWithStaticName("MapConvolutionEncoder").join(",")}, 
    ${javaify.compileInputFromArrayDefinition({
            arrayReference: robotEncoding.ref(),
            arraySize: robotEncoding.length
        }).compiledString}, ${scoreRobotInfo.call(`rc.senseRobot(rc.getID())`)},
    (double) ${squeak.ref()},rc.isBeingThrown() ? 1d : 0d,rc.isBeingCarried() ? 1d : 0d ,(double) rc.getMapWidth(), (double) rc.getMapHeight(), (double) rc.getCurrentRatCost(), (double) rc.getDirt(), (double) rc.getGlobalCheese(), 
    ${javaify.compileLoopedArguments({
            loopCallback(index) {
                return {
                    arg: encodeSharedArrayRatKing.call(index),
                    stop: index == MAX_KINGS - 1
                }
            }
        }).compiledString}, ${getFlattenedModelResultsWithStaticName("ActionNetwork").join(",")}, ${getFlattenedModelResultsWithStaticName("MovementNetwork").join(",")}
    );
    ${chooseAction.call()};
    ${chooseMove.call()};
    ${squeakNewInformation.call()};
    `
    });
javaify.outputRobotPlayer({
    constants: [turnCount, rc, enemyRobots, enemyRobotsLength, allRobots, allRobotsLength, ratKings, ratKingsLength, passableLocations, passableLocationsLength, visibleCheeseLocations, visibleCheeseLocationsLength, visibleDirtLocations, visibleDirtLocationsLength, visiblePassableLocations, visiblePassableLocationsLength, mapEncoding, robotEncoding, squeak, kingIndex, lastRobotPassSize, lastCheeseValue, ratKingStates, ratKingState, ratKingCount, randomGeneratorStep],
    run: `
    int bytecode = Clock.getBytecodeNum();
    if(rc.getRoundNum() == ${MAX_ROUNDS}) rc.resign();
    RobotPlayer.${rc.ref()} = rc;
    ${turnCount.ref()} += 1;
    switch(${rc.ref()}.getType()){
        case BABY_RAT:
            ${runBabyRat.call()};
            break;
        case RAT_KING:
            ${runKing.call()};
            break;
        default:
            break;
    }
    //System.out.println(Clock.getBytecodeNum() - bytecode);
    `,
    functions: [runKing, clearBabyRatVariables, runBabyRat, scoreMapInfo, encodeAvailableMapInfo, encodeAvailableRobotInfo, scoreRobotInfo, turnToNewDirection, encodeSharedArrayRatKing, chooseAction, tileHeuristic, robotHeuristic, chooseBestRobot, chooseBestTile, chooseMove, squeakNewInformation, reportKingLocation, executeKingState, chooseKingState, randomGenerator, bugNav]
});
