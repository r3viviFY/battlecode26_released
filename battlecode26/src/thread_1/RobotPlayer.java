
        package thread_1;
        import thread_1.*;
        import battlecode.common.*;
        public class RobotPlayer{
            // Static variable definitions
            static int moveCount = 0;static int turnCount = 0;static RobotController rc = null;static RobotInfo[] enemyRobots = new RobotInfo[8];static int enemyRobotsLength = 0;static RobotInfo[] allRobots = new RobotInfo[8];static int allRobotsLength = 0;static RobotInfo[] ratKings = new RobotInfo[8];static int ratKingsLength = 0;static MapInfo[] passableLocations = new MapInfo[8];static int passableLocationsLength = 0;static MapInfo[] visibleCheeseLocations = new MapInfo[8];static int visibleCheeseLocationsLength = 0;static MapInfo[] visibleDirtLocations = new MapInfo[8];static int visibleDirtLocationsLength = 0;static MapInfo[] visiblePassableLocations = new MapInfo[8];static int visiblePassableLocationsLength = 0;static double[] mapEncoding = new double[81];static double[] robotEncoding = new double[20];static float squeak = 0f;static int kingIndex = -1;static int lastRobotPassSize = 0;static int lastCheeseValue = GameConstants.INITIAL_TEAM_CHEESE;static enum ratKingStates {
                BREED,
                RUN,
                EXPLORE,
                DO_NOTHING
            };static ratKingStates ratKingState = ratKingStates.DO_NOTHING;static int ratKingCount = 0;static int randomGeneratorStep = 0;
            public static void run(RobotController rc) throws GameActionException {
                while(true){
                    try{
                    
            int bytecode = Clock.getBytecodeNum();
            if(rc.getRoundNum() == 2001) rc.resign();
            RobotPlayer.rc = rc;
            turnCount += 1;
            switch(rc.getType()){
                case BABY_RAT:
                    runBabyRat();
                    break;
                case RAT_KING:
                    runKing();
                    break;
                default:
                    break;
            }
            //System.out.println(Clock.getBytecodeNum() - bytecode);
            
        }catch(GameActionException e){
            e.printStackTrace();
            // Do nothing
        }finally{
                    Clock.yield();
        }
                }
            }
            static void runKing() throws GameActionException{
            
                System.out.println(ratKingState.name());
                // Report king location
                reportKingLocation();
                chooseKingState();
                executeKingState();
                
        }
static void clearBabyRatVariables() {
            
            enemyRobots = new RobotInfo[8];
            enemyRobotsLength = 0;
            allRobots = new RobotInfo[8];
            allRobotsLength = 0;
            ratKings = new RobotInfo[8];
            ratKingsLength = 0;
            passableLocations = new MapInfo[8];
            passableLocationsLength = 0;
            visibleCheeseLocations = new MapInfo[8];
            visibleCheeseLocationsLength = 0;
            visibleDirtLocations = new MapInfo[8];
            visibleDirtLocationsLength = 0;
            visiblePassableLocations = new MapInfo[8];
            visiblePassableLocationsLength = 0;
            robotEncoding = new double[20];
            lastRobotPassSize = 0;
            if(turnCount % 4 == 0) mapEncoding = new double[81];
            
        }
static void runBabyRat() throws GameActionException{
            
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
            if(turnCount < moveCount){
                Direction randomTurn = direction[(int) (randomGenerator() * direction.length)];
                        Direction randomMove = direction[(int) (randomGenerator() * direction.length)];
                        if(rc.canTurn(randomTurn)) rc.turn(randomTurn);
                        if(rc.canMove(randomMove)) rc.move(randomMove);
            }
            // Clear our variables
            clearBabyRatVariables();
            // Read squeaks
            Message[] squeaks = rc.readSqueaks(rc.getRoundNum());
            // This reassignment technique could essentially be viewed as orders based off of a spawn hierarchy
            if(squeaks.length > 0) squeak=Float.intBitsToFloat(squeaks[0].getBytes());
            // Save our direction
            Direction previousDir = rc.getDirection();
            // Compute the first pass for our map
            encodeAvailableMapInfo();
            encodeAvailableRobotInfo();
            // Compute the new direction to turn
            turnToNewDirection();
            // If it is a different direction, this is so the visible robots aren't duplicated
            if(rc.getDirection() != previousDir){
                // encode the new robot info
                encodeAvailableRobotInfo();
                // encode the new map info
                encodeAvailableMapInfo();
            }
            MapConvolutionEncoder.activate(mapEncoding[0],mapEncoding[1],mapEncoding[2],mapEncoding[3],mapEncoding[4],mapEncoding[5],mapEncoding[6],mapEncoding[7],mapEncoding[8],mapEncoding[9],mapEncoding[10],mapEncoding[11],mapEncoding[12],mapEncoding[13],mapEncoding[14],mapEncoding[15],mapEncoding[16],mapEncoding[17],mapEncoding[18],mapEncoding[19],mapEncoding[20],mapEncoding[21],mapEncoding[22],mapEncoding[23],mapEncoding[24],mapEncoding[25],mapEncoding[26],mapEncoding[27],mapEncoding[28],mapEncoding[29],mapEncoding[30],mapEncoding[31],mapEncoding[32],mapEncoding[33],mapEncoding[34],mapEncoding[35],mapEncoding[36],mapEncoding[37],mapEncoding[38],mapEncoding[39],mapEncoding[40],mapEncoding[41],mapEncoding[42],mapEncoding[43],mapEncoding[44],mapEncoding[45],mapEncoding[46],mapEncoding[47],mapEncoding[48],mapEncoding[49],mapEncoding[50],mapEncoding[51],mapEncoding[52],mapEncoding[53],mapEncoding[54],mapEncoding[55],mapEncoding[56],mapEncoding[57],mapEncoding[58],mapEncoding[59],mapEncoding[60],mapEncoding[61],mapEncoding[62],mapEncoding[63],mapEncoding[64],mapEncoding[65],mapEncoding[66],mapEncoding[67],mapEncoding[68],mapEncoding[69],mapEncoding[70],mapEncoding[71],mapEncoding[72],mapEncoding[73],mapEncoding[74],mapEncoding[75],mapEncoding[76],mapEncoding[77],mapEncoding[78],mapEncoding[79],mapEncoding[80]);
            MainEncoder.activate(
            MapConvolutionEncoder.RES284_0,MapConvolutionEncoder.RES284_1,MapConvolutionEncoder.RES284_2,MapConvolutionEncoder.RES284_3,MapConvolutionEncoder.RES284_4,MapConvolutionEncoder.RES284_5,MapConvolutionEncoder.RES284_6,MapConvolutionEncoder.RES284_7,MapConvolutionEncoder.RES284_8,MapConvolutionEncoder.RES284_9,MapConvolutionEncoder.RES284_10,MapConvolutionEncoder.RES284_11,MapConvolutionEncoder.RES284_12,MapConvolutionEncoder.RES284_13,MapConvolutionEncoder.RES284_14,MapConvolutionEncoder.RES284_15,MapConvolutionEncoder.RES284_16,MapConvolutionEncoder.RES284_17,MapConvolutionEncoder.RES284_18,MapConvolutionEncoder.RES284_19,MapConvolutionEncoder.RES284_20,MapConvolutionEncoder.RES284_21,MapConvolutionEncoder.RES284_22,MapConvolutionEncoder.RES284_23,MapConvolutionEncoder.RES284_24,MapConvolutionEncoder.RES284_25,MapConvolutionEncoder.RES284_26,MapConvolutionEncoder.RES284_27,MapConvolutionEncoder.RES284_28,MapConvolutionEncoder.RES284_29,MapConvolutionEncoder.RES284_30,MapConvolutionEncoder.RES284_31,MapConvolutionEncoder.RES284_32,MapConvolutionEncoder.RES284_33,MapConvolutionEncoder.RES284_34,MapConvolutionEncoder.RES284_35,MapConvolutionEncoder.RES284_36,MapConvolutionEncoder.RES284_37,MapConvolutionEncoder.RES284_38,MapConvolutionEncoder.RES284_39,MapConvolutionEncoder.RES284_40,MapConvolutionEncoder.RES284_41,MapConvolutionEncoder.RES284_42,MapConvolutionEncoder.RES284_43,MapConvolutionEncoder.RES284_44,MapConvolutionEncoder.RES284_45,MapConvolutionEncoder.RES284_46,MapConvolutionEncoder.RES284_47,MapConvolutionEncoder.RES284_48, 
            robotEncoding[0],robotEncoding[1],robotEncoding[2],robotEncoding[3],robotEncoding[4],robotEncoding[5],robotEncoding[6],robotEncoding[7],robotEncoding[8],robotEncoding[9],robotEncoding[10],robotEncoding[11],robotEncoding[12],robotEncoding[13],robotEncoding[14],robotEncoding[15],robotEncoding[16],robotEncoding[17],robotEncoding[18],robotEncoding[19], scoreRobotInfo(rc.senseRobot(rc.getID())),
            (double) squeak,rc.isBeingThrown() ? 1d : 0d,rc.isBeingCarried() ? 1d : 0d ,(double) rc.getMapWidth(), (double) rc.getMapHeight(), (double) rc.getCurrentRatCost(), (double) rc.getDirt(), (double) rc.getGlobalCheese(), 
            encodeSharedArrayRatKing(0),encodeSharedArrayRatKing(1),encodeSharedArrayRatKing(2),encodeSharedArrayRatKing(3),encodeSharedArrayRatKing(4), ActionNetwork.RES250_0, MovementNetwork.RES262_0
            );
            chooseAction();
            chooseMove();
            squeakNewInformation();
            
        }
static double scoreMapInfo(MapInfo map) {
            if(map.isWall()) return 1.0;
                if(map.hasCheeseMine()) return 2.0;
                if(map.isDirt()) return 3.0 + map.getCheeseAmount() / 1000;
                return 4.0 + map.getTrap().ordinal() + map.getCheeseAmount() / 1000;
        }
static void encodeAvailableMapInfo() throws GameActionException{
            
                MapInfo[] sensedMap = rc.senseNearbyMapInfos();
                visibleCheeseLocations = new MapInfo[8];
                visibleCheeseLocationsLength = 0;
                visibleDirtLocations = new MapInfo[8];
                visibleDirtLocationsLength = 0;
                visiblePassableLocations = new MapInfo[8];
                visiblePassableLocationsLength = 0;
                switch(Math.min(8,sensedMap.length) - 1){case 7:
            
                        mapEncoding[(sensedMap[7].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[7].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[7]);
                        if(sensedMap[7].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[7].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[7];
                                if(!sensedMap[7].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[7];
                            }
                            if(sensedMap[7].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[7];
                            if(sensedMap[7].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[7];
                        }
                        
            case 6:
            
                        mapEncoding[(sensedMap[6].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[6].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[6]);
                        if(sensedMap[6].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[6].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[6];
                                if(!sensedMap[6].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[6];
                            }
                            if(sensedMap[6].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[6];
                            if(sensedMap[6].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[6];
                        }
                        
            case 5:
            
                        mapEncoding[(sensedMap[5].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[5].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[5]);
                        if(sensedMap[5].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[5].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[5];
                                if(!sensedMap[5].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[5];
                            }
                            if(sensedMap[5].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[5];
                            if(sensedMap[5].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[5];
                        }
                        
            case 4:
            
                        mapEncoding[(sensedMap[4].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[4].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[4]);
                        if(sensedMap[4].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[4].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[4];
                                if(!sensedMap[4].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[4];
                            }
                            if(sensedMap[4].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[4];
                            if(sensedMap[4].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[4];
                        }
                        
            case 3:
            
                        mapEncoding[(sensedMap[3].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[3].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[3]);
                        if(sensedMap[3].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[3].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[3];
                                if(!sensedMap[3].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[3];
                            }
                            if(sensedMap[3].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[3];
                            if(sensedMap[3].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[3];
                        }
                        
            case 2:
            
                        mapEncoding[(sensedMap[2].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[2].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[2]);
                        if(sensedMap[2].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[2].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[2];
                                if(!sensedMap[2].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[2];
                            }
                            if(sensedMap[2].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[2];
                            if(sensedMap[2].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[2];
                        }
                        
            case 1:
            
                        mapEncoding[(sensedMap[1].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[1].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[1]);
                        if(sensedMap[1].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[1].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[1];
                                if(!sensedMap[1].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[1];
                            }
                            if(sensedMap[1].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[1];
                            if(sensedMap[1].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[1];
                        }
                        
            case 0:
            
                        mapEncoding[(sensedMap[0].getMapLocation().x - rc.getLocation().x + 4) * 9 + sensedMap[0].getMapLocation().x -rc.getLocation().x +4] = scoreMapInfo(sensedMap[0]);
                        if(sensedMap[0].getMapLocation().isAdjacentTo(rc.getLocation())){
                            if(sensedMap[0].isPassable()){
                                passableLocations[passableLocationsLength++] = sensedMap[0];
                                if(!sensedMap[0].hasCheeseMine()) visiblePassableLocations[visiblePassableLocationsLength++] = sensedMap[0];
                            }
                            if(sensedMap[0].getCheeseAmount() > 0) visibleCheeseLocations[visibleCheeseLocationsLength++] = sensedMap[0];
                            if(sensedMap[0].isDirt()) visibleDirtLocations[visibleDirtLocationsLength++] = sensedMap[0];
                        }
                        
            }
                
        }
static void encodeAvailableRobotInfo() {
            
            RobotInfo[] sensedRobots = rc.senseNearbyRobots();
            int length = Math.min(sensedRobots.length + lastRobotPassSize, Math.min(20 - lastRobotPassSize, sensedRobots.length));
            enemyRobots = new RobotInfo[8];
        enemyRobotsLength = 0;
        allRobots = new RobotInfo[8];
        allRobotsLength = 0;
        ratKings = new RobotInfo[8];
            ratKingsLength = 0;
            switch(length - 1){case 20:
            
                        robotEncoding[20 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[20]);
                        if(sensedRobots[20].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[20].getType() == UnitType.RAT_KING && sensedRobots[20].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[20].getTeam() == rc.getTeam() && sensedRobots[20].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[20];
                            }else{
                            if(sensedRobots[20].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[20];
                            if(sensedRobots[20].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[20];
                            } 
                        }
                        
            case 19:
            
                        robotEncoding[19 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[19]);
                        if(sensedRobots[19].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[19].getType() == UnitType.RAT_KING && sensedRobots[19].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[19].getTeam() == rc.getTeam() && sensedRobots[19].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[19];
                            }else{
                            if(sensedRobots[19].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[19];
                            if(sensedRobots[19].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[19];
                            } 
                        }
                        
            case 18:
            
                        robotEncoding[18 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[18]);
                        if(sensedRobots[18].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[18].getType() == UnitType.RAT_KING && sensedRobots[18].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[18].getTeam() == rc.getTeam() && sensedRobots[18].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[18];
                            }else{
                            if(sensedRobots[18].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[18];
                            if(sensedRobots[18].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[18];
                            } 
                        }
                        
            case 17:
            
                        robotEncoding[17 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[17]);
                        if(sensedRobots[17].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[17].getType() == UnitType.RAT_KING && sensedRobots[17].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[17].getTeam() == rc.getTeam() && sensedRobots[17].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[17];
                            }else{
                            if(sensedRobots[17].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[17];
                            if(sensedRobots[17].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[17];
                            } 
                        }
                        
            case 16:
            
                        robotEncoding[16 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[16]);
                        if(sensedRobots[16].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[16].getType() == UnitType.RAT_KING && sensedRobots[16].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[16].getTeam() == rc.getTeam() && sensedRobots[16].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[16];
                            }else{
                            if(sensedRobots[16].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[16];
                            if(sensedRobots[16].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[16];
                            } 
                        }
                        
            case 15:
            
                        robotEncoding[15 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[15]);
                        if(sensedRobots[15].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[15].getType() == UnitType.RAT_KING && sensedRobots[15].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[15].getTeam() == rc.getTeam() && sensedRobots[15].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[15];
                            }else{
                            if(sensedRobots[15].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[15];
                            if(sensedRobots[15].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[15];
                            } 
                        }
                        
            case 14:
            
                        robotEncoding[14 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[14]);
                        if(sensedRobots[14].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[14].getType() == UnitType.RAT_KING && sensedRobots[14].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[14].getTeam() == rc.getTeam() && sensedRobots[14].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[14];
                            }else{
                            if(sensedRobots[14].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[14];
                            if(sensedRobots[14].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[14];
                            } 
                        }
                        
            case 13:
            
                        robotEncoding[13 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[13]);
                        if(sensedRobots[13].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[13].getType() == UnitType.RAT_KING && sensedRobots[13].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[13].getTeam() == rc.getTeam() && sensedRobots[13].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[13];
                            }else{
                            if(sensedRobots[13].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[13];
                            if(sensedRobots[13].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[13];
                            } 
                        }
                        
            case 12:
            
                        robotEncoding[12 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[12]);
                        if(sensedRobots[12].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[12].getType() == UnitType.RAT_KING && sensedRobots[12].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[12].getTeam() == rc.getTeam() && sensedRobots[12].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[12];
                            }else{
                            if(sensedRobots[12].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[12];
                            if(sensedRobots[12].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[12];
                            } 
                        }
                        
            case 11:
            
                        robotEncoding[11 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[11]);
                        if(sensedRobots[11].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[11].getType() == UnitType.RAT_KING && sensedRobots[11].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[11].getTeam() == rc.getTeam() && sensedRobots[11].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[11];
                            }else{
                            if(sensedRobots[11].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[11];
                            if(sensedRobots[11].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[11];
                            } 
                        }
                        
            case 10:
            
                        robotEncoding[10 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[10]);
                        if(sensedRobots[10].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[10].getType() == UnitType.RAT_KING && sensedRobots[10].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[10].getTeam() == rc.getTeam() && sensedRobots[10].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[10];
                            }else{
                            if(sensedRobots[10].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[10];
                            if(sensedRobots[10].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[10];
                            } 
                        }
                        
            case 9:
            
                        robotEncoding[9 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[9]);
                        if(sensedRobots[9].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[9].getType() == UnitType.RAT_KING && sensedRobots[9].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[9].getTeam() == rc.getTeam() && sensedRobots[9].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[9];
                            }else{
                            if(sensedRobots[9].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[9];
                            if(sensedRobots[9].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[9];
                            } 
                        }
                        
            case 8:
            
                        robotEncoding[8 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[8]);
                        if(sensedRobots[8].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[8].getType() == UnitType.RAT_KING && sensedRobots[8].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[8].getTeam() == rc.getTeam() && sensedRobots[8].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[8];
                            }else{
                            if(sensedRobots[8].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[8];
                            if(sensedRobots[8].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[8];
                            } 
                        }
                        
            case 7:
            
                        robotEncoding[7 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[7]);
                        if(sensedRobots[7].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[7].getType() == UnitType.RAT_KING && sensedRobots[7].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[7].getTeam() == rc.getTeam() && sensedRobots[7].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[7];
                            }else{
                            if(sensedRobots[7].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[7];
                            if(sensedRobots[7].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[7];
                            } 
                        }
                        
            case 6:
            
                        robotEncoding[6 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[6]);
                        if(sensedRobots[6].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[6].getType() == UnitType.RAT_KING && sensedRobots[6].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[6].getTeam() == rc.getTeam() && sensedRobots[6].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[6];
                            }else{
                            if(sensedRobots[6].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[6];
                            if(sensedRobots[6].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[6];
                            } 
                        }
                        
            case 5:
            
                        robotEncoding[5 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[5]);
                        if(sensedRobots[5].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[5].getType() == UnitType.RAT_KING && sensedRobots[5].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[5].getTeam() == rc.getTeam() && sensedRobots[5].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[5];
                            }else{
                            if(sensedRobots[5].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[5];
                            if(sensedRobots[5].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[5];
                            } 
                        }
                        
            case 4:
            
                        robotEncoding[4 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[4]);
                        if(sensedRobots[4].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[4].getType() == UnitType.RAT_KING && sensedRobots[4].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[4].getTeam() == rc.getTeam() && sensedRobots[4].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[4];
                            }else{
                            if(sensedRobots[4].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[4];
                            if(sensedRobots[4].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[4];
                            } 
                        }
                        
            case 3:
            
                        robotEncoding[3 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[3]);
                        if(sensedRobots[3].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[3].getType() == UnitType.RAT_KING && sensedRobots[3].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[3].getTeam() == rc.getTeam() && sensedRobots[3].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[3];
                            }else{
                            if(sensedRobots[3].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[3];
                            if(sensedRobots[3].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[3];
                            } 
                        }
                        
            case 2:
            
                        robotEncoding[2 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[2]);
                        if(sensedRobots[2].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[2].getType() == UnitType.RAT_KING && sensedRobots[2].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[2].getTeam() == rc.getTeam() && sensedRobots[2].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[2];
                            }else{
                            if(sensedRobots[2].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[2];
                            if(sensedRobots[2].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[2];
                            } 
                        }
                        
            case 1:
            
                        robotEncoding[1 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[1]);
                        if(sensedRobots[1].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[1].getType() == UnitType.RAT_KING && sensedRobots[1].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[1].getTeam() == rc.getTeam() && sensedRobots[1].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[1];
                            }else{
                            if(sensedRobots[1].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[1];
                            if(sensedRobots[1].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[1];
                            } 
                        }
                        
            case 0:
            
                        robotEncoding[0 + lastRobotPassSize] = scoreRobotInfo(sensedRobots[0]);
                        if(sensedRobots[0].getLocation().isAdjacentTo(rc.getLocation()) || (sensedRobots[0].getType() == UnitType.RAT_KING && sensedRobots[0].getLocation().distanceSquaredTo(rc.getLocation()) <= GameConstants.CHEESE_TRANSFER_RADIUS_SQUARED)){
                            if(sensedRobots[0].getTeam() == rc.getTeam() && sensedRobots[0].getType() == UnitType.RAT_KING){
                                ratKings[ratKingsLength++] = sensedRobots[0];
                            }else{
                            if(sensedRobots[0].getTeam() != rc.getTeam()) enemyRobots[enemyRobotsLength++] = sensedRobots[0];
                            if(sensedRobots[0].getType() != UnitType.RAT_KING) allRobots[allRobotsLength++] = sensedRobots[0];
                            } 
                        }
                        
            }
            lastRobotPassSize = sensedRobots.length;
            
        }
static double scoreRobotInfo(RobotInfo robot) {
            
            RobotEncoder.activate(robot.getTeam() ==  rc.getTeam() ? 0d : 1d, (double) robot.getHealth(), (double) (robot.getLocation().x - rc.getLocation().x), (double) (robot.getLocation().y - rc.getLocation().y), (double) robot.getDirection().ordinal(), (double) robot.getType().ordinal(), (double) robot.getRawCheeseAmount(), robot.getCarryingRobot() != null ? 1d: 0d);
            return RobotEncoder.RES276_0;
            
        }
static void turnToNewDirection() throws GameActionException{
            
            TurnEncoder.activate((double)squeak,TurnEncoder.RES274_0,scoreRobotInfo(rc.senseRobot(rc.getID())), MainEncoder.RES342_0,MainEncoder.RES342_1,MainEncoder.RES342_2,MainEncoder.RES342_3,MainEncoder.RES342_4);
            switch((int) Math.floor(TurnEncoder.RES274_0 * 7)){case 0:
            
                        if(rc.canTurn(Direction.CENTER)) rc.turn(Direction.CENTER);
                        break;
                        
            case 1:
            
                        if(rc.canTurn(Direction.NORTH)) rc.turn(Direction.NORTH);
                        break;
                        
            case 2:
            
                        if(rc.canTurn(Direction.NORTHEAST)) rc.turn(Direction.NORTHEAST);
                        break;
                        
            case 3:
            
                        if(rc.canTurn(Direction.EAST)) rc.turn(Direction.EAST);
                        break;
                        
            case 4:
            
                        if(rc.canTurn(Direction.SOUTHEAST)) rc.turn(Direction.SOUTHEAST);
                        break;
                        
            case 5:
            
                        if(rc.canTurn(Direction.SOUTH)) rc.turn(Direction.SOUTH);
                        break;
                        
            case 6:
            
                        if(rc.canTurn(Direction.SOUTHWEST)) rc.turn(Direction.SOUTHWEST);
                        break;
                        
            case 7:
            
                        if(rc.canTurn(Direction.WEST)) rc.turn(Direction.WEST);
                        break;
                        
            }
            
        }
static double encodeSharedArrayRatKing(int index) throws GameActionException{
            int slotIndex = index * 3;
            // If this slot is empty return zero
            if(rc.readSharedArray(slotIndex) == 0) return 0d;
            PositionEncoder.activate((double) (rc.readSharedArray(slotIndex + 1) - rc.getLocation().x), (double) (rc.readSharedArray(slotIndex + 2) - rc.getLocation().y));
            return PositionEncoder.RES226_0;
            
        }
static void chooseAction() throws GameActionException{
            
            RobotInfo robot;
            MapInfo tile;
            //System.out.println(ratKingsLength);
            ActionNetwork.activate(MainEncoder.RES342_0,MainEncoder.RES342_1,MainEncoder.RES342_2,MainEncoder.RES342_3,MainEncoder.RES342_4,ActionNetwork.RES250_0);
            switch((int) Math.floor(ActionNetwork.RES250_0 * 11.0)){
                // Do nothing
                case 0:
                    break;
                // Attack
                case 1:
                    // We don't have any enemies
                    if(enemyRobotsLength == 0) break;
                    robot = chooseBestRobot(enemyRobots,enemyRobotsLength,ActionNetwork.RES250_0);
                    attackRobot(robot);
                    break;
                // Ratnap/Carry
                case 2:
                    // We don't have any ratnap targets
                    if(allRobotsLength == 0) break;
                    robot = chooseBestRobot(allRobots,allRobotsLength,ActionNetwork.RES250_0);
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
                    if(passableLocationsLength == 0) break;
                    tile = chooseBestTile(passableLocations,passableLocationsLength,ActionNetwork.RES250_0);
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
                    if(visibleCheeseLocationsLength == 0) break;
                    tile = chooseBestTile(visibleCheeseLocations,visibleCheeseLocationsLength,ActionNetwork.RES250_0);
                    if(!rc.canPickUpCheese(tile.getMapLocation())) break;
                    rc.pickUpCheese(tile.getMapLocation());
                    break;
                // Transfer cheese
                case 7:
                    if(ratKingsLength == 0) break;
                    robot = chooseBestRobot(ratKings,ratKingsLength,ActionNetwork.RES250_0);
                    // We transfer all of our cheese
                    if(!rc.canTransferCheese(robot.getLocation(), rc.getRawCheese())) break;
                    rc.transferCheese(robot.getLocation(), rc.getRawCheese());
                    break;
                // Pickup dirt
                case 8:
                    if(visibleDirtLocationsLength == 0) break;
                    // Why have I been using template strings lmao
                    tile = chooseBestTile(visibleDirtLocations,visibleDirtLocationsLength,ActionNetwork.RES250_0);
                    if(!rc.canRemoveDirt(tile.getMapLocation())) break;
                    rc.removeDirt(tile.getMapLocation());
                    break;
                // Place dirt
                case 9:
                    if(visiblePassableLocationsLength == 0) break;
                    tile = chooseBestTile(visiblePassableLocations,visiblePassableLocationsLength,ActionNetwork.RES250_0);
                    if(!rc.canPlaceDirt(tile.getMapLocation())) break;
                    rc.placeDirt(tile.getMapLocation());
                    break;
                // Place cat trap
                case 10:
                     if(visiblePassableLocationsLength == 0) break;
                    tile = chooseBestTile(visiblePassableLocations,visiblePassableLocationsLength,ActionNetwork.RES250_0);
                    if(!rc.canPlaceCatTrap(tile.getMapLocation())) break;
                    rc.placeCatTrap(tile.getMapLocation());
                    break;
                // Place a rat trap
                case 11:
                     if(visiblePassableLocationsLength == 0) break;
                    tile = chooseBestTile(visiblePassableLocations,visiblePassableLocationsLength,ActionNetwork.RES250_0);
                    if(!rc.canPlaceRatTrap(tile.getMapLocation())) break;
                    rc.placeRatTrap(tile.getMapLocation());
                    break;
            }
            transfer:{
            // Automatically transfer cheese if we can
            if(ratKingsLength == 0) break transfer;
            robot = chooseBestRobot(ratKings,ratKingsLength,ActionNetwork.RES250_0);
            // We transfer all of our cheese
            if(!rc.canTransferCheese(robot.getLocation(), rc.getRawCheese())) break transfer;
            rc.transferCheese(robot.getLocation(), rc.getRawCheese());
            }
            attack:{
            // We don't have any enemies
            if(enemyRobotsLength == 0) break attack;
            robot = chooseBestRobot(enemyRobots,enemyRobotsLength,ActionNetwork.RES250_0);
            attackRobot(robot);
            }
            
        }
static double tileHeuristic(MapInfo tile,double moveType) {
            
            TileHeuristic.activate(scoreMapInfo(tile), moveType);
            return TileHeuristic.RES232_0;
            
        }
static double robotHeuristic(RobotInfo robot,double moveType) {
            
            RobotHeuristic.activate(scoreRobotInfo(robot), moveType);
            return RobotHeuristic.RES238_0;
            
        }
static RobotInfo chooseBestRobot(RobotInfo[] robots,int length,double moveType) {
            
            RobotInfo bestRobot = null; 
            double bestScore = Double.NEGATIVE_INFINITY;
            double score = 0.0;
            switch(Math.min(8,length) - 1){case 7:
            
                        score = robotHeuristic(robots[7],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[7];
                        }
                        
            case 6:
            
                        score = robotHeuristic(robots[6],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[6];
                        }
                        
            case 5:
            
                        score = robotHeuristic(robots[5],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[5];
                        }
                        
            case 4:
            
                        score = robotHeuristic(robots[4],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[4];
                        }
                        
            case 3:
            
                        score = robotHeuristic(robots[3],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[3];
                        }
                        
            case 2:
            
                        score = robotHeuristic(robots[2],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[2];
                        }
                        
            case 1:
            
                        score = robotHeuristic(robots[1],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[1];
                        }
                        
            case 0:
            
                        score = robotHeuristic(robots[0],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestRobot = robots[0];
                        }
                        
            }
            return bestRobot;
            
        }
static MapInfo chooseBestTile(MapInfo[] tiles,int length,double moveType) {
            
            MapInfo bestTile = null; 
            double bestScore = Double.NEGATIVE_INFINITY;
            double score;
            switch(Math.min(8,length) - 1){case 7:
            
                        score = tileHeuristic(tiles[7],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[7];
                        }
                        
            case 6:
            
                        score = tileHeuristic(tiles[6],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[6];
                        }
                        
            case 5:
            
                        score = tileHeuristic(tiles[5],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[5];
                        }
                        
            case 4:
            
                        score = tileHeuristic(tiles[4],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[4];
                        }
                        
            case 3:
            
                        score = tileHeuristic(tiles[3],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[3];
                        }
                        
            case 2:
            
                        score = tileHeuristic(tiles[2],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[2];
                        }
                        
            case 1:
            
                        score = tileHeuristic(tiles[1],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[1];
                        }
                        
            case 0:
            
                        score = tileHeuristic(tiles[0],moveType);
                        if(Double.isNaN(score)) score = 0.0;
                        if(score > bestScore){
                            bestScore = score;
                            bestTile = tiles[0];
                        }
                        
            }
            return bestTile;
        }
static void chooseMove() throws GameActionException{
            
                MovementNetwork.activate(MainEncoder.RES342_0,MainEncoder.RES342_1,MainEncoder.RES342_2,MainEncoder.RES342_3,MainEncoder.RES342_4,MovementNetwork.RES262_0);
                switch((int) Math.floor(MovementNetwork.RES262_0 * 8.0)){case 0:
            
                            if(!rc.canMove(Direction.CENTER)) break;
                            if(rc.getDirection() == Direction.CENTER) rc.moveForward();
                            else rc.move(Direction.CENTER);
                            break;
                            
            case 1:
            
                            if(!rc.canMove(Direction.NORTH)) break;
                            if(rc.getDirection() == Direction.NORTH) rc.moveForward();
                            else rc.move(Direction.NORTH);
                            break;
                            
            case 2:
            
                            if(!rc.canMove(Direction.NORTHEAST)) break;
                            if(rc.getDirection() == Direction.NORTHEAST) rc.moveForward();
                            else rc.move(Direction.NORTHEAST);
                            break;
                            
            case 3:
            
                            if(!rc.canMove(Direction.EAST)) break;
                            if(rc.getDirection() == Direction.EAST) rc.moveForward();
                            else rc.move(Direction.EAST);
                            break;
                            
            case 4:
            
                            if(!rc.canMove(Direction.SOUTHEAST)) break;
                            if(rc.getDirection() == Direction.SOUTHEAST) rc.moveForward();
                            else rc.move(Direction.SOUTHEAST);
                            break;
                            
            case 5:
            
                            if(!rc.canMove(Direction.SOUTH)) break;
                            if(rc.getDirection() == Direction.SOUTH) rc.moveForward();
                            else rc.move(Direction.SOUTH);
                            break;
                            
            case 6:
            
                            if(!rc.canMove(Direction.SOUTHWEST)) break;
                            if(rc.getDirection() == Direction.SOUTHWEST) rc.moveForward();
                            else rc.move(Direction.SOUTHWEST);
                            break;
                            
            case 7:
            
                            if(!rc.canMove(Direction.WEST)) break;
                            if(rc.getDirection() == Direction.WEST) rc.moveForward();
                            else rc.move(Direction.WEST);
                            break;
                            
            case 8:
            
                            if(!rc.canMove(Direction.NORTHWEST)) break;
                            if(rc.getDirection() == Direction.NORTHWEST) rc.moveForward();
                            else rc.move(Direction.NORTHWEST);
                            break;
                            
            }
                
        }
static void squeakNewInformation() throws GameActionException{
            
                SqueakEncoder.activate(MainEncoder.RES342_0,MainEncoder.RES342_1,MainEncoder.RES342_2,MainEncoder.RES342_3,MainEncoder.RES342_4);
                rc.squeak(Float.floatToIntBits((float) SqueakEncoder.RES268_0));
                
        }
static void reportKingLocation() throws GameActionException{
            
                int roundNum = rc.getRoundNum();
                int curRoundKeepAlive = (roundNum % 1023) + 1;
                int lastRoundKeepAlive = ((roundNum - 1) % 1023) + 1;
                ratKingCount = 0;
                // Clear out our dead kings
                for(int i = 0; i < 5; i++){
                    int index = i * 3;
                    // Read the keep alive
                    int keepAlive = rc.readSharedArray(index);
                    // Check if it is this rounds keep alive or last rounds
                    if(keepAlive == curRoundKeepAlive || keepAlive == lastRoundKeepAlive){
                    // Increment our rat king counter
                    ratKingCount++;
                    continue;
        }
                    // If we don't have an index we assign a new one
                    if(kingIndex == -1){ 
                    // Increment it again because we were skipped in the above increment
                    ratKingCount++;
                    kingIndex = index;
                    }
                    // Overwrite the values regardless because we have infinite bytecode
                    rc.writeSharedArray(index ,0);
                    rc.writeSharedArray(index + 1, 0);
                    rc.writeSharedArray(index + 2, 0);
                }
                // Update our position and keepAlive
                rc.writeSharedArray(kingIndex ,curRoundKeepAlive);
                rc.writeSharedArray(kingIndex + 1, rc.getLocation().x);
                rc.writeSharedArray(kingIndex + 2, rc.getLocation().y);
            
        }
static void executeKingState() throws GameActionException{
            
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
                switch(ratKingState){
                    case BREED:
                        for(Direction dir : direction){
                            if(!rc.canBuildRat(self.add(dir).add(dir))) continue;
                            rc.buildRat(self.add(dir).add(dir));
                        }
                        break;
                    case DO_NOTHING:
                        Direction randomTurn = direction[(int) (randomGenerator() * direction.length)];
                        Direction randomMove = direction[(int) (randomGenerator() * direction.length)];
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
                            bugNav(runAway);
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
                        bugNav(rc.getLocation().directionTo(target));
                        break;
                }
                tiles = rc.senseNearbyMapInfos();
                for(MapInfo tile : tiles){
                    if(ratKingState != ratKingStates.BREED && rc.canPickUpCheese(tile.getMapLocation())){
                        rc.pickUpCheese(tile.getMapLocation());
                    }else if(rc.canRemoveDirt(tile.getMapLocation())){
                        rc.removeDirt(tile.getMapLocation());
                    }
                }
            
        }
static void chooseKingState() throws GameActionException{
            
            // We calculate our cheese rate to determine if we are able to breed or not
            if(turnCount % 4 == 0){
                double cheeseRate = (rc.getAllCheese() - lastCheeseValue) / 4;
                // Formula is as follows rc.getAllCheese() - current cost of a rat + cheese rate if this is over our number of kings * 2 * 1000 so there base rate + a margin of 1000
                if(rc.getAllCheese() - rc.getCurrentRatCost() + cheeseRate >= ratKingCount * 750 * 2){
                    ratKingState = ratKingStates.BREED;
                } else ratKingState = ratKingStates.DO_NOTHING;
                // We reset the counter
                lastCheeseValue = rc.getAllCheese();
            }
            if(rc.senseNearbyRobots(-1, rc.getTeam().opponent()).length > 0 || rc.senseNearbyRobots(-1, Team.NEUTRAL).length > 0) ratKingState = ratKingStates.RUN;
            else if(ratKingState == ratKingStates.RUN) ratKingState = ratKingStates.DO_NOTHING;
            if(ratKingState == ratKingStates.DO_NOTHING){
                MapInfo[] mapInfos = rc.senseNearbyMapInfos();
                boolean foundCheeseMine = false;
                for(MapInfo tile : mapInfos){
                    if(tile.hasCheeseMine() && tile.getMapLocation().distanceSquaredTo(rc.getLocation()) <= 6){
                        foundCheeseMine = true;
                        break;
                    }
                }
                if(!foundCheeseMine){
                    ratKingState = ratKingStates.EXPLORE;
                }else ratKingState = ratKingStates.DO_NOTHING;
            }
            
        }
static double randomGenerator() {
            
            switch(randomGeneratorStep){case 0:
            
                        randomGeneratorStep++;
                        return 0.4401418915949762;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.19938103156164289;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.4919486327562481;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.7448488736990839;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.7944149309769273;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.7780728961806744;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.6762220829259604;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.033660616958513856;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.16413359553553164;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.32985563739202917;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.7138166057411581;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.7817162820138037;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.3777793124318123;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.05245937057770789;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.9995349156670272;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.17724831402301788;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.2687882559839636;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.10490694106556475;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.46761247608810663;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.35433150292374194;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.44306715321727097;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.3643988836556673;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.4853834481909871;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.4805613241624087;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.3004931176546961;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.7485628025606275;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.772919142851606;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.7205208614468575;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.6168610190507025;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.018938087625429034;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.6661239312961698;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.3306331620551646;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.9122877595946193;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.41566956508904696;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.40259843063540757;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.450727588031441;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.6927138871978968;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.8170265252701938;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.5126643797848374;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.7125219402369112;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.621564521221444;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.4860771263483912;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.5939738468732685;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.4830671732779592;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.39789158245548606;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.4288863225374371;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.22481791558675468;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.9457282163202763;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.5420744481962174;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.42270550853572786;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.3676218504551798;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.8900406677275896;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.4645049390383065;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.7784541158471256;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.8953882437199354;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.6822720631025732;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.812181621324271;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.11964315269142389;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.5145541031379253;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.6358201664406806;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.9021964366547763;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.31860943394713104;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.05437548388727009;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.7400794674176723;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.7465634609106928;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.27375576621852815;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.6512077078223228;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.0916218152269721;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.46919894427992404;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.4487112045753747;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.7541645581368357;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.09215704491361976;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.3867283253930509;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.2238463198300451;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.5683461239095777;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.4080095973331481;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.36393422191031277;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.5240213077049702;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.6260611570905894;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.36195074464194477;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.5234299327712506;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.21984887402504683;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.6950477927457541;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.2431387237738818;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.9734845538623631;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.7797507094219327;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.8068829968106002;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.9555020714178681;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.9352964258287102;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.1857114399317652;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.291951383696869;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.7966371621005237;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.25899298349395394;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.34088303754106164;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.2828764207661152;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.8928295334335417;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.2093289082404226;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.8238582527264953;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.36482985015027225;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.5877983954269439;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.45669994270429015;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.9054055456072092;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.4200378062669188;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.3925885665230453;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.9739369503222406;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.9952466015238315;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.8135088223498315;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.5735021426808089;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.8374558668583632;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.24325667950324714;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.9417046497110277;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.5522526681888849;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.10892038536258042;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.09765791264362633;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.14306636527180672;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.4459004697855562;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.1554428453091532;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.7203802936710417;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.9866588448639959;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.23586914385668933;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.4818814122118056;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.2004585894756019;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.7461266214959323;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.051687236642464995;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.16145402169786394;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.33053549053147435;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.11397060961462557;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.6692573090549558;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.7573363417759538;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.15541375614702702;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.18325991951860487;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.8857420708518475;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.07557319989427924;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.7329988784622401;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.848001058679074;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.13012405228801072;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.08320281631313264;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.10827085562050343;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.7957740111742169;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.7869352765846997;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.45935024647042155;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.33799019479192793;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.9410749890375882;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.04348204517737031;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.7805936802178621;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.716250559547916;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.7643663643393666;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.08145969570614398;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.9856466038618237;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.5987320421263576;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.1800197793636471;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.5518767444882542;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.9010576994623989;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.5981196025386453;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.3141273681540042;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.021394795272499323;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.8254204341210425;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.9052496803924441;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.09385664947330952;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.9205405609682202;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.9106865467038006;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.925468735396862;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.23817265592515469;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.26431101420894265;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.2590356038417667;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.2520272594410926;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.9618005454540253;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.22809607372619212;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.6416433171834797;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.18691268633119762;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.3917564896401018;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.8963075261563063;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.5700927393045276;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.5335909202694893;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.6688922522589564;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.7429125974886119;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.20019866502843797;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.7878446422982961;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.6180251075420529;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.6828232929110527;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.41658932995051146;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.22574986540712416;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.6993689062073827;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.9630428031086922;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.4074259262997657;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.8885571851860732;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.15915671619586647;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.09466122044250369;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.012861973140388727;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.6303377400618047;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.7470619368832558;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.9039198469836265;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.8028636819217354;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.5094724544323981;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.348515143385157;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.5494571288581938;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.9775166902691126;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.07871861639432609;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.3651527774054557;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.7749688259791583;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.5378014270681888;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.6348787089809775;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.353234022622928;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.1606643763370812;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.7550479029305279;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.5682854750193655;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.8291049795225263;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.9661572854965925;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.25681145349517465;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.3538575479760766;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.10585802420973778;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.4280194886960089;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.2510518515482545;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.3089442562777549;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.4413441480137408;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.9327479640487581;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.3222266989760101;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.2782140157651156;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.48324279789812863;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.6094171938020736;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.5120984015520662;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.11525321053341031;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.4438707244116813;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.7852720923256129;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.10636797151528299;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.9924646401777864;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.598690761718899;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.6531916793901473;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.07294487277977169;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.29048265516757965;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.12991140875965357;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.45237548276782036;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.4737649066373706;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.6880159927532077;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.30921184131875634;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.6775809263344854;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.23475886625237763;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.16676848335191607;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.13069579331204295;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.7525847773067653;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.21868765749968588;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.263073128182441;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.18968263268470764;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.49080200120806694;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.737833802588284;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.9226629766635597;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.9363124442752451;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.8508735070936382;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.4376437859609723;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.27372474945150316;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.10532096936367452;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.9165094650816172;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.9482857096008956;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.6289965508040041;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.8205405054613948;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.8261865451931953;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.2875062122475356;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.22490159748122096;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.18147826031781733;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.2802365275565535;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.8381432411260903;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.5122614032588899;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.7322725001722574;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.7819164819084108;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.10980459186248481;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.7327711875550449;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.39262909605167806;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.10280670924112201;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.04516700468957424;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.32283433456905186;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.4632308299187571;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.8150217907968909;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.34124485752545297;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.014890065183863044;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.8871481772512197;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.3387571587227285;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.24345776555128396;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.31449991068802774;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.2897262400947511;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.9230118736159056;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.4860935709439218;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.09803325170651078;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.7078977429773659;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.302608324913308;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.046614471124485135;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.08645223779603839;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.2988499663770199;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.3483682139776647;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.5723172300495207;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.2008081446401775;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.009683234384283423;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.17798335757106543;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.26732084853574634;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.797929072752595;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.6266239786054939;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.6915487821679562;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.2879546119365841;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.44761615665629506;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.40071338322013617;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.1810730560682714;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.33442472759634256;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.04356414941139519;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.8359590650070459;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.7215195940807462;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.3320250778924674;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.3207591404207051;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.48552748328074813;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.055792600847780704;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.15297413524240255;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.5964008623268455;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.4441968782339245;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.5814461684785783;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.6497060256078839;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.4442075416445732;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.3402388885151595;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.17490915418602526;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.6422755813691765;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.24185108626261353;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.48269870039075613;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.3406225680373609;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.6128966875839978;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.22736680461093783;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.8802788690663874;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.3189650184940547;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.9702421161346138;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.8452858428936452;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.9686198683921248;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.5597597658634186;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.20921209850348532;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.9444780084304512;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.7174071853514761;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.8406305080279708;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.5529547994956374;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.2810093790758401;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.8043816541321576;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.6732641640119255;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.7402568499092013;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.5750195898581296;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.9366888359654695;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.24885215959511697;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.8861979567445815;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.8411539949011058;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.6785995129030198;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.5039642991032451;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.8793858040589839;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.4723982848227024;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.34277480910532176;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.1200576820410788;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.2512676054611802;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.16807771427556872;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.9989217559341341;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.023202704032883048;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.6085883271880448;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.9401314160786569;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.6791617567650974;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.5649695249740034;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.4502553506754339;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.18423898913897574;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.8748416679445654;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.7329278180841357;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.4734188485890627;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.2907981094904244;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.5556491909082979;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.4485001179855317;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.22801324329338968;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.15499769942834973;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.9596538797486573;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.7686869271565229;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.31752724782563746;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.6433400430250913;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.4044640422798693;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.5557255044113845;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.9583209943957627;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.5055031322408468;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.7819761163555086;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.8046026448719203;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.8853448142763227;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.5087639272678643;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.8117743972688913;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.4143952571321279;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.8200168428011239;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.12934237625449896;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.5502004020381719;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.4085698709823191;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.5710224786307663;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.878340913914144;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.42983504524454474;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.7261525304056704;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.9782695518806577;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.8858220279216766;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.12133862380869687;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.7407676579896361;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.883572970284149;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.14706270210444927;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.9242199908476323;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.303239255445078;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.24719307571649551;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.4190649662632495;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.6938084459397942;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.28209751658141613;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.08157451078295708;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.03549891081638634;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.987702933140099;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.7951491493731737;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.7242152467370033;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.4884595002513379;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.8319644944276661;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.8995815005619079;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.9203991768881679;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.9392686628270894;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.6826527733355761;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.7420216116588563;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.773147642146796;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.19333013868890703;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.37024080217815936;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.9251836957409978;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.7892953713890165;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.9899171849247068;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.6205234751105309;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.7259805838111788;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.7998264576308429;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.2811185969039798;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.2819920261390507;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.7645080795045942;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.41243314277380705;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.5014931317418814;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.6854511043056846;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.06711147492751479;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.018452209187671542;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.8389187073335052;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.9232407971285284;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.4466658958699554;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.7193753821775317;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.34413736080750823;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.4527951464988291;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.11892152321524918;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.10603198921307921;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.21433453541249037;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.013579120626673102;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.19353682384826243;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.31671811267733574;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.722851320868358;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.6943673831410706;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.34687985153868794;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.3464759800117463;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.5215743908192962;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.12486447696574032;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.18904353957623243;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.8815789199434221;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.4138968416955322;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.8417823915369809;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.15627469774335623;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.022587664192542434;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.8558808704838157;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.1323070067446679;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.9554467846173793;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.5259670645464212;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.7728157136589289;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.7521826126612723;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.6755208987742662;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.5688074508216232;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.2698669817764312;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.9874234872404486;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.4933976400643587;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.5969240230042487;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.9002454606816173;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.08233988238498569;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.3313571803737432;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.06719292304478586;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.38927834248170257;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.07655467512086034;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.3811405368614942;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.6093398805242032;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.4614873551763594;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.9784114228095859;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.8083737196866423;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.8703726064413786;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.44860357185825706;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.45747538306750357;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.18578708497807384;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.6165169144514948;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.9097301471047103;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.3309117844328284;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.6388532926794142;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.08475817390717566;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.21003949991427362;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.053708569845184684;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.2374920565634966;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.45559447165578604;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.9201838127337396;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.5160166430287063;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.8518718886189163;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.33477265387773514;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.34227067045867443;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.8603207373525947;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.9855838951189071;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.3612958206795156;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.7351368244271725;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.8684873208403587;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.6788713706191629;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.8333830523770303;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.36313839349895716;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.3735265755094588;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.442350558238104;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.3258827435784042;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.7299150887411088;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.5765716948080808;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.7730077635496855;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.4310799634549767;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.7271490711718798;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.1784137454815209;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.947818067856133;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.6540844314731658;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.7383532524108887;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.1641132398508489;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.8856266858056188;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.700138927437365;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.16922667459584773;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.03531586262397468;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.8252262158785015;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.7624428975395858;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.8393722823821008;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.7712416567374021;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.39992083166725934;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.26897407905198634;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.7301137023605406;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.5801066735293716;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.29530242714099586;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.25375327840447426;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.6338106540497392;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.05041609168983996;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.013155506458133459;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.22117052786052227;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.24902276578359306;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.6223454808350652;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.2827512859366834;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.015066260239109397;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.11991634895093739;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.5224092507269233;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.33809646987356246;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.21071312902495265;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.14109982713125646;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.2905471953563392;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.5183534768875688;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.06926927692256868;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.23414037050679326;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.032423381227999926;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.6518744309432805;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.4000233958940953;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.7791088412050158;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.22373531945049763;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.4153568805195391;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.2049710014835;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.6254499510396272;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.36161937238648534;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.5348418045323342;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.8041557059623301;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.43739370605908334;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.3679798450320959;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.30016653472557664;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.5377175484318286;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.5991688957437873;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.031937877647578716;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.4738264395855367;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.45498792082071304;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.3504930133931339;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.4278048570267856;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.5351568094920367;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.18651488283649087;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.4046092147473246;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.5086800926364958;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.6015055598691106;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.8392788495402783;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.7757072031963617;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.21185747464187443;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.3818105000536889;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.7939144433476031;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.9155158181674778;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.13096099440008402;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.25404667132534087;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.8822437231428921;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.42052250052802265;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.8065662721637636;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.6908062375150621;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.8190683629363775;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.9751966099720448;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.4574856096878648;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.15697884536348283;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.5088872227352113;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.8582966660615057;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.3176941042765975;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.8019052897579968;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.3751574249472469;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.6220548779238015;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.3473888048902154;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.5625764089636505;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.20321800978854299;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.3080403436906636;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.6929703797213733;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.29656906123273075;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.9747991797048599;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.10785221611149609;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.9044709717854857;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.43258861149661243;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.6550067083444446;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.3513195568230003;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.9789910637773573;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.9762578185182065;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.7750838445499539;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.1575777605175972;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.47670780192129314;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.23686903342604637;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.8497458691708744;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.4467137111350894;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.763088146224618;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.8672644686885178;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.2658884101547301;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.16553919343277812;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.7585497593972832;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.414257082156837;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.7638377207331359;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.6970327238086611;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.8452610871754587;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.5403628826607019;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.10274949949234724;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.7273906394839287;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.22141652484424412;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.22259779553860426;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.9153635411057621;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.18619718798436224;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.547993786400184;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.5242134747095406;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.08182304282672703;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.04321270645596087;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.6365800136700273;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.7711600121110678;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.22711816802620888;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.5054502228740603;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.27452698396518826;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.7302738539874554;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.3305646360386163;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.7919461377896369;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.6410002992488444;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.9071181332692504;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.9323754257056862;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.8349916252773255;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.9885191640350968;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.18658696138300002;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.6954909535124898;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.7559449044056237;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.6445054346695542;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.55727320141159;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.7828490294050425;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.8033227080013603;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.09771801554597914;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.6663080069702119;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.9682773402892053;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.4289509025402367;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.5601129499264061;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.8110505624208599;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.9937959511298686;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.6436422995757312;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.1962083773687482;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.5983631305862218;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.12113381386734545;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.7214715029112995;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.40916368551552296;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.38278663251549006;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.373888710513711;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.5499318733345717;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.7793061228003353;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.04947982984595001;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.4161626580171287;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.8031233835499734;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.5252772243693471;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.16015273961238563;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.9618845107033849;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.965964223491028;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.2069077433552593;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.6049124340061098;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.601845262805;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.5148344722110778;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.5569587044883519;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.26237867842428386;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.4360597846098244;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.3669062021654099;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.22951480140909553;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.3340556549374014;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.8165104037616402;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.1343844961374998;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.5737012873869389;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.676398023031652;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.21450267941690981;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.14156872243620455;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.846600886201486;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.6190123250707984;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.7620009339880198;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.5441444248426706;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.4954870310612023;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.1047179854940623;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.8813510455656797;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.9574780587572604;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.6057830152567476;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.6404209069442004;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.7145974719896913;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.4744774375576526;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.5696020808536559;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.7771847911644727;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.6277911011129618;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.5932280595880002;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.7819520328193903;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.197741357376799;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.4215441383421421;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.18140138615854084;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.7004506066441536;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.34350094269029796;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.45636145072057843;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.17268555774353445;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.4981879114639014;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.513922571670264;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.0976538141258061;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.6020921489689499;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.5446849551517516;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.5793662613723427;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.41166565706953406;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.21724159503355622;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.02643720293417573;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.4866181695833802;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.12729595182463527;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.634996481705457;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.24810386006720364;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.6522493620868772;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.4946198626421392;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.09104498475790024;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.22252142941579223;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.5129597869236022;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.3716067753266543;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.23950352310203016;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.41979608102701604;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.6211948501877487;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.5731225658673793;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.8149204987566918;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.7649549352936447;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.5441616042517126;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.5959623721428216;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.5968155688606203;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.4861981994472444;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.038240954047068954;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.46005055611021817;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.06721473019570112;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.13273887033574283;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.8960665136110038;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.4471529775764793;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.9029331300407648;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.8452155920676887;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.24785503512248397;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.7562049988191575;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.9896663494873792;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.5208194041624665;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.7391009118873626;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.061034115264192224;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.480335567612201;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.09727564128115773;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.6812295350246131;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.9440421783365309;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.6506320412736386;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.03428850136697292;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.27865442214533687;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.951100391568616;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.5096601580735296;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.9948274337220937;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.16856171749532223;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.7402535048313439;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.0535009209997952;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.15539486706256866;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.19496639142744243;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.5220014969818294;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.902870972873643;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.3830850354861468;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.43041930231265724;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.3603818933479488;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.08450513239949942;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.12949274526908994;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.981038260506466;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.43692609295248985;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.07132097822614014;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.7958083173725754;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.20619715307839215;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.7647245046682656;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.5663659041747451;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.7732460335828364;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.36285116407088935;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.09603004320524633;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.32048673718236387;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.9782471396028996;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.6664045185316354;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.2867730208672583;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.0293265285436064;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.5560782211832702;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.7666653650812805;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.08025094936601818;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.676401233766228;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.4570453257765621;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.9447597682010382;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.3439526760485023;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.7755193058401346;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.9030350942630321;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.3487093986477703;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.9718636437319219;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.3986833980306983;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.5115715784486383;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.9579119794070721;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.3595395169686526;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.45358019857667387;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.758874115999788;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.29244794650003314;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.32458202447742224;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.18917720229364932;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.8410715863574296;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.6464443509466946;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.4760131554212421;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.42120216879993677;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.9043847443535924;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.07018972910009325;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.966723281191662;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.37111006397753954;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.8114030989818275;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.37771047465503216;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.38104751217179;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.8984016005415469;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.45857520028948784;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.9161520393099636;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.9945585536770523;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.6015981317032129;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.10636454541236162;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.7852893196977675;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.7805790586862713;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.5033083043526858;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.6204879230353981;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.9222442018799484;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.5531615316867828;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.06775496387854218;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.09232246549800038;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.07936096983030438;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.5906454571522772;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.5052484828047454;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.5148733446840197;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.25491227046586573;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.436786554986611;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.2560506125446409;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.7501655074302107;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.7369163644034415;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.23338203760795295;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.2072253313381225;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.07542017521336675;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.2748279271181673;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.9856452986132354;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.469753471435979;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.31003228412009776;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.11674072127789259;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.8697559752035886;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.8029539103154093;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.3667204100638628;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.3216780663933605;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.965685247676447;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.8120359000749886;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.488835830707103;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.16226580715738237;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.6114628345239908;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.8597348218318075;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.6923568425700068;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.10472659044899046;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.09043833706527948;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.5541506293229759;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.6970615454483777;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.00641756784170866;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.9745913706719875;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.8806644366122782;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.5192597853019834;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.7347250930033624;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.9738630610518157;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.3245799185242504;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.7597051819320768;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.4842282813042402;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.3033514416310936;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.3142873225733638;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.326081199105829;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.8463532680179924;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.49737472436390817;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.04240124439820647;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.9617872876115143;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.7475803708657622;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.21466565993614495;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.21037257881835103;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.5821441856678575;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.13758529932238162;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.7073970853816718;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.367551876232028;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.6927445202600211;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.11541283316910267;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.35834771301597357;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.5800413407851011;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.567421569256112;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.7214744281955063;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.0645378646440804;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.29668167931959033;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.7880359985865653;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.06911780289374292;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.6778027378022671;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.41806911234743893;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.29818421811796725;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.5867369379848242;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.4767910554073751;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.30597237264737487;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.49816656042821705;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.4666366430465132;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.1965895863249898;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.9924980725627393;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.08156044757924974;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.3415515294764191;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.7247840703930706;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.6855151790659875;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.527971688657999;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.16193819604814053;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.0744364489801228;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.328392576193437;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.18280761782079935;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.33214700617827475;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.6505714950617403;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.5349291383754462;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.7040969538502395;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.8571427527349442;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.6627818166743964;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.6662445634137839;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.46575842308811843;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.8356489895377308;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.6591776330024004;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.7277540457434952;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.7066793770063668;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.9152147588320076;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.23701187036931515;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.7807926014065742;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.126120992237702;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.2423420730046928;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.27155499532818794;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.7152661068830639;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.4864189906511456;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.21938170748762786;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.31019788957200944;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.4620527280494571;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.5701121964957565;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.7900461221579462;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.34985827072523534;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.657197596738115;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.6572160832583904;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.34925595321692526;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.42216152721084654;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.8972527936566621;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.15006874618120492;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.23404117953032255;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.47566409525461495;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.7736758899409324;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.4366764628794044;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.4762504119426012;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.6257950032595545;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.4891333864070475;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.9474632586352527;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.17699666204862297;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.9517389093525708;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.7069664127193391;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.054074743995442986;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.8454193961806595;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.18980912677943707;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.45975476410239935;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.24901069467887282;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.7107897198293358;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.44382147234864533;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.6839406385552138;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.4436013849917799;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.513104080921039;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.9619580020662397;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.6411783653311431;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.27324537141248584;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.5876193181611598;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.670973286498338;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.9082493963651359;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.9116593424696475;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.3229283792898059;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.6354052792303264;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.43102686130441725;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.25681755575351417;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.9224536498077214;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.08216187846846879;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.883210496045649;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.43225566926412284;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.19291126122698188;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.3570285704918206;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.8300691908225417;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.007014453876763582;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.3502904355991632;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.7922017711680382;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.18022743938490748;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.5726222502999008;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.6600365119520575;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.8202858208678663;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.7512914745602757;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.6075369024183601;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.3549572250340134;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.9712211075238883;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.8915087699424475;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.2306221560575068;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.08792827581055462;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.2576147369109094;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.6770158535800874;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.6744014236610383;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.5674178530462086;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.3263501008041203;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.997958779335022;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.4902359126135707;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.8421198460273445;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.836689249612391;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.48775024828501046;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.28343166620470583;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.14333213306963444;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.9588991170749068;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.8372463160194457;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.713685963768512;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.7670050023589283;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.8676492311060429;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.8645862380508333;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.03396309842355549;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.501248373882845;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.9354910554829985;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.4940990118775517;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.1782073280774057;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.22354694129899144;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.08768344530835748;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.22916315752081573;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.5807173303328454;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.46336854295805097;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.9473746211733669;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.05509457737207413;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.5968313917983323;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.3767107198946178;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.2451322330161929;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.889067797223106;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.2543156717438251;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.20298330206423998;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.24094514572061598;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.3372308809775859;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.9174464999232441;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.09230752335861325;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.9668951702769846;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.3466363684274256;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.11090515507385135;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.46561813773587346;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.14732946478761733;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.29255321668460965;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.036837991094216704;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.22584886709228158;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.11121431225910783;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.4982915883883834;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.9282429257873446;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.9446566894184798;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.44006114453077316;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.7089668335393071;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.07046030997298658;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.20613624760881066;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.12625591666437685;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.956710894824937;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.653783158864826;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.27292555617168546;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.9925648111384362;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.5969901729840785;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.3516690644901246;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.7786235956009477;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.8070152641739696;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.3762047258205712;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.3902552197687328;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.8868378777988255;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.8518483436200768;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.12144004460424185;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.6253940949682146;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.8721618754789233;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.533215417759493;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.3880031912121922;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.8532443502917886;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.6996736200526357;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.8848024180624634;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.49145503109321;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.43375749909318984;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.7869174007792026;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.6632149321958423;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.45214678766205907;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.030042065307497978;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.41643944871611893;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.9551668148487806;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.6817673621699214;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.740752574056387;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.2907337301876396;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.1964107183739543;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.1458671276923269;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.6661923734936863;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.10372291062958539;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.784011953510344;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.2904058264102787;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.2081944844685495;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.7835080018267035;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.17794853751547635;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.2520640844013542;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.28158023906871676;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.45971352769993246;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.1745964966248721;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.9573144291061908;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.052330778911709785;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.5049590233247727;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.5986185122746974;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.14437772706151009;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.8785925328265876;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.3069417017977685;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.8964680233038962;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.16169722331687808;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.041864513186737895;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.5450404693838209;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.8276228618342429;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.3402542909607291;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.01385001977905631;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.5970937339589;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.3458015532232821;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.733204783173278;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.9340763178188354;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.896110279718414;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.24473140388727188;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.5418658803682774;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.7602600995451212;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.19113943935371935;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.1674928655847907;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.0008754928130656481;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.013113091932609677;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.933582165511325;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.16981940413825214;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.5279198810458183;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.9605497897136956;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.7093616828788072;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.9668580740690231;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.008631890174001455;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.34333919594064355;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.06878096214495599;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.30103676952421665;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.3223300646059215;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.059964691987261176;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.5171417153906077;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.9554312904365361;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.5668317805975676;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.551235627848655;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.7610910409130156;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.06857943860813975;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.8906765503343195;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.8931613231543452;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.39691859018057585;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.8564081094227731;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.7192532292101532;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.9184888184536248;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.3045371191110462;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.6211112753953785;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.5582057167775929;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.909822512883693;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.26226271130144596;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.5011138704139739;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.6455157401505858;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.16090294369496405;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.6628141428809613;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.48947669565677643;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.8689312697388232;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.6992051163688302;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.40403434727340937;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.08878135704435408;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.5987175826448947;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.7386590046808124;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.335377543233335;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.48331015883013606;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.8908595936372876;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.9076584975700825;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.5954546688590199;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.08146119909361005;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.3168482566252351;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.41844577621668577;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.6085736569948494;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.3591908570379019;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.8738176503684372;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.1958908278029412;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.8518408802337945;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.46736860927194357;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.030954470159485936;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.6174347756896168;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.12307013827376068;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.920062807854265;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.8778598881326616;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.061838877154514194;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.05919631221331656;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.8216083692386746;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.2251047578174621;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.4174616520758718;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.7218417776748538;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.316784719703719;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.8657199083827436;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.0755384205840528;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.20784301008097827;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.1959384921938181;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.7417082735337317;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.3970815986394882;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.8770638164132833;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.037448996445164084;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.5315650354605168;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.15266519784927368;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.002772678155452013;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.5699261077679694;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.009382943622767925;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.8233987621497363;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.0941111147403717;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.05069866543635726;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.9300171295180917;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.9593549687415361;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.4762040285859257;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.48381227045319974;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.7690666769631207;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.5149507729802281;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.11614438565447927;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.3952022565063089;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.8327575027942657;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.9303896545898169;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.5742145143449306;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.7182422720361501;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.585537716280669;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.03951953025534749;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.961823642719537;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.38841384020633996;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.6336210970766842;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.8082994434516877;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.5027966608759016;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.8166571559850127;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.34178759530186653;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.8771842676214874;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.5552068660035729;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.8484059143811464;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.6609233086928725;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.9422865649685264;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.31641231197863817;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.5378752134274691;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.6351913081016392;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.1378075152169913;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.16375624644570053;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.046996370889246464;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.8238511693198234;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.06138503737747669;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.5726709994487464;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.3335467579308897;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.4560775151476264;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.19116060924716294;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.5335499623324722;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.20113959698937833;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.042112259194254875;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.7010534082073718;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.028558143181726336;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.8331526452675462;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.9242493901401758;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.702556318603456;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.7784675871953368;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.31111494032666087;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.42611590679734945;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.5503262947313488;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.10418458073399961;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.62529346649535;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.04615086200647056;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.3448638515546918;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.12001190520823002;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.12237587315030396;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.6562001581769437;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.3678456852212548;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.2788618430495262;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.4804740762338042;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.6949615546036512;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.9596463015768677;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.07058342965319753;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.6399082695133984;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.09533803281374276;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.08029078645631671;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.2658184606116265;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.8162526893429458;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.5379914983641356;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.18659545434638858;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.4520165752619505;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.8517748774029315;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.5850617727264762;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.9287156502250582;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.5876563065685332;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.4055090465117246;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.3075605675112456;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.9682864900678396;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.908568796236068;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.60930728726089;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.762991652591154;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.7682329539675266;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.3276917973998934;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.4572005523368716;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.1847076010890305;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.8465337380766869;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.26040890580043197;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.6895881528034806;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.5084651608485729;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.23824988584965467;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.9357248593587428;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.228474797680974;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.7498871816787869;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.1007742693182081;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.3845319412648678;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.5728986470494419;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.42005321686156094;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.32460023928433657;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.9452073352877051;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.7202089321799576;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.6063795308582485;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.23217303049750626;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.19375133817084134;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.8117831617128104;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.054423474008217454;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.24562663561664522;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.1852150009945035;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.3685687908437103;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.9625774037558585;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.17186457477509975;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.31618328928016126;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.8510529797058553;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.22747631231322885;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.43123351060785353;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.8537540091201663;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.11925664497539401;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.3740412015467882;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.8821920147165656;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.7053528188262135;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.10842111427336931;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.2422520045656711;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.11695636692456901;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.5736308391205966;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.362659779144451;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.11575488187372684;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.2604005422908813;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.8666492127813399;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.26758134248666465;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.5707522796001285;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.740987028926611;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.2576079713180661;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.3860536660067737;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.7252138915937394;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.5334367384202778;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.07676006038673222;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.8424833635799587;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.2572875446639955;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.5965191712602973;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.8561137993820012;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.8711439839098603;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.4253060296177864;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.7358415767084807;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.7081462342757732;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.32609144039452076;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.9096545139327645;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.7020536337513477;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.37821745639666915;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.4259182878304273;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.051565396366640925;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.16519324481487274;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.4801947860978544;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.31078807124868035;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.7449984780978411;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.7952492567710578;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.007874965434893966;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.20651714713312685;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.7617272024508566;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.7323766720946878;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.21398270898498595;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.9046275129076093;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.6489200284704566;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.30140729364939034;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.7367577007971704;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.11646189377643168;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.09237064863555133;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.4330253202933818;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.05567071563564241;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.5728129614144564;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.6371202087029815;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.33429491543211043;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.11536584375426173;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.35095661878585815;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.17716346494853497;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.6391016587149352;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.17167589138261974;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.08141301479190588;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.13262848439626396;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.27764951274730265;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.2123123595956713;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.9884301843121648;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.3971514559816569;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.04310045926831663;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.49452497623860836;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.3361787060275674;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.7775963400490582;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.9044111329130828;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.09678364521823823;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.692135252058506;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.8239957590121776;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.42566012986935675;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.7238146532326937;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.0884563981089741;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.9685438477899879;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.8476973527576774;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.6429323686752468;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.8100707365665585;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.18151117349043489;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.4067539132665843;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.24811443872749805;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.26335817808285356;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.21205906104296446;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.02933010132983327;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.7633880770299584;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.931173519929871;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.5301734919194132;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.8753590108826756;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.6540645342320204;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.294089236529544;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.1585799993481487;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.45304387947544456;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.5740450606681406;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.34760046447627246;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.42870487575419247;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.8015867155045271;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.8189611714333296;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.35255314805544913;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.5049510612152517;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.4780578399077058;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.12058070069178939;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.7208665981888771;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.08644646313041449;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.8454098347574472;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.953047402901575;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.9280273679178208;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.12049012118950486;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.4260386696550995;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.6056642739567906;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.23187751485966146;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.38530569477006793;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.4608733847271651;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.6704694349318743;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.9717456283979118;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.9597456145565957;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.3365048277191818;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.15956034418195486;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.025337977800518274;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.4142912414390594;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.8413292919285595;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.9575487894471735;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.0012515776325017214;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.9762968078721315;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.1947613034863025;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.27535962616093457;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.6261245652567595;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.9158326417673379;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.13050765777006745;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.43852694472298026;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.9197777388617396;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.5943617059383541;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.11715548275969923;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.9601934305392206;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.38752249046228826;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.43992644851095974;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.6310052205808461;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.6132782080676407;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.44437790126539767;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.8590895268134773;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.08235540753230453;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.14045955380424857;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.07744201854802668;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.9256236848887056;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.00659763696603477;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.4462065966799855;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.3729651535395533;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.48890244448557496;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.6569858572911471;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.27437586546875536;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.8368491146247834;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.5024294184986502;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.9447413410525769;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.8682313032913953;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.07043273677118123;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.7364743191283196;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.3416502622421831;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.004537076689302921;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.870220763143152;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.6191628046799451;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.42106129601597786;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.9464332622010261;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.6227614015806466;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.6430479933042079;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.2650376430246979;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.07395836198702455;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.2833780294749886;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.8675485502462834;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.623526923591271;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.8291684614960104;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.09452899289317429;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.7644654563628137;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.583561145234853;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.40616041887551546;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.8093643800821155;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.309912625933066;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.2847440466284752;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.4762680607382208;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.9505097877699882;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.09417056990787387;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.7225358432624489;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.9374032297637314;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.50896893045865;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.8330810144543648;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.24774118047207594;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.658500132150948;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.9328199937008321;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.47814927506260574;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.3192129253875464;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.19668646529316902;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.7690862210001796;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.315249593462795;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.6337290378287435;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.1351238964125514;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.002431283937767148;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.5289893292356282;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.5789012415334582;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.0005269583780318499;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.8659008911345154;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.20124624529853463;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.36145492526702583;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.05059937620535493;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.2701506938319653;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.0349151159171015;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.5659079835750163;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.9397802208550274;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.4233198408037424;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.5600979784503579;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.24555224017240107;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.10037086252123117;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.742770881857723;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.4781362763606012;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.6882004523649812;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.381602774374187;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.9788175253197551;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.9108398100361228;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.5834380462765694;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.35435974993743;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.586747775087133;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.8941135141067207;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.5355736070778221;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.7922786057461053;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.3544919043779373;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.43566509429365396;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.5875728249084204;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.9169616072904319;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.7721866506617516;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.6482690034899861;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.2620803667232394;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.06363485241308808;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.7452683832962066;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.3587081653531641;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.7172959765885025;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.9866401604376733;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.8218636852689087;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.6972800395451486;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.28412658465094864;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.044001609086990356;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.2708377856761217;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.8036025643814355;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.9815679057501256;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.241074631921947;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.3993551710154861;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.8256664825603366;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.8365951559972018;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.05953477439470589;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.16213119286112487;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.9108184427022934;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.3419941170141101;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.8709670254029334;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.7233767814468592;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.870269168401137;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.5260583481285721;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.9138867845758796;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.9274998239707202;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.48634189553558826;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.04809933598153293;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.7726187049411237;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.501711479621008;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.8593720879871398;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.8668967024423182;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.28335689450614154;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.9073886803817004;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.6394770001061261;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.8909266695845872;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.15578945144079626;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.3893235302530229;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.5059230071492493;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.4435709067620337;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.7067569401115179;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.17760445387102664;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.02389284363016486;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.45083569665439427;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.2780709087383002;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.14197217393666506;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.6054889955557883;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.5370703069493175;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.7910180832259357;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.19755965704098344;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.08756307768635452;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.9107359757181257;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.07337446860037744;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.9323945494834334;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.20162265584804118;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.4321618848480284;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.10807064105756581;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.6601519037503749;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.07813165383413434;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.14744292455725372;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.12419141083955765;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.7051348385866731;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.3562821571249515;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.6364618549123406;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.1401073751039803;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.009800170548260212;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.71656548185274;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.8849994472693652;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.453993545146659;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.19101801072247326;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.6738614726345986;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.27942821360193193;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.015108272898942232;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.02973288926295936;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.11767491372302175;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.795386673649773;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.9278883007355034;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.7195415708702058;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.7257249092217535;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.3542438102886081;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.6649739749263972;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.03589323256164789;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.5878535606898367;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.02799911005422473;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.854529116069898;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.09565379400737584;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.7211252111010253;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.8447922058403492;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.81156284827739;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.10806133667938411;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.47061021835543215;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.23579868581146002;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.19435527501627803;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.07172183459624648;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.18697061040438712;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.7724201397504658;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.0875424665864557;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.06094726035371423;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.10471012769266963;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.961365754250437;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.5530236749909818;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.17058691894635558;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.7593963709659874;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.5010167073924094;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.40909989830106497;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.14445817656815052;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.7101217452436686;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.0041521398816257715;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.3630084819160402;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.851343210786581;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.8394242050126195;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.6716296903323382;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.9342487549874932;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.306536712218076;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.5644439484458417;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.1884383603464812;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.16255300538614392;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.33969349204562604;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.15990302269347012;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.474129153881222;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.9138792741578072;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.340420660097152;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.3170534644741565;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.4986941034439951;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.8867424568161368;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.6850081058219075;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.6704275344964117;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.6919054975733161;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.3249881954398006;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.8951979244593531;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.5542463432066143;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.9858611095696688;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.9077617391012609;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.5916239900980145;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.020893725333735347;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.8308500044513494;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.16400935617275536;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.09414223022758961;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.22482250118628144;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.5008582777809352;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.27489611180499196;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.5073545803315938;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.413044833811;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.04411779739893973;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.13861266942694783;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.5011919746175408;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.26018803007900715;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.17213479336351156;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.20634928322397172;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.42406120453961194;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.10681116417981684;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.6067315898835659;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.31359402905218303;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.37551151448860765;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.04735441762022674;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.7445404005702585;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.2233794224448502;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.7292311650235206;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.24346902780234814;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.6424909895285964;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.7768823672086;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.6720410932321101;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.35732959350571036;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.7182052885182202;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.5551179016474634;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.7516555876936764;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.6563844881020486;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.7215728536248207;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.9421226265840232;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.6149511279072613;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.825582699617371;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.4402385975699872;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.1285441918298602;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.14933762047439814;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.00781424273736775;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.6201517547015101;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.15263581578619778;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.44510259409435093;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.8215116437058896;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.5192994624376297;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.43902667611837387;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.35212871991097927;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.4078940199688077;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.7996811475604773;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.2085573028307408;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.3966959312092513;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.834673537639901;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.08000154397450387;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.21599726169370115;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.31377422949299216;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.4342848139349371;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.3880765524227172;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.37318437616340816;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.9219197235070169;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.430832514539361;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.420662536052987;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.02025677915662527;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.7651956260669976;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.24711191095411777;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.45307096443139017;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.23169200168922544;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.016241177916526794;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.907356220530346;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.5028163194656372;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.6518689633812755;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.6046681602019817;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.30768439662642777;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.5468397641088814;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.9746603793464601;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.7001326207537204;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.6447054350282997;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.6351035074330866;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.9332385847810656;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.7216793533880264;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.44584438274614513;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.78979506297037;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.9587358569260687;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.9984814436174929;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.3991798870265484;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.6059632115066051;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.9505705095361918;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.8114819163456559;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.09233115473762155;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.5042180058080703;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.4108066020999104;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.3523176636081189;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.4664052836596966;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.3299350708257407;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.07498656446114182;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.5916914085391909;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.6750409309752285;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.895391829079017;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.5558233465999365;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.035163759253919125;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.25079551665112376;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.587922828970477;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.6515710316598415;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.41134669561870396;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.19241655804216862;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.24316348833963275;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.9919058484956622;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.7210590839385986;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.46992954006418586;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.5703064631670713;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.6443612992297858;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.9491065475158393;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.24050276027992368;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.9204031820409;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.20913602807559073;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.9009292928967625;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.291923122247681;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.39795765141025186;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.9305979055352509;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.2503116496372968;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.718565606046468;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.3442500364035368;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.5010170303285122;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.04074291745200753;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.0038317698054015636;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.2944307648576796;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.9524606431368738;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.7686769142746925;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.6329916995018721;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.6244778945110738;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.3326128679327667;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.027403178391978145;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.07313707051798701;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.05359894153662026;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.5122357248328626;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.8708035610616207;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.4993020761758089;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.45367453852668405;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.6657677991315722;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.8310736033599824;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.16651955782435834;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.9091659237165004;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.43739043921232224;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.34260946908034384;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.13289440725930035;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.45627282257191837;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.5059236523229629;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.197650957852602;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.025358280865475535;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.9711882674600929;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.9359284972306341;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.6578671312890947;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.11417143605649471;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.12412131228484213;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.42422479926608503;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.9082034237217158;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.14586783992126584;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.39697099244222045;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.5855545667000115;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.04818318272009492;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.17236330546438694;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.6503519383259118;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.9110488700680435;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.9171548529993743;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.5666352091357112;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.537100852932781;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.22973190783523023;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.7969304374419153;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.6261680054012686;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.012833666522055864;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.7527325993869454;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.201924208085984;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.20012637902982533;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.8766010629478842;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.8925939111504704;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.23233889159746468;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.26020341413095593;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.5732623448129743;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.9038122815545648;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.9197144969366491;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.5891212546266615;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.9956273927818984;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.6708466212730855;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.5440770646091551;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.524429997196421;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.6362977516837418;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.41271393140777946;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.027580261463299394;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.9462443543598056;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.6505830169189721;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.02385440398938954;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.7572094844654202;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.9027031471487135;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.940531900851056;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.6907884676475078;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.41902671684511006;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.23005333356559277;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.27816581283695996;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.41067776270210743;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.1727054826915264;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.11851391405798495;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.5096902311779559;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.9596285712905228;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.11177299451082945;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.5586659407708794;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.6679869808722287;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.19689466222189367;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.35752053558826447;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.9968848051503301;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.5467198689002544;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.6964253871701658;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.42424398055300117;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.4455291850026697;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.3744147550314665;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.5843598421197385;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.29062311281450093;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.37749920785427094;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.5782431249972433;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.9753086641430855;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.8081462276168168;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.9922633825335652;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.2860362106002867;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.4372853741515428;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.6304374760948122;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.22856067959219217;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.01622400595806539;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.5070908758789301;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.04661390604451299;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.05298078223131597;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.5552262389101088;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.7418228411115706;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.2286042550113052;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.37658764445222914;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.7813278832472861;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.9969136377330869;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.1708706698846072;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.4589264758396894;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.588073322782293;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.7163916153367609;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.9587528801057488;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.7892838595435023;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.22490923549048603;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.883185503538698;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.805132920620963;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.42460250901058316;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.46537671447731555;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.36178396455943584;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.3424024819396436;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.11299275024794042;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.8428086210042238;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.7106989533640444;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.5716478661634028;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.19044795725494623;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.5363059130031615;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.1950864102691412;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.6668567303568125;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.5680960738100111;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.4457694203592837;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.1289326895494014;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.7551698505412787;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.9909902994986624;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.6917455473449081;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.010286158649250865;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.7070060197729617;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.5954123905394226;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.46925032464787364;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.7151070588734001;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.9980581072159111;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.38821805850602686;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.8193551579024643;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.15983577258884907;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.5101179364137352;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.9320613667368889;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.06973319360986352;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.029191860696300864;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.9038377229589969;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.1260603100527078;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.44073084695264697;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.4218235726002604;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.45111675816588104;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.8871505837887526;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.5123157680500299;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.6311316343490034;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.6690852479077876;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.6717684913892299;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.4384265469852835;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.7772649279795587;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.5369657487608492;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.6006544255651534;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.6249654646962881;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.49497309140861034;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.2686839774250984;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.7910682936199009;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.3184088470879942;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.8090749101247638;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.837315836455673;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.18978202599100769;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.618464874336496;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.9374340323265642;
                        
            }
            randomGeneratorStep = 0;
            return 0.0;
            
        }
static void bugNav(Direction dir) throws GameActionException{
            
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
            
        }
static void attackRobot(RobotInfo robot) throws GameActionException{
            
                switch(robot.getType()){
                    case CAT:
                        if(rc.canAttack(robot.getLocation().translate(0,0))){
                            rc.attack(robot.getLocation().translate(0,0),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(1,0))){
                            rc.attack(robot.getLocation().translate(1,0),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(0,1))){
                            rc.attack(robot.getLocation().translate(0,1),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(1,1))){
                            rc.attack(robot.getLocation().translate(1,1),Math.min(2, rc.getAllCheese()));
                        }
                        break;
                    case RAT_KING:
                        if(rc.canAttack(robot.getLocation().translate(0,0))){
                            rc.attack(robot.getLocation().translate(0,0),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(-1,-1))){
                            rc.attack(robot.getLocation().translate(-1,-1),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(-1,0))){
                            rc.attack(robot.getLocation().translate(-1,0),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(-1,1))){
                            rc.attack(robot.getLocation().translate(-1,1),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(0,-1))){
                            rc.attack(robot.getLocation().translate(0,-1),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(0,1))){
                            rc.attack(robot.getLocation().translate(0,1),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(1,-1))){
                            rc.attack(robot.getLocation().translate(1,-1),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(1,0))){
                            rc.attack(robot.getLocation().translate(1,0),Math.min(2, rc.getAllCheese()));
                        }else if(rc.canAttack(robot.getLocation().translate(1,1))){
                            rc.attack(robot.getLocation().translate(1,1),Math.min(2, rc.getAllCheese()));
                        }
                        break;
                    default:
                        if(!rc.canAttack(robot.getLocation())) break;
                        rc.attack(robot.getLocation(), Math.min(2, rc.getAllCheese()));
                }
                
        }
        }
        