
        package thread_7;
        import thread_7.*;
        import battlecode.common.*;
        public class RobotPlayer{
            // Static variable definitions
            static int moveCount = 5;static int turnCount = 0;static RobotController rc = null;static RobotInfo[] enemyRobots = new RobotInfo[8];static int enemyRobotsLength = 0;static RobotInfo[] allRobots = new RobotInfo[8];static int allRobotsLength = 0;static RobotInfo[] ratKings = new RobotInfo[8];static int ratKingsLength = 0;static MapInfo[] passableLocations = new MapInfo[8];static int passableLocationsLength = 0;static MapInfo[] visibleCheeseLocations = new MapInfo[8];static int visibleCheeseLocationsLength = 0;static MapInfo[] visibleDirtLocations = new MapInfo[8];static int visibleDirtLocationsLength = 0;static MapInfo[] visiblePassableLocations = new MapInfo[8];static int visiblePassableLocationsLength = 0;static double[] mapEncoding = new double[81];static double[] robotEncoding = new double[20];static float squeak = 0f;static int kingIndex = -1;static int lastRobotPassSize = 0;static int lastCheeseValue = GameConstants.INITIAL_TEAM_CHEESE;static enum ratKingStates {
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
            
            RobotEncoder.activate(robot.getTeam().isPlayer() ? 0d : 1d, (double) robot.getHealth(), (double) robot.getLocation().x, (double) robot.getLocation().y, (double) robot.getDirection().ordinal(), (double) robot.getType().ordinal(), (double) robot.getRawCheeseAmount(), robot.getCarryingRobot() != null ? 1d: 0d);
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
                        return 0.7903606405016035;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.19859354756772518;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.8573380429297686;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.8947823983617127;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.8518847941886634;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.7929431891534477;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.08049902226775885;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.9302783661987633;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.8237533539067954;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.21748966700397432;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.1854609956499189;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.31802356871776283;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.4469122013542801;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.49943314120173454;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.45798983983695507;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.6100841988809407;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.8086641151458025;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.8547142066527158;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.7814172441139817;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.822307791095227;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.8696394907310605;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.6886855470947921;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.4735446395352483;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.5559141912963241;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.15401697903871536;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.5359171836171299;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.42864933190867305;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.9798673752229661;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.7310726977884769;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.4926955627743155;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.657924490282312;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.7350828894414008;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.15891749295406044;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.7715462855994701;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.5455933876801282;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.750318287871778;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.04168552835471928;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.9898324687965214;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.12696684943512082;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.34255656437017024;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.6784078907221556;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.7461636958178133;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.7371316782664508;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.7878569166641682;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.39432168821804225;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.22423540707677603;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.7633265438489616;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.14202129817567766;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.07793113077059388;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.7305725200567394;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.4210712593048811;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.32024409784935415;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.07164299883879721;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.07693219278007746;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.7800073549151421;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.722294473554939;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.08080723322927952;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.4217271595261991;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.7333520764950663;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.8215110362507403;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.8911536794621497;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.3500490956939757;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.7404030286706984;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.14228866854682565;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.33099932689219713;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.09124955092556775;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.44501335080713034;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.011246676556766033;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.5353607798460871;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.48466323455795646;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.8228626947384328;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.7298956962767988;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.9540494170505553;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.022938492707908154;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.3364446305204183;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.23933689179830253;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.39222602522931993;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.9963055192492902;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.12254900159314275;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.8018929536920041;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.8878931489307433;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.28011550451628864;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.12400508904829621;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.6221340170595795;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.027047956828027964;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.3646888816729188;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.09318107226863503;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.1560326055623591;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.11667941021732986;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.38758446276187897;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.9110052466858178;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.4399203024804592;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.5086407498456538;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.8017128291539848;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.03894072491675615;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.13659711787477136;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.8755166311748326;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.23186563956551254;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.37670072237960994;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.45132801961153746;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.5006862075533718;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.07299120631068945;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.978682772256434;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.5938169138971716;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.287325490033254;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.2524103014729917;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.03714503441005945;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.7807338808197528;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.9111584147904068;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.49029937852174044;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.7009185927454382;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.009533777134492993;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.6977558380458504;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.5756479219999164;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.7629030167590827;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.10653738141991198;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.969604569254443;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.9171267494093627;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.8255824416410178;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.43590326560661197;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.3907224219292402;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.917873278260231;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.06043162033893168;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.04503452172502875;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.0535042998380959;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.35901724081486464;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.16263800021260977;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.898957988480106;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.2978738737292588;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.07505593704991043;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.36746865324676037;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.05936077702790499;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.7170891328714788;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.8794754755217582;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.263764614937827;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.18462166702374816;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.29829667625017464;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.1720680478028953;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.36836182861588895;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.7472974597476423;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.33028909168206155;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.14021313842386007;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.4165814039297402;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.18863961496390402;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.5935442899353802;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.3291743164882064;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.7897453105542809;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.7574528658296913;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.9520852051209658;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.255328434985131;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.7668039367999882;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.23361545195803046;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.575572972651571;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.45744732418097556;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.6681605901103467;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.3863938171416521;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.9569882806390524;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.7986305837985128;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.742123280884698;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.9260653830133379;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.3041488076560199;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.9040862659458071;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.6200502293650061;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.7192387222312391;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.2676718016155064;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.27614955813623965;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.9685072784777731;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.09202930005267262;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.6026166728697717;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.9509797957725823;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.9342972934246063;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.31147913984023035;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.29261421225965023;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.47907384927384555;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.318884534528479;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.10703086364082992;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.7664543478749692;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.2608947940170765;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.9420586708001792;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.09928914695046842;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.2083543469198048;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.005202328087761998;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.7585733199957758;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.1522439958062023;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.5773260944988579;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.4800444575957954;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.5901936003938317;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.6516845512669533;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.7526815000455827;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.06733086286112666;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.8473039416130632;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.6722326870076358;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.23939075670205057;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.7038577371276915;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.42581182438880205;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.38948911405168474;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.2057074224576354;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.22506723692640662;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.9949299651198089;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.062279975740239024;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.3784159712959081;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.22448559920303524;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.09533114545047283;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.6499082127120346;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.33728065551258624;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.6189597880002111;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.09377022995613515;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.48953824234195054;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.9026303510181606;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.9642277651000768;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.08612789656035602;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.8810345544479787;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.1613198253326118;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.5331400418654084;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.5259009443689138;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.3147056472953409;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.8474511816166341;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.42657844233326614;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.2593464907258749;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.004669074201956391;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.7276386560406536;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.7445195810869336;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.7718178972136229;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.5379759254865348;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.005761862965300679;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.35852887690998614;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.24380917171947658;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.40832569915801287;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.19991336041130126;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.12730966182425618;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.5345287534873933;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.6994755684863776;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.4870616323314607;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.45652401307597756;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.5594744314439595;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.31864750455133617;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.30184825556352735;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.6503197660204023;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.5308926759753376;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.05680972128175199;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.45383043633773923;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.6382421019952744;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.28739716834388673;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.8572872141376138;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.3803387370426208;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.7549449917860329;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.5082644016947597;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.0996330224443227;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.10365172289311886;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.587598750833422;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.6340583004057407;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.8529045097529888;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.8866921784356236;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.6348832619842142;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.4025717740878463;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.19822962093167007;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.26291868765838444;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.2198478989303112;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.9089484445285052;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.8145790474954993;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.4808363215997815;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.47111885994672775;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.6362455084454268;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.8090188400819898;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.7072479056660086;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.2208800562657416;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.08193074236623943;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.6045309021137655;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.363536071497947;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.15932519431225955;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.34443982993252575;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.23939546151086688;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.48510738112963736;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.31039496953599155;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.8993918721098453;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.4558905225712806;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.48592503857798874;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.8135215076617897;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.6641383909154683;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.514016704633832;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.3007853601593524;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.7826712366659194;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.7106251025106758;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.4378230352886021;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.7934219017624855;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.2920239476952702;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.8580985241569579;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.20213845651596785;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.883137117838487;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.9097535975743085;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.4780529693234712;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.494207302108407;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.7839428691659123;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.04323787963949144;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.43500714004039764;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.38957663462497294;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.8634153150487691;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.8788410390261561;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.7791107608936727;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.4477140430826694;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.3821405384223908;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.5982128432951868;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.5846479767933488;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.3070150837302208;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.6044073249213398;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.26483318326063454;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.3882975014857948;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.6350351914297789;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.6551014261785895;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.6078335295896977;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.3595726415514946;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.20383323123678565;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.6402803703676909;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.7736859968863428;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.42530282959342003;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.24338555824942887;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.9466156805865467;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.5449628052301705;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.46402212348766625;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.7356770124752074;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.870526138227433;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.2588542657904327;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.7074338309466839;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.04597200429998338;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.6509707281365991;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.32080853055231273;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.32101665437221527;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.587608196074143;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.5808837506920099;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.24787122826091945;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.7912217597477138;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.23657724843360484;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.49391738581471145;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.00815456616692245;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.4838390778750181;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.21470020432025194;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.1949150029104203;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.6178952446207404;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.15928226173855364;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.410249603446573;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.908082828624174;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.6407166968565434;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.3714940107893199;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.3964537316933274;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.9762743867468089;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.40151534462347627;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.04108146275393665;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.46472307154908776;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.7517871418967843;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.44736422318965197;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.6964796399697661;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.2381992843002081;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.022121969843283296;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.6566658427473158;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.0847118841484189;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.807469907682389;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.714472122490406;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.5351664477493614;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.9980176889803261;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.4639158931095153;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.939960311865434;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.18032434699125588;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.05848834756761789;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.22830297239124775;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.6605093462858349;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.665971945039928;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.7695154303219169;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.44690222875215113;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.3504039738327265;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.9759046311955899;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.13428341480903327;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.2854990465566516;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.9329842303413898;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.5659042687620968;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.12025084835477173;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.6096705491654575;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.12506743893027306;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.8235702216625214;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.5501449150033295;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.011615914292633533;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.2379514507483691;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.25971983512863517;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.6917521860450506;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.43325311271473765;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.7893162865657359;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.1190359618049115;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.8496560582425445;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.6700311843305826;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.16589210252277553;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.7553626277949661;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.8649676293134689;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.024328048806637526;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.9413885835092515;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.9749209126457572;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.3851280377712101;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.6657959974836558;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.41815572138875723;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.7632735352963209;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.8260490067768842;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.5075744537170976;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.5418313359841704;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.1519541135057807;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.25707892095670104;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.9404083145782351;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.9916610766667873;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.3825512120965868;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.8563057018909603;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.1651557758450508;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.6916977032087743;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.6285674558021128;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.9838318570982665;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.8419868005439639;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.4247438602615148;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.917836750857532;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.8317955313250422;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.08223007409833372;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.6790918186306953;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.2860985826700926;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.45324851549230516;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.40606204024516046;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.15407933830283582;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.19153882283717394;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.8252248549833894;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.1594889413099736;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.3678480719681829;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.5787398684769869;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.6106335711665452;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.8116489686071873;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.0030941092409193516;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.17931266478262842;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.8294257060624659;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.13931294134818017;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.5840529531706125;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.8360656928271055;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.5340723877307028;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.439469258999452;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.8075798186473548;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.9790263886097819;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.6978218569420278;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.04360072175040841;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.9902357158716768;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.7207181788980961;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.030768362805247307;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.040905331494286656;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.293244416359812;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.8759782302659005;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.6514381701126695;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.9661748795770109;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.03726092539727688;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.6157016004435718;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.8153607989661396;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.27415399602614343;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.3709659625310451;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.3306858872529119;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.5981432187836617;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.7583900813478976;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.11383652407675982;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.7860950171016157;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.9913358187768608;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.6061619617976248;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.4876695382408798;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.19485620548948646;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.6864680561702698;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.4651879461016506;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.8992532656993717;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.2905878056772053;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.18538375804200768;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.6764226951636374;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.31702032475732267;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.5171433046925813;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.33810460241511464;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.5296575096435845;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.5871438169851899;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.44634754746221006;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.3046131255105138;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.7738785874098539;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.4661827285308391;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.32522140769287944;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.8855081712827086;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.8912597843445837;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.41582225542515516;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.3569203088991344;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.7521405767183751;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.09917030460201204;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.27693477529101074;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.9492776088882238;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.5318802676629275;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.599718727171421;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.7688512844033539;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.4562195837497711;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.9906424353830516;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.30789596820250154;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.19757209508679807;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.05913056409917772;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.0700136327650398;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.004252323880791664;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.5697963889688253;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.07657548831775784;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.5172440295573324;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.5993266191799194;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.29557014838792384;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.23787982459180057;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.4048204841092229;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.41114451736211777;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.08042654767632484;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.927030359627679;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.6484489203430712;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.10417453851550817;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.9502284417394549;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.2433510252740234;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.4285007701255381;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.37127752765081823;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.690271386411041;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.9747864480596036;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.03524133958853781;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.1359114486258477;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.29467726685106754;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.9469436942599714;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.7077082947362214;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.7617516226600856;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.029358319472521544;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.008402209728956223;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.3446969350334257;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.10579518415033817;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.5384145674761385;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.636814555618912;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.309996641241014;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.44868460507132113;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.6023958886507899;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.2882707074750215;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.21518864342942834;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.2899773591198027;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.5490405431482941;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.6155399326235056;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.9149520185310394;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.711427957052365;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.028636195231229067;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.7644436843693256;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.44476188998669386;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.10223465412855148;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.5923394176643342;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.17258462123572826;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.551531177945435;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.9266797485761344;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.9015105369035155;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.9979487450327724;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.8055639194790274;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.1678181909956038;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.9153068265877664;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.38905533333308995;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.6734514676500112;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.4621235281229019;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.958581292303279;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.10380936623550951;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.6733860145322978;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.5240859305486083;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.797687173821032;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.46045917784795165;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.06592931062914431;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.7054347498342395;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.9666612194851041;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.7955846807453781;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.018126139184460044;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.13811905356124043;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.014701941749081016;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.7064270181581378;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.79682631441392;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.5111080999486148;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.8870464370120317;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.03944599535316229;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.36417977046221495;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.561054683290422;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.9248564157169312;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.030459469184279442;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.01667538797482848;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.1360537486616522;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.7443487069103867;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.45591358258388937;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.8941029992420226;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.6782601701561362;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.6048827250488102;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.3509184413123876;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.3922670525498688;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.983068942790851;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.15564865432679653;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.38193756015971303;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.26056276145391166;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.21270483476109803;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.6920450991019607;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.5206588129512966;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.23362939595244825;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.7944873245432973;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.17700259829871356;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.4810875297989696;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.2808844060637057;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.39330938551574945;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.4863260022830218;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.5674540009349585;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.062149361008778214;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.44137141038663685;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.7661539511755109;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.534202239708975;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.24996563605964184;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.9947206180077046;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.9927389498334378;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.210638711694628;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.8010541170369834;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.1942124436609447;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.9908434860408306;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.7122042740229517;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.38124672253616154;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.2707464040722698;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.010703874053433537;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.10089017101563513;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.9603991461917758;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.07632067799568176;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.18040642933920026;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.940010316669941;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.7232331109698862;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.8407997244503349;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.5120617321226746;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.838458500104025;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.6851361654698849;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.9716389458626509;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.5246590278111398;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.3467928902246058;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.6587526535149664;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.829856893979013;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.5105757906567305;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.5181031611282378;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.5319232735782862;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.9664651332423091;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.6997566660866141;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.7716662941966206;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.35505290306173265;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.5833548989612609;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.23410635069012642;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.3321950773242861;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.06565209524706006;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.9484790971037;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.7277924518566579;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.9649160751141608;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.31622568890452385;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.3013002185616642;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.3896359975915402;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.9929197372402996;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.394058981211856;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.21113320416770875;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.015308900503441691;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.9968012317549437;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.2900626284535974;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.7092824119608849;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.671326705487445;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.9000003645196557;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.825348794227466;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.9722971059381962;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.5600712411105633;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.8397943617310375;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.9654988304246217;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.9488999517634511;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.19406159012578428;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.19748330838046968;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.4040237916633487;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.4925099634565413;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.13064119569025934;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.2645279325079173;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.3249943780247122;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.27546742954291403;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.08503575646318495;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.02152356691658497;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.9941374491900206;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.23657272825948894;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.2735401715617627;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.3386080921627581;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.16740456805564463;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.6488460490945727;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.8759790870826691;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.05258093192242086;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.482291572727263;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.23686497029848397;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.6422214885242283;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.12032047472894192;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.6528466893360019;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.9262781068682671;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.2948562605306506;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.5143406845163554;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.5003890157677233;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.6275838117580861;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.8483478114940226;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.4255816685035825;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.6441775041166693;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.13041028543375432;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.3074951071757823;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.7855053481180221;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.3166610114276409;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.12036227877251804;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.6904794734437019;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.14361786982044578;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.7508660755120218;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.12170506711117923;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.2671028869226575;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.6004980497527868;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.23294981778599322;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.1882241452112794;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.013312636176124215;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.8819510228931904;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.12834013649262488;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.5537574847694486;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.8281006689649075;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.10352550842799246;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.6045354623347521;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.6254624659195542;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.4823811899404973;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.6079369918443263;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.15585526125505567;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.47668611793778837;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.030733668943867087;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.4588890995364636;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.5345918682869524;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.4062390166800469;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.7175261313095689;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.5381320603191853;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.9274581903591752;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.5101347656454891;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.27423719968646765;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.6578399236313999;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.7226734235882759;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.8023203047923744;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.477974463487044;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.8393052963074297;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.9148872080259025;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.5607377856504172;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.3632355087902397;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.8442506126593798;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.7233355599455535;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.06232085241936147;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.9197717122733593;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.7112806264776736;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.9234772413037717;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.16923714824952185;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.9905216279439628;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.5544716112781316;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.797283650143072;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.8950915348250419;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.11753756273537874;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.5258119471836835;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.2515472127124667;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.6959892986342311;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.979682351462543;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.876414283644408;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.2569738673046231;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.715234752278775;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.6892338653560728;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.062071332009509206;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.43970400420948863;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.48969235620461404;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.31419393606483936;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.26231552474200726;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.4518173593096435;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.3108109734021127;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.771826796932146;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.7823511073365808;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.9741046344861388;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.9759307974018157;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.38048310950398445;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.40194495022296906;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.7593218507245183;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.6783732010517269;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.25672783073969185;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.4267312113661319;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.8003533619921654;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.8508895027916878;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.2023694848176092;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.22527480497956276;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.7045397006440908;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.24570994405075908;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.4595475550740957;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.39083173125982285;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.13154097110964358;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.8699655660893768;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.5157446856610477;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.8025186103768647;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.6926073185168207;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.37271090620197356;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.7289109185803682;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.31295729661360383;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.6446529775857925;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.6673176526091993;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.13242554292082787;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.23223420116119087;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.6771798788104206;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.8912138137966394;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.036931708455085754;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.848267262103036;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.9620253834873438;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.13074968103319407;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.624622397357598;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.016357963206246495;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.05925760534591973;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.328240912174806;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.3005128186196089;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.8578170919790864;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.5014760382473469;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.413922751089558;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.08963056583888829;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.4873704023193568;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.428663567872718;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.21180726634338498;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.20653144805692136;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.4655262711457908;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.3698748725000769;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.5074773544911295;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.6420064172707498;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.701113167218864;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.14096939144656062;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.9398397754412144;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.9377777623012662;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.8997434086631984;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.9349714817944914;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.22882911935448647;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.22668339195661247;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.16672382387332618;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.8580098962411284;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.30454960791394114;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.7692868886515498;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.07015766482800245;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.8565935678780079;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.10748019767925143;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.3922551986761391;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.17390929092653096;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.20996441785246134;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.38007784681394696;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.4979386196937412;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.41738505219109356;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.7512660862412304;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.47401547618210316;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.9153044607955962;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.7254077845718712;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.32803671644069254;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.3283216687850654;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.4550266226287931;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.25382210593670607;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.4554075859487057;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.25554126128554344;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.08856708835810423;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.8116104595828801;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.46331379329785705;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.3776886099949479;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.5662555366288871;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.7788278637453914;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.8533721989952028;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.8506973162293434;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.22748494939878583;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.06846952508203685;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.23597122239880264;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.8748709566425532;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.21824656054377556;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.26818355661816895;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.6238981261849403;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.05989533616229892;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.040184315061196685;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.6095586600713432;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.8483342053368688;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.28503379551693797;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.15630790940485895;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.3660410379525274;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.3832209790125489;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.3444203529506922;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.9082727651111782;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.2847064530942589;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.24429368926212192;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.7141603187192231;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.8076739481184632;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.5917145977728069;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.08714513760060072;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.3064539711922407;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.30905310180969536;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.20369572867639363;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.07913073804229498;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.7431401619687676;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.6552143339067698;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.11098718107677996;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.4941752452868968;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.5646941631566733;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.23380761942826211;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.40779112465679646;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.6937437828164548;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.6958289404865354;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.8385615975130349;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.9194784939754754;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.5235065880697221;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.3171216289047152;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.434794750995934;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.7585168180521578;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.09657608065754175;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.23532468499615788;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.3717188541777432;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.9703492366243154;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.4764101996552199;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.23561846744269133;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.5191784221678972;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.09329155297018588;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.8101422428153455;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.12303725257515907;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.7898518457077444;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.22025929507799447;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.367180198431015;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.9792350463103503;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.9434216693043709;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.48138137673959136;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.9338818697724491;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.6625080350786448;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.8914291122928262;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.860564086586237;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.3946210544090718;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.7253248495981097;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.09048565663397312;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.8326971472706646;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.9502642648294568;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.26224592071957886;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.0213115350343287;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.7481781162787229;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.6798570365644991;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.47795823705382645;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.3869046540930867;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.44920743885450065;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.7043220535852015;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.1284080003388226;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.41687229578383267;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.1230455155018717;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.07394849741831422;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.3693716530688107;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.1643663609866053;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.6919925548136234;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.48364895512349904;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.8578988534864038;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.872001085197553;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.43032411532476544;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.1305761227849871;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.24951219861395657;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.36788373184390366;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.358443477191031;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.20220307423733175;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.5788604461122304;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.18645551917143166;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.7211309706326574;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.8756793409120291;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.2610500957816839;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.2507126545533538;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.6901595641393214;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.5943892931099981;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.1955470193643123;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.33612489979714155;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.7857716095168144;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.9475189812947065;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.33996000583283603;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.925571528961882;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.9838249855674803;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.4391913036815822;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.6025132911745459;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.9320148786064237;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.5692765340209007;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.6798953241668642;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.5091907135210931;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.9866991981398314;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.7611285524908453;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.62403778382577;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.07552477600984275;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.5911243071313947;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.7188349175266922;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.6244192237500101;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.39212839817628264;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.5749378309119493;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.23747572232969105;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.34351835236884654;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.7716223178431392;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.8909209759440273;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.26857207529246807;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.299108759034425;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.45303181651979685;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.7975275167264044;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.4462733934633434;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.4775457268115133;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.025788364000618458;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.29378610011190176;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.9133621733635664;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.5592637213412672;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.6027814336121082;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.28394849272444844;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.6864120550453663;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.4990726124960929;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.12267446285113692;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.7312316261231899;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.6353297310415655;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.8147076384630054;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.9345001843757927;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.6913153973873705;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.530115234432742;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.1275020889006555;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.5070991341490299;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.6592128707561642;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.8595345665235072;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.7275844276882708;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.8988692525308579;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.835764420684427;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.9447197481058538;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.1611710679717362;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.7157866591587663;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.05710783880203962;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.98127446975559;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.24246929748915136;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.5376372502651066;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.5938853600528091;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.1474576680921018;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.25783070106990635;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.14773494889959693;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.10134872631169856;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.20749822561629117;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.6712874444201589;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.24155799648724496;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.7835205032024533;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.8051366419531405;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.02624821406789124;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.6299879702273756;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.9659351692534983;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.7362171863205731;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.9971681097522378;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.614677265053615;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.2539013384375721;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.1284026438370347;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.1843024822883308;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.21794225461781025;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.7375837187282741;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.9455229288432747;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.010317183565348387;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.615366839338094;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.8599631995894015;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.07372109685093164;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.6322909975424409;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.4227960023563355;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.3157658304553479;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.23632997856475413;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.05275763850659132;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.643064042320475;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.3280073869973421;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.20308641670271754;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.13537562917917967;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.3754567843861878;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.3564775614067912;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.3565995139069855;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.9741521019022912;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.749648621538654;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.6882957525085658;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.01785721443593502;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.9736463285516948;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.8963461285457015;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.9761215678881854;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.818805206567049;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.4863358458969742;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.2773169153369963;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.04333732440136373;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.6385276350192726;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.7938627596013248;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.6513556006830186;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.16453332919627428;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.7533262143842876;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.7179843524936587;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.2524171492550522;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.6556123157497495;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.8366101344581693;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.9842400853522122;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.6889835963957012;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.08090756717137992;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.6559964949265122;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.3069899878464639;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.47267750301398337;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.7688098214566708;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.6138700977899134;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.949201419018209;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.9768210053443909;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.1465708923060447;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.4459870506543666;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.6660725662950426;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.4344103157054633;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.6824814770370722;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.20002884580753744;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.5516356744337827;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.2904474993702024;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.9083137626294047;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.666550213471055;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.9554339323658496;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.29386788443662226;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.7072767615318298;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.5149750534910709;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.3285586240235716;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.2814148187171668;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.00550436950288713;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.18306874483823776;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.2717210613191128;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.908869527745992;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.42378272907808423;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.693253762787208;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.08276763488538563;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.15612070076167583;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.13801545836031437;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.7338210267480463;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.36877600755542517;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.7113893434870988;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.913428260711953;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.09981617680750787;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.5186061745043844;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.8806563257239759;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.7422498548403382;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.22373825893737376;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.9214641256257892;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.817344821523875;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.7413229206576943;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.5271057363133878;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.1039269061293453;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.683159270323813;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.26781502505764365;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.9452828704379499;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.8949187910184264;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.04027671320363879;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.8021216208580881;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.38633968075737357;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.15303355199284852;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.3389107696712017;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.05713992542587221;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.768606671364978;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.3627159805037081;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.704171656165272;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.3823653014842421;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.31132712215185165;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.8085742469411343;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.9492551574949175;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.5429149295669049;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.6110151750035584;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.5178046054206789;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.6236569355241954;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.2715927299577743;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.7447241395711899;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.9992731437087059;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.5015751430764794;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.6442107034381479;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.600812258431688;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.2138730939477682;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.3178126295097172;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.6971897741314024;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.7025122710037977;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.21137049538083375;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.04834266286343336;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.30513642681762576;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.583596118260175;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.5787508154753596;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.9376181247644126;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.10322928871028125;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.3328425334766507;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.11635703034698963;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.07286938838660717;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.5057221045717597;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.4851621671114117;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.7850195872597396;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.28381043835543096;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.3344798870384693;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.961088570766151;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.7434612261131406;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.7120128525421023;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.19565831520594656;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.12596004595980048;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.424210662022233;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.24567896290682256;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.9708061059936881;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.9107952089980245;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.4585644693579525;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.05608148570172489;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.5303097951691598;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.46076715481467545;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.15682304464280605;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.3074494518805295;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.6773561742156744;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.4821530787739903;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.6766123175621033;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.6447819024324417;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.24067060463130474;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.8588647593278438;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.5024830540642142;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.5280443776864558;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.9274769930634648;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.40399761754088104;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.8201193346176296;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.40540103567764163;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.29596338304691017;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.2298286729492247;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.7125296602025628;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.3220706428401172;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.005495829740539193;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.9081088092643768;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.888420109404251;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.5498124759178609;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.6601636982522905;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.6356178550049663;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.1210630948189646;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.023200081195682287;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.9585883673280478;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.020391177153214812;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.3263767519965768;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.8129818430170417;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.37885662890039384;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.4694402033928782;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.8610171552281827;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.9891865677200258;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.4628624578472227;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.7340054661035538;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.2030559352133423;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.9769039088860154;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.19620332564227283;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.48831683630123734;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.7900831203442067;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.6144418048206717;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.8911638669669628;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.01984607079066336;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.15398201160132885;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.543990287464112;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.22888241079635918;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.13162927678786218;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.44884363235905766;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.6472686589695513;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.4756325865164399;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.9475708827376366;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.7689649765379727;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.8623506769072264;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.8826960588339716;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.47412811196409166;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.415499618742615;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.3208908725064248;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.8970254892483354;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.196935563813895;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.009722349932417274;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.03675704472698271;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.10287236492149532;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.14018197869881988;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.3867658043745905;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.3406724678352475;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.0705867069773376;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.13867183844558895;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.5732922176830471;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.7398119459394366;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.37116719665937126;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.231214887695387;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.38335111760534346;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.8248646729625762;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.9967582668177783;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.4769785145763308;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.1783002712763846;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.6025703172199428;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.1419439024757594;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.32766382675617933;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.8058466790243983;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.24537420738488436;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.7818826269358397;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.5167281662579626;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.22261649533174932;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.973428841913119;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.6483524455688894;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.38450573291629553;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.6887232158333063;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.022599430987611413;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.47272055596113205;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.764766231412068;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.8706206092610955;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.6721837348304689;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.1216170359402895;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.8659962951205671;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.9861107179895043;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.37247932935133576;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.6002255680505186;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.6649469565600157;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.9014080928172916;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.7183446655981243;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.0782647121232003;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.5871789494995028;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.5164656382985413;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.05604066397063434;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.5506138049531728;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.9790220593567938;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.6690434629563242;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.7845012415200472;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.5528811768162996;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.7566854332108051;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.03025641990825534;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.3348075286485255;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.8424793055746704;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.29382674652151763;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.2174688836093992;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.4844534080475569;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.4137801870238036;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.3828075644560158;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.6374016406480223;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.3942315902095288;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.24857760639861226;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.27049746410921216;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.5560817513614893;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.05012964992783964;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.3478557134512812;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.15820048958994448;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.7989756464958191;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.21266278182156384;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.08231811854057014;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.3187715837266296;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.5193620482459664;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.11700388416647911;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.04817918362095952;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.019842520589008927;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.7196317475754768;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.8003024419303983;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.7017930787988007;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.636817684629932;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.42444548080675304;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.6790098722558469;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.8934058530721813;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.9114210975822061;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.39441258064471185;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.3759853180963546;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.20518345339223742;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.40330501622520387;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.12265456793829799;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.0984233922790736;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.7361610268708318;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.08905634027905762;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.3597855505067855;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.4603463232051581;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.16226502181962132;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.24278211826458573;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.023674438940361142;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.20410529058426619;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.8697347054257989;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.3842897687572986;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.3692768814507872;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.18294009403325617;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.3856200377922505;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.7893875162117183;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.09357426292262971;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.7426857776008546;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.6350978242699057;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.7115741290617734;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.9190226541832089;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.6684578736312687;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.35485023236833513;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.16877822950482368;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.12296186038292944;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.11407078756019473;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.30412408034317195;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.6919235838577151;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.07745969737879932;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.8719899256248027;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.7849696271587163;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.5772867451887578;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.431751380674541;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.2419473361223936;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.4581818515434861;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.44677951373159885;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.6182279901113361;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.3640689682215452;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.7009309853892773;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.5636340379714966;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.05313397292047739;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.9693582796026021;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.4052569882478565;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.4097665944136679;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.8457357906736434;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.8642822322435677;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.9746059076860547;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.28322819201275706;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.3068139150273055;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.9523622835986316;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.16038048663176596;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.7448109472170472;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.020178427454084158;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.5435997382737696;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.8784326303284615;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.63381776236929;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.36427580611780286;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.20889498409815133;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.6422502275090665;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.6062355437316;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.15421548415906727;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.45266590476967394;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.6081512605305761;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.5337251611053944;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.5792015951592475;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.9974523258861154;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.5291759313549846;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.4796878690831363;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.31327439681626856;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.1000970893073827;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.9840235733427107;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.6171655002981424;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.02651488338597119;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.8912941655144095;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.5106295410078019;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.9944624986965209;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.9617690416052938;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.11612329818308353;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.9680291027761996;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.4073020373471081;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.7510910732671618;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.5498007305432111;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.8775647978764027;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.8175888014957309;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.13661807216703892;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.9111400593537837;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.6752726330887526;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.01687692292034626;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.7780148615129292;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.5446707543451339;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.8708985990379006;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.7563530572224408;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.794177534757182;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.3475337421987206;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.6888474263250828;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.9316661928314716;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.011771615594625473;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.18606108287349343;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.46960242558270693;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.624002440366894;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.9827741808257997;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.4128466616384685;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.6547094162087888;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.17112670722417533;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.7439604827668518;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.3186746605206281;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.3515761906746775;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.25668610678985715;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.9358607600443065;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.31076828809455037;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.10809669177979231;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.29422999429516494;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.24714288162067533;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.26004403503611684;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.7300258143804967;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.038745655212551355;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.8286384572274983;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.4320522830821574;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.6272612120956182;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.017325045308098197;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.9169873485807329;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.8955274973995984;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.5484780988190323;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.9401885075494647;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.7321550771594048;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.12308467109687626;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.7918566041626036;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.17325364565476775;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.6612252583727241;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.7404144122265279;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.49021327844820917;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.148803397314623;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.06891601392999291;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.7135743140242994;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.2363390764221549;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.1416634051129222;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.006188208470121026;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.404943608911708;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.13418871676549315;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.9731433684937656;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.25392388296313584;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.6916869357228279;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.9726401886437088;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.7632787362672389;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.9662046292796731;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.032998776994645596;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.8844285702798516;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.5217442456632853;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.15420660749077797;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.9568063388578594;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.8652333652134985;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.5760788060724735;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.3821520861238241;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.139190087094903;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.24535334459505975;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.17691901442594826;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.724086572881788;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.9549726378172636;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.8162617082707584;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.3820825719740242;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.9920669950079173;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.32504749950021505;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.8077125560957938;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.8261202326975763;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.3894195663742721;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.8123818684834987;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.8130121496506035;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.5587571561336517;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.3812727767508477;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.7675465666688979;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.7648881662171334;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.6904663175810128;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.029343978967517614;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.5675289994105697;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.7883274999912828;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.9339596410281956;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.1064536259509623;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.32729810802266;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.6003650478087366;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.41890911292284727;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.6529674914199859;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.22466308996081352;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.35274546197615564;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.9895432654302567;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.5585844316519797;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.0833353791385889;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.29534370079636574;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.1025091391056776;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.7133922439534217;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.6016940618865192;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.3761946524027735;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.4634895594790578;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.7833816248457879;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.38526469469070435;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.6880481231492013;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.4577782719861716;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.030150587670505047;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.9839014890603721;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.11933937086723745;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.2985541885718703;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.9672221983782947;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.2152723567560315;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.503056637942791;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.10470749484375119;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.25613280455581844;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.38503282610327005;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.046565596014261246;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.06496847700327635;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.7811878540087491;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.40713391173630953;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.6658382643945515;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.23887899215333164;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.3754433284047991;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.822892660740763;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.9005822145845741;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.005653450498357415;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.8265016942750663;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.7478835706133395;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.7322366656735539;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.9889111493248492;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.49218379333615303;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.5169916776940227;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.15946916677057743;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.518368701916188;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.39213382662273943;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.4742128162179142;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.2280910809058696;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.16424845973961055;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.11119454493746161;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.5404334613122046;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.8164690916892141;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.6982704033143818;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.45343031105585396;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.06765756011009216;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.904357279650867;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.7498088618740439;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.5373286353424191;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.9956806022673845;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.6569736644160002;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.016976262908428907;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.6553180424962193;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.4625129424966872;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.3291347168851644;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.15319585846737027;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.5341250146739185;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.9274914457928389;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.5309365727007389;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.42829946405254304;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.34288883465342224;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.2715794346295297;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.3860066260676831;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.03334288136102259;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.7660943944938481;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.0077687702141702175;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.4165834409650415;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.3710161473136395;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.8378972599748522;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.11609500693157315;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.08922625705599785;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.17182054393924773;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.7308858148753643;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.16129405447281897;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.6688713270705193;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.47135854652151465;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.4484711966942996;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.12147368025034666;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.08262419840320945;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.28949114470742643;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.46503656497225165;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.24589295126497746;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.8603825136087835;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.9598199250176549;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.2383396802470088;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.12765728076919913;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.9993373518809676;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.24405090976506472;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.18027059826999903;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.2422289641108364;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.042153032030910254;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.24362402106635273;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.39542548218742013;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.714450255734846;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.29202216397970915;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.3660297989845276;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.12199253728613257;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.8745311377570033;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.4235482590738684;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.8719957831781358;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.5237306307535619;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.397520556114614;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.5332441551145166;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.05511084501631558;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.3081554074306041;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.7172943814657629;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.4227631196845323;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.07304614107124507;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.8461903415154666;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.43291311827488244;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.5666181154083461;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.6103875418193638;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.38467667903751135;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.1696392686571926;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.9278106121346354;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.19918995187617838;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.06253902823664248;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.813184178667143;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.2900253520347178;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.40306842303834856;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.33036511903628707;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.9642165640834719;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.7849758544471115;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.5712177797686309;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.1491085523739457;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.4558950897771865;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.6462323104497045;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.8469425197690725;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.2134651211090386;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.03938035457395017;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.5729312046896666;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.4943956739734858;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.0634123501367867;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.9429481076076627;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.40930827194824815;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.7834017178975046;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.378938089357689;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.0725066033191979;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.49320790776982903;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.973008673870936;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.4467084303032607;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.636452097678557;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.6632662990596145;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.11463909526355565;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.431476975325495;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.8961338179651648;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.12124938960187137;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.3894916877616197;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.67606186773628;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.26159560889936984;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.6514593085739762;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.06660490855574608;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.732207152293995;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.9974097528029233;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.28882717271335423;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.12999452906660736;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.5194804819766432;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.7305145510472357;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.5991849850397557;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.5962713360786438;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.6457953182980418;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.10621306113898754;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.19602281576953828;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.09593842853792012;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.40093813464045525;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.012333631282672286;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.7494514535646886;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.29532202682457864;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.5789507490117103;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.7302606501616538;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.8451963139232248;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.8346576427575201;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.09214244969189167;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.0676915964577347;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.6095872344449162;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.07727531134150922;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.17383443494327366;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.027066631941124797;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.5396461035124958;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.2918866004329175;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.32237600022926927;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.05133106606081128;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.4665930913761258;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.94938581623137;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.32998754060827196;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.7903757616877556;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.5682472612243146;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.04806697950698435;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.2730189971625805;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.01463295891880989;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.9085222110152245;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.3851808961480856;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.7510503106750548;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.9735865297261626;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.6750508733093739;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.24345704354345798;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.3576536492910236;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.3464870017487556;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.22836917825043201;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.37530833249911666;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.3274987102486193;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.9241201796103269;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.5170746529474854;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.43591999798081815;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.6117182043381035;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.8337811676319689;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.19983002706430852;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.8470797031186521;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.008542126277461648;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.47382343863137066;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.5878447354771197;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.5635580525267869;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.934753056615591;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.4471924449317157;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.39261584635823965;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.07002520770765841;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.7532623435836285;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.7165898422244936;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.7274231200572103;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.9620145247317851;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.13188200281001627;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.4636269558686763;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.5737622713204473;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.7733321965206414;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.19586699036881328;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.6138718139845878;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.11974223190918565;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.10558676323853433;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.6232322514988482;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.19152683531865478;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.1548515756148845;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.028787913732230663;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.28527351771481335;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.7167282698210329;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.18572965054772794;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.5944763564039022;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.9575200635008514;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.555906722554937;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.21098709339275956;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.6821486079134047;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.3848743508569896;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.9092257786542177;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.41017414280213416;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.06957538332790136;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.5223900482524186;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.517100021475926;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.19474152848124504;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.42393843247555196;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.22299951943568885;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.9363466326612979;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.7733043134212494;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.7733396764378995;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.40263481088913977;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.4964594712946564;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.5669046298135072;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.3703069379553199;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.4869302399456501;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.9346294635906816;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.4813157308381051;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.8089620159007609;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.610524226212874;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.4455790859647095;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.28964210813865066;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.9698982427362353;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.48396226414479315;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.18288795417174697;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.17260413919575512;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.5657004648819566;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.22306944872252643;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.6199537280481309;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.40996870887465775;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.32149827782996;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.4454072571825236;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.35454688663594425;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.3011780329979956;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.7338340757414699;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.863615641137585;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.8571366628166288;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.6783039686270058;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.7388562173582613;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.6906050895340741;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.16281159012578428;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.9535317316185683;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.21922955778427422;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.6078403433784842;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.9828412036877126;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.6671643317677081;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.15661436156369746;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.2624601770658046;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.9909395948052406;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.9882606132887304;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.4434567056596279;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.5596038799267262;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.9054641034454107;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.1552172142546624;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.8877445100806653;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.8273082014638931;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.3243336926680058;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.6012760552112013;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.006594764068722725;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.24955613794736564;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.3847690930124372;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.7075078387279063;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.37510599312372506;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.5582320184912533;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.26062986021861434;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.17019212944433093;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.26984680630266666;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.5439966288395226;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.4292220592033118;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.9903082004748285;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.07953103189356625;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.38290531747043133;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.8712835919577628;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.09775330079719424;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.1071406293194741;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.3548777597025037;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.3117088763974607;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.6180514872539788;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.8118505184538662;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.3308592375833541;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.35000060428865254;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.7548822031822056;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.38724704133346677;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.24050739128142595;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.013559032930061221;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.42301808786578476;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.5180648472160101;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.7589672170579433;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.9223736110143363;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.38670983212068677;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.7925263894721866;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.39632856706157327;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.8264651810750365;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.8643784758169204;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.24929473479278386;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.8482420097570866;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.21267767273820937;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.5050192044582218;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.9443229055032134;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.5714302521664649;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.8632357388269156;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.5626179173123091;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.5297959507443011;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.7220469459425658;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.5282248933799565;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.19245791737921536;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.8529999940656126;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.822254226077348;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.1110823005437851;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.04956114664673805;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.08366490458138287;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.42833185265772045;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.7115007126703858;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.7195103883277625;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.3348237294703722;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.7478329315781593;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.9069569860585034;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.21650291071273386;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.6478420568164438;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.8031186868902296;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.3784914375282824;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.18762297532521188;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.24929748964495957;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.5803922719787806;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.6580974557437003;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.16122899763286114;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.34540055389516056;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.8881482039578259;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.25501719024032354;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.5228347619995475;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.9598453515209258;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.1336372180376202;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.00339279742911458;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.49253487470559776;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.38762594596482813;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.46884569013491273;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.962181399576366;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.02129386435262859;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.2448095476720482;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.44115964509546757;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.9101687385700643;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.7149313518311828;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.032816081773489714;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.7485329487826675;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.40707037854008377;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.6281477527227253;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.04741964372806251;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.6804003019351512;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.8131510484963655;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.45943420846015215;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.05599243496544659;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.0737829776480794;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.3660206403583288;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.08736437768675387;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.6220489088445902;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.7411110971588641;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.8155581944156438;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.10992581164464355;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.9412145153619349;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.6712558902800083;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.591445964993909;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.17072943225502968;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.07401436008512974;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.41164739546366036;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.3605270767584443;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.20285445731133223;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.3780209789983928;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.33499287418089807;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.2973092661704868;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.4207864797208458;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.40292338840663433;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.21541116968728602;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.6159238219261169;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.9860690485220402;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.5825813522096723;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.43336861464194953;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.4785846720915288;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.19754822016693652;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.4144157152622938;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.22663943376392126;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.39813978294841945;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.9711403222754598;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.702974155312404;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.543453244259581;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.12456803559325635;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.4183800017926842;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.8818993577733636;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.3388938829302788;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.5106097713578492;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.2859520900528878;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.2148993208538741;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.29022918874397874;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.6756644118577242;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.18792915204539895;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.9795645689591765;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.33486914983950555;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.1723601606208831;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.38770539383403957;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.454191570635885;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.5750099313445389;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.1955824070610106;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.5473045932594687;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.20356193487532437;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.8689454782288522;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.9239584114402533;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.7375494595617056;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.6026063272729516;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.4998765657655895;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.7614259689580649;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.25961710698902607;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.06208445108495653;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.2747400894295424;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.34817188186571;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.3523880250286311;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.8871913398616016;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.6550041509326547;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.5985240612644702;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.11156360385939479;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.21283246553502977;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.7430005839560181;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.13619825476780534;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.8725232761353254;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.7867989863734692;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.7480588245671242;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.10194236156530678;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.21309832157567143;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.7516741682775319;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.1645592616405338;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.2835404935758561;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.5259121893905103;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.28759315027855337;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.44269128586165607;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.8659884089138359;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.763165088603273;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.5056393533013761;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.3320418584626168;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.07010989263653755;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.48669848614372313;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.7800132699776441;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.41005341545678675;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.31924357591196895;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.3220402169972658;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.12674726895056665;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.8395487845409662;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.3287496247794479;
                        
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
        