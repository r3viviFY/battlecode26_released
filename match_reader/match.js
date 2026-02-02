const { SpawnAction, RobotType, UpgradeToRatKing } = require("./battlecode/schema");
const { unionToAction } = require("./battlecode/schema/action");

class Match {
    constructor({
        header
    }) {
        this.header = header;
        this.map = header.map();
        this.rounds = [];
        this.footer = null;
        this.bodies = {};
    }
    addNewRound(round) {
        for (let i = 0; i < round.turnsLength(); i++) {
            let turn = round.turns(i);
            if (!turn.actionsLength()) continue;
            for (let i = 0; i < turn.actionsTypeLength(); i++) {
                const actionType = turn.actionsType(i);
                const action =
                    unionToAction(actionType, (obj) => turn.actions(i, obj));
                if (action instanceof SpawnAction) {
                    this.bodies[action.id()] = { team: action.team(), type: action.robotType()};
                }
                if(action instanceof UpgradeToRatKing){
                    this.bodies[action.phantom()].type = RobotType.RAT_KING;
                }
            }
        }
        this.rounds.push(round);
    }
    addMatchFooter(footer) {
        this.footer = footer;
    }
}
module.exports = {
    Match
}