const flatbuffers = require("flatbuffers");
const schema = require("./battlecode/schema.js");
const {ungzip} = require("pako");
const assert = require("assert");
const { Match } = require("./match.js");
/**
 * Shameless copy and pasting to read match files
 */
class Game {
    static nextID = 0;
    constructor(wrapper) {
        const eventCount = wrapper.eventsLength()
        const eventSlot = new schema.EventWrapper() // not sure what this is for, probably better performance (this is how it was done in the old client)
        this.matches = [];
        // load header and metadata =============================================================================
        const gameHeaderEvent = wrapper.events(0, eventSlot) ?? assert.fail('Event was null')
        assert(gameHeaderEvent.eType() === schema.Event.GameHeader, 'First event must be GameHeader')
        const gameHeader = gameHeaderEvent.e(new schema.GameHeader())
        this.winner = null;
        this.teams = [
            gameHeader.teams(0) ?? assert.fail('Team 0 was null'),
            gameHeader.teams(1) ?? assert.fail('Team 1 was null')
        ]

        // load constants
        this.constants = gameHeader.constants() ?? assert.fail('Constants was null')

        // load metadata
        this.robotTypeMetadata = new Map()
        for (let i = 0; i < gameHeader.robotTypeMetadataLength(); i++) {
            const metadata = gameHeader.robotTypeMetadata(i);
            this.robotTypeMetadata.set(metadata.type(), metadata)
        }

        // load all other events  ==========================================================================================
        for (let i = 1; i < eventCount; i++) {
            const event = wrapper.events(i, eventSlot) ?? assert.fail('Event was null')
            this.addEvent(event);
        }

        this.id = Game.nextID++
    }

    get complete() {
        return this.winner !== null
    }

    forEachMatch(func){
        for(let match of this.matches){
            func(match);
        }
    }
    /*
     * Adds a new game event to the game.
     */
    addEvent(event){
        switch (event.eType()) {
            case schema.Event.GameHeader: {
                assert(false, 'Cannot add another GameHeader event to Game')
            }
            case schema.Event.MatchHeader: {
                const header = event.e(new schema.MatchHeader());
                this.matches.push(new Match({
                    header: header
                }));
                this.currentMatch = this.matches[this.matches.length - 1]
                return
            }
            case schema.Event.Round: {
                assert(
                    this.matches.length > 0,
                    'Cannot add Round event to Game if no MatchHeaders have been added first'
                )
                const round = event.e(new schema.Round())
                this.matches[this.matches.length - 1].addNewRound(round)
                return
            }
            case schema.Event.MatchFooter: {
                assert(
                    this.matches.length > 0,
                    'Cannot add MatchFooter event to Game if no MatchHeaders have been added first'
                )
                const footer = event.e(new schema.MatchFooter())
                this.matches[this.matches.length - 1].addMatchFooter(footer)
                return
            }
            case schema.Event.GameFooter: {
                assert(this.winner === null, 'Cannot add another GameFooter event to Game')
                const footer = event.e(new schema.GameFooter())
                this.winner = this.teams[footer.winner() - 1]
                return
            }
            default: {
                console.log(`Unknown event type: ${event.eType()}`)
                return
            }
        }
    }

    getTeamByID(id){
        for (const team of this.teams) if (team.id === id) return team
        throw new Error(`Team '${id}' not found`)
    }
    getTeamByPackageName(packageName){
        for(let team of this.teams){
            if(team.packageName() == packageName) return team;
        }
    }

    /**
     * Load a full game from a gzipped ArrayBuffer containing a GameWrapper.
     *
     * Do not mutate `data` after calling this function!
     */
    static loadFullGameRaw(data){
        const ungzipped = ungzip(new Uint8Array(data))
        const wrapper = schema.GameWrapper.getRootAsGameWrapper(new flatbuffers.ByteBuffer(ungzipped))
        return new Game(wrapper)
    }
}
module.exports = {
    Game
};