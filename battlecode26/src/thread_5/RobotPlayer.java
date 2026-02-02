
        package thread_5;
        import thread_5.*;
        import battlecode.common.*;
        public class RobotPlayer{
            // Static variable definitions
            static int moveCount = 9;static int turnCount = 0;static RobotController rc = null;static RobotInfo[] enemyRobots = new RobotInfo[8];static int enemyRobotsLength = 0;static RobotInfo[] allRobots = new RobotInfo[8];static int allRobotsLength = 0;static RobotInfo[] ratKings = new RobotInfo[8];static int ratKingsLength = 0;static MapInfo[] passableLocations = new MapInfo[8];static int passableLocationsLength = 0;static MapInfo[] visibleCheeseLocations = new MapInfo[8];static int visibleCheeseLocationsLength = 0;static MapInfo[] visibleDirtLocations = new MapInfo[8];static int visibleDirtLocationsLength = 0;static MapInfo[] visiblePassableLocations = new MapInfo[8];static int visiblePassableLocationsLength = 0;static double[] mapEncoding = new double[81];static double[] robotEncoding = new double[20];static float squeak = 0f;static int kingIndex = -1;static int lastRobotPassSize = 0;static int lastCheeseValue = GameConstants.INITIAL_TEAM_CHEESE;static enum ratKingStates {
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
                        return 0.6492565234657377;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.4902397315017879;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.29425624245777726;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.12908218638040125;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.7673442049417645;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.3328845181968063;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.4683952408377081;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.2778444348368794;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.6392143762204796;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.1357964773196727;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.08553110482171178;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.8669364238157868;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.1538215682376176;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.9470678772777319;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.6235784448217601;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.27088102023117244;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.25214901310391724;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.5071909388061613;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.34132925304584205;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.15118191204965115;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.5172277532983571;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.14171576150693;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.4066859525628388;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.6177949530538172;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.13217176706530154;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.406027129618451;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.3638397103641182;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.6540907421149313;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.62413418921642;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.26212661736644804;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.07873261626809835;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.5449333742726594;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.30387811781838536;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.056627881713211536;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.5481034119147807;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.6077303192578256;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.44732164149172604;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.9666193726006895;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.4410717173013836;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.06210403679870069;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.04625899717211723;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.26538170501589775;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.20284655247814953;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.13343100785277784;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.5686653363518417;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.055432945024222136;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.9122985613066703;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.31535719661042094;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.8932240509893745;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.07171817449852824;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.5486239709425718;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.4965648369397968;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.0392283343244344;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.7608239625114948;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.453112498158589;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.48829977004788816;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.9384423678275198;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.23552149604074657;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.14394986466504633;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.16403039265424013;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.721854847157374;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.5092258325312287;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.6813033579383045;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.41347881872206926;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.9591225546319038;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.26040050317533314;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.1650226409547031;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.3129570020828396;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.9757808416616172;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.4912844207137823;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.1565484143793583;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.42086982959881425;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.4703123995568603;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.9078575484454632;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.4639913151040673;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.39243601937778294;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.7930848232936114;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.5017217139247805;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.7963521399069577;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.7403968456201255;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.9305722650606185;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.9024808506947011;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.2994199513923377;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.8817312673199922;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.5078278742730618;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.10567561001516879;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.554260702105239;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.8203941681422293;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.8720158173236996;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.9804308738093823;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.20913773030042648;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.5661698877811432;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.3430365005042404;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.8461884865537286;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.003330500330775976;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.2771069691516459;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.0616559898480773;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.9409524323418736;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.8148377765901387;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.7478905529715121;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.9082907014526427;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.40285309543833137;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.3444271991029382;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.8369570972863585;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.7494452954269946;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.6085375214461237;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.7489112038165331;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.8289245627820492;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.3237465494312346;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.46815578383393586;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.27730991248972714;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.7535705592017621;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.4637639131397009;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.9248152521904558;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.3061477483715862;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.047801504377275705;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.3775125159882009;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.3347335883881897;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.36794424522668123;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.05793342902325094;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.28727787686511874;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.651192270219326;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.3074902759399265;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.6733416195493191;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.9843773788306862;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.888182990020141;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.34340110537596047;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.2255790471099317;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.030235434183850884;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.08527394733391702;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.08441836363635957;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.9566255775280297;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.3351017392706126;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.7112225836608559;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.6161896698176861;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.48803039360791445;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.8666298801545054;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.815125695662573;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.9236975654494017;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.020722927758470178;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.24618079350329936;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.36690912465564907;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.9395966397132725;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.10316657205112278;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.8569998880848289;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.20148161170072854;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.6937897077295929;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.2437611122149974;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.7180730667896569;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.0837804856710136;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.4192354960832745;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.48803396453149617;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.05990830576047301;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.4607680339831859;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.09290416329167783;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.9271179891657084;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.33191757975146174;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.6689130407758057;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.0793152735568583;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.8185539788100868;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.7826682589948177;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.9199682981707156;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.7680327568668872;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.3561480746138841;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.8885524857323617;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.7964154935907573;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.13397641759365797;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.7799383699893951;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.958310438785702;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.6032238467596471;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.963136195205152;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.29747024294920266;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.8439567370805889;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.7839992232620716;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.6569556219037622;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.5410023485310376;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.25889065116643906;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.04146166332066059;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.4468200502451509;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.5476608611643314;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.3996082984376699;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.9153830104041845;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.6507687212433666;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.28466971684247255;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.7719562442507595;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.4245295049622655;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.5687198885716498;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.7902322225272655;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.31078374618664384;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.50957723823376;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.7679265972692519;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.4726831801235676;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.4212108198553324;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.2715026382356882;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.17151103215292096;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.5300701856613159;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.6346660205163062;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.6943483303766698;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.8252919954247773;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.9651947426609695;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.2828407061751932;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.9180051411967725;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.6574448591563851;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.45842664293013513;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.8968221524264663;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.8531906174030155;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.10242646373808384;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.47451648162677884;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.07819756516255438;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.4960106494836509;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.1732921504881233;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.18367405701428652;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.8304026159457862;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.25838493974879384;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.8987854174338281;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.301720607560128;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.30295476759783924;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.2453267357777804;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.24347917456179857;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.29666829109191895;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.7684646917041391;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.4644845388829708;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.4440163152758032;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.3860551237594336;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.9817606897559017;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.4521588992793113;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.2365084677003324;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.21949980570934713;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.5231959491502494;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.08624379360117018;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.18361595482565463;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.590143337380141;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.5932110745925456;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.9782450753264129;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.48223260743543506;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.23222293541766703;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.7733679341617972;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.7105722124688327;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.3186410213820636;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.13752867397852242;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.6660396486986428;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.8288346824701875;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.2540456533897668;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.9155158509965986;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.030314847826957703;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.7251875491347164;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.7019621937070042;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.6914153641555458;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.292836032807827;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.538095046998933;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.33293764432892203;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.972936061443761;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.9306002906523645;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.0682195641566068;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.7595611640717834;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.14318481017835438;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.5623738362919539;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.893034651177004;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.3781806007027626;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.4430541603360325;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.30711912154220045;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.8007815377786756;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.9290295001119375;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.13459968799725175;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.37353007518686354;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.6355560477823019;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.7430206544231623;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.06750614009797573;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.28619001246988773;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.539503789274022;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.8286585055757314;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.2259262769948691;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.10000486974604428;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.8217480394523591;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.6148234244901687;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.3353657585103065;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.7979747303761542;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.8063444993458688;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.7377766501158476;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.5195237773004919;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.6530459464993328;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.09300881531089544;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.7501708322670311;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.2293324451893568;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.14095054240897298;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.6936237977351993;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.4364399993792176;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.8479462880641222;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.8347610009368509;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.6388353041838855;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.2019343764986843;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.07678730366751552;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.6317940626759082;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.5930794898886234;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.7016370459459722;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.8357992933597416;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.6282874394673854;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.06682857894338667;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.07708460581488907;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.9477891852147877;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.640654026530683;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.42336501530371606;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.8816221745219082;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.9320899853482842;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.09412803943268955;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.20511478395201266;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.3826854934450239;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.3810601693112403;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.5990925913210958;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.875575251178816;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.9012707192450762;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.7709321326110512;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.8328962873201817;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.8400128253269941;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.07908097980543971;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.9032275720965117;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.6875630035065114;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.8300437028519809;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.863031973131001;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.2668745282571763;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.9370870899874717;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.14114729827269912;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.15217452845536172;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.7840093434788287;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.9276086180470884;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.26872961688786745;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.8191538865212351;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.08414621371775866;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.3939153435640037;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.6369813871569932;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.6136131545063108;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.6999920653179288;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.3896001430694014;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.8754110017325729;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.1370840452145785;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.2961679920554161;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.38375804806128144;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.715122134424746;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.7973380719777197;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.4799649615306407;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.18176022078841925;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.4273876971565187;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.08181101526133716;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.8840251658111811;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.8880967104341835;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.4550635681953281;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.19086582283489406;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.487590805394575;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.5620037256740034;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.11104548280127347;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.39912753365933895;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.5333587499335408;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.38595716282725334;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.14443270885385573;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.36080445582047105;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.3382673452142626;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.7017256682738662;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.23480247263796628;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.12920210091397166;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.40586358215659857;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.3017668481916189;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.4572270419448614;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.7823312054388225;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.3773353532887995;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.41115822084248066;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.6029719540383667;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.32980074221268296;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.2571989595890045;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.6027828175574541;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.7122674696147442;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.6142805467825383;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.8537523585837334;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.37089327769353986;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.595780017785728;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.827280608471483;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.0811774164903909;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.0763197666965425;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.33476092712953687;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.7676900550723076;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.14148141210898757;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.16853397875092924;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.07087686448358;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.7185959289781749;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.13939654896967113;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.5910868847277015;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.9809234726708382;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.6215613489039242;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.5421392321586609;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.8761847962159663;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.5235393710900098;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.5579524857457727;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.9583101330790669;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.7676682726014405;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.40988598158583045;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.3339115793351084;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.5464418577030301;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.3258992026094347;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.6208743343595415;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.9639922650530934;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.6813912994693965;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.2582632463891059;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.18003064929507673;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.6362333844881505;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.6408396805636585;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.42661206354387105;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.6657921329606324;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.16900748340412974;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.494357445044443;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.8163064676336944;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.9528574319556355;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.09695471473969519;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.77515929332003;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.14023690135218203;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.612582050729543;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.8590360200032592;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.39531545573845506;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.5396747356280684;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.6417575078085065;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.8028406349476427;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.30341728241182864;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.9133530685212463;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.12493173475377262;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.08242035447619855;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.8249557020608336;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.5877869229298085;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.5538777820765972;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.2580058532766998;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.6953648508060724;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.23837590659968555;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.6936093720141798;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.8066055350936949;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.8812265740707517;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.8617715360596776;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.39822305948473513;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.6195089481770992;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.7589209566358477;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.571004222612828;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.21108347875997424;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.5898878748994321;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.9603758731391281;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.6445460605900735;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.7725534522905946;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.6327506303787231;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.6762399531435221;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.21900713117793202;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.6533432588912547;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.8588571192231029;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.5346024192404002;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.6875710287131369;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.7447750573046505;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.22260928712785244;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.016923858085647225;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.8478836354333907;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.872140186605975;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.5484256779309362;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.9075778159312904;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.27815990685485303;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.8601017449982464;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.05122279142960906;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.8401246864814311;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.23690731963142753;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.9637012199964374;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.5579022176098078;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.771663106745109;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.5600146518554538;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.4649743512272835;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.9133560231421143;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.447429922176525;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.7352008034940809;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.16829115198925138;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.7276184493675828;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.7078123744577169;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.5655621546320617;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.12201051623560488;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.6289597018621862;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.1778178175445646;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.8168803220614791;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.838843880686909;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.8070287145674229;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.36340522300451994;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.28133281972259283;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.22766780434176326;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.3796474034897983;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.49709766265004873;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.06011519720777869;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.33302437770180404;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.6989636782091111;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.409363254904747;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.8535764038097113;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.3822158360853791;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.016402935842052102;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.12545679812319577;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.1529710520990193;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.29569006618112326;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.8433946885634214;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.39183730469085276;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.7403207435272634;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.14572790334932506;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.7627061370294541;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.844091220991686;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.07102581183426082;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.09432524209842086;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.9042705732863396;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.5341535068582743;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.7360934959724545;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.0816069410648197;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.7149563503917307;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.3725610477849841;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.6310485182330012;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.4403363682795316;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.15282389405183494;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.7585584283806384;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.3882063301280141;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.9644757753703743;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.6206352247390896;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.2823646853212267;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.9560315404087305;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.010382727487012744;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.6804059613496065;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.07002941984683275;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.29389731399714947;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.21996925142593682;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.4341499018482864;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.11231275368481874;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.5850803502835333;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.056012467946857214;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.6030170999001712;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.25984175340272486;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.8514760381076485;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.5610096626915038;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.902126228203997;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.3919716964010149;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.38070682575926185;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.5973655842244625;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.586315197404474;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.7306731282733381;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.4649475356563926;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.9021631735377014;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.9420670189429075;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.27765757287852466;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.2331730113364756;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.18561442848294973;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.6809155121445656;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.6701714973896742;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.5784388619940728;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.17295866296626627;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.9800109521020204;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.412233198992908;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.9163320572115481;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.5689030685462058;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.20395634835585952;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.7895043932367116;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.1923325730022043;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.4811056577600539;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.5772240492515266;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.4697714338544756;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.7322660647332668;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.7556324303150177;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.8014888307079673;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.5089104743674397;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.6456600755918771;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.10866355849429965;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.19240623037330806;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.13908142945729196;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.815503696212545;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.982805869076401;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.10153745301067829;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.029847372556105256;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.04519994533620775;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.3026329220738262;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.9009598628617823;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.09827573294751346;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.19382351939566433;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.46760220383293927;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.6678252778947353;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.46258664852939546;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.6557394361589104;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.8642816019710153;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.23979368805885315;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.019978906959295273;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.3659910727292299;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.48078042222186923;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.8115500137209892;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.4403248094022274;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.6807918285485357;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.25122147612273693;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.8535623801872134;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.3783215656876564;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.6393304995726794;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.0045256291050463915;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.21797697711735964;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.166228472488001;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.09349144506268203;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.15040649217553437;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.2172924659680575;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.5086969686672091;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.8451400657650083;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.2891604744363576;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.469428131589666;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.9118771192152053;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.9147581802681088;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.5030009557958692;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.09893399151042104;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.5074482737109065;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.49903589487075806;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.7526972962077707;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.39890616736374795;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.4054784330073744;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.1502168863080442;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.9018735769204795;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.14725457364693284;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.5605874354951084;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.5415429123677313;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.37521712575107813;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.45845315302722156;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.9843790002632886;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.606750761391595;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.7060031334403902;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.23608802119269967;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.7895152459386736;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.7804512470029294;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.579175449674949;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.512642428977415;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.7642393482383341;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.9978934205137193;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.9446445773355663;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.5975277519319206;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.9947393070906401;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.32193065294995904;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.5404259592760354;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.4798601425718516;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.7842174547258765;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.23774699913337827;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.0518524635117501;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.6802051144186407;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.869019788922742;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.05661245691590011;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.6941393907181919;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.6326202596537769;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.40580304618924856;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.5295429029501975;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.7222748468630016;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.9514244073070586;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.8690678395796567;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.504515897249803;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.9154612091369927;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.9561899872496724;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.8880628917831928;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.7139359333086759;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.5783416323829442;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.9082719790749252;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.8664415783714503;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.27487004175782204;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.21335212606936693;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.32186823384836316;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.9374210443347692;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.1439312850125134;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.10237505100667477;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.05712488922290504;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.9996787586715072;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.4092764025554061;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.6032248244155198;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.365450686076656;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.027872818987816572;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.1591491608414799;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.11286969715729356;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.49746425240300596;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.8143712533637881;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.035788829205557704;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.5065391005482525;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.6513996936846524;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.19703012751415372;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.8217435751575977;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.1286046435125172;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.81361149600707;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.8770796586759388;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.8610839264001697;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.14842491946183145;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.14854502794332802;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.013319506542757154;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.5872044512070715;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.8179607861675322;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.9478654791601002;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.5774747752584517;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.3331029617693275;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.5233815519604832;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.5963779839221388;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.35283859726041555;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.41867967788130045;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.9318444973323494;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.6516746606212109;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.6037102350965142;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.6536422707140446;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.43387779174372554;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.8501293321605772;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.391830169595778;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.40369965322315693;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.7634544628672302;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.230823710327968;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.046128576155751944;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.9444625223986804;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.14175839093513787;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.6740995575673878;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.7516344001051039;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.4590470886323601;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.814654253423214;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.3210028666071594;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.24322098027914762;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.9009798737242818;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.2657193122431636;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.12624162971042097;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.49609706457704306;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.4877377087250352;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.9662453630007803;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.08180408598855138;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.37768553756177425;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.629430339904502;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.9752918346785009;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.6848196079954505;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.7838581842370331;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.7776869884692132;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.050731722731143236;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.9669520060997456;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.5808190382085741;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.9326842126902193;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.567514416296035;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.43286293535493314;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.947278247680515;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.14024421013891697;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.45438690250739455;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.22950605303049088;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.044837131863459945;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.43724666233174503;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.5337255538906902;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.9500579489395022;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.11160647892393172;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.9771071220748127;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.16978350025601685;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.1253349359612912;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.47743328590877354;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.10984564805403352;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.8296471319627017;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.6937531132716686;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.49937575310468674;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.3711458274628967;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.19835863122716546;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.6549947801977396;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.975054754409939;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.48510511312633753;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.19026466784998775;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.83746093721129;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.6196058737114072;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.3776630356442183;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.8720433753915131;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.8144766655750573;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.9080383370164782;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.863801560131833;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.6569478726014495;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.22203815449029207;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.6176446680910885;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.5401815001387149;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.01740994513966143;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.9901874796487391;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.7728263938333839;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.09940353618003428;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.7035591416060925;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.09698752639815211;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.3140207352116704;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.1424232756253332;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.5859221944119781;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.5221579130738974;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.6711012872401625;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.8447254684288055;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.666442392161116;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.7195766810327768;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.3071988399606198;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.5003107062075287;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.4196664576884359;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.9670472573488951;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.19431824353523552;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.19962639431469142;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.44280118891038;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.9705052329227328;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.8165615571197122;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.6787206730805337;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.2663959392812103;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.01562567357905209;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.13581287395209074;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.8825838756747544;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.7125282052438706;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.824834527913481;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.19380107591859996;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.1655124477110803;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.3833281628321856;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.09316728031262755;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.14588472549803555;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.20334408525377512;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.40432059578597546;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.9870592229999602;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.11292575928382576;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.9174664835445583;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.6639716939534992;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.9397716806270182;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.5027796076610684;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.9785444582812488;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.1626098589040339;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.3553563847672194;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.9456279829610139;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.2523003560490906;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.6368777595926076;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.3574792721774429;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.06448703329078853;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.6171516780741513;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.6258302088826895;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.04246303392574191;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.4486667765304446;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.6754559727851301;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.7365221136715263;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.33514024573378265;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.5299547270406038;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.7466536359861493;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.15753642283380032;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.6224297191947699;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.8261617466341704;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.4338897664565593;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.45826417626813054;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.6589962239377201;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.9196811520960182;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.5033693490549922;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.9533389522694051;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.32848587608896196;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.7844442885834724;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.808471194235608;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.9258553138934076;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.688485995400697;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.18673468381166458;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.6607428900897503;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.09762420295737684;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.3611324222292751;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.3574196903500706;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.10713423229753971;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.7746634182985872;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.1772612186614424;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.27892913157120347;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.2931400644592941;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.8404956564772874;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.1099287464749068;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.02568882331252098;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.4344209737610072;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.9990001884289086;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.43744907528162;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.08905776939354837;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.9212545847985893;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.7975308368913829;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.014497076626867056;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.9514390712138265;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.8148338934406638;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.07432097429409623;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.21784661896526814;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.5516546133439988;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.39748665038496256;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.1179250453133136;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.9990459319669753;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.810791986528784;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.5726786775048822;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.7166352025233209;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.5753108956851065;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.3592227741610259;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.7854165828321129;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.10146306757815182;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.3604758335277438;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.8918738448992372;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.18110332102514803;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.6476659739855677;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.11881542252376676;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.48489877535030246;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.21760356426239014;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.8719386484008282;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.5222690114751458;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.17077589966356754;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.7947021436411887;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.12892728275619447;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.8894507456570864;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.8181676561944187;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.6470163268968463;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.08345047989860177;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.10262811300344765;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.8680826830677688;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.8194507856387645;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.39178436785005033;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.024650010745972395;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.30438568792305887;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.8249305910430849;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.30006389576010406;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.04622653382830322;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.032491105841472745;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.8588161945808679;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.1928670050110668;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.179942206479609;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.6220985644031316;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.3358594016171992;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.5564172528684139;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.3827476112637669;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.5097847699653357;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.8035591274965554;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.2032638571690768;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.61919418675825;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.34808584302663803;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.5346303868573159;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.9290240313857794;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.9793875725008547;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.9903264748863876;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.724577346816659;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.4430331860203296;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.7687454374972731;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.8332746815867722;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.6722560659982264;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.7357374280691147;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.5866823235992342;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.4172937897965312;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.2440957052167505;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.15032453672029078;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.7180918988306075;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.20454061636701226;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.2804526290856302;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.2601668331772089;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.3463390714023262;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.6333630210720003;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.21349905128590763;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.5168337803333998;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.7038127463310957;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.9830161975696683;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.33867686963640153;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.20896691898815334;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.6987240242306143;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.3895717808045447;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.16730095515958965;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.11902625183574855;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.033426818205043674;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.4435279837343842;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.03425141656771302;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.48242353508248925;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.1636456293053925;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.6581197518389672;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.9026920590549707;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.25577728473581374;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.45158680342137814;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.4253936253953725;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.5739797030109912;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.49509203527122736;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.602366921491921;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.285361084388569;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.2805259448941797;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.5285861468873918;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.6431172587908804;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.991549153579399;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.7421761529985815;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.5228626292664558;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.1602644973900169;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.5181990938726813;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.4498760076239705;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.5005951027851552;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.6972641840111464;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.7260006854776293;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.4003401880618185;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.7016271676402539;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.11558990692719817;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.5186846810393035;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.5846343084704131;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.03872774285264313;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.48177860816940665;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.8599281394854188;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.3084334952291101;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.6370389047078788;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.9307404512073845;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.7303325631655753;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.16676191170699894;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.11776019143871963;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.5808473788201809;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.3461393716279417;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.7964149080216885;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.3571412027813494;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.6482337375637144;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.6126685622148216;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.9135902205016464;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.593965127132833;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.8100203468929976;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.9171253663953394;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.03563480614684522;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.520831200061366;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.6452409788034856;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.41063148993998766;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.3760751511435956;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.4682197826914489;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.04999636020511389;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.6620271832216531;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.16415316867642105;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.23125158343464136;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.0372058532666415;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.934229789301753;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.4336747375782579;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.6765178022906184;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.19145750906318426;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.33870095387101173;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.10639848443679512;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.21906496584415436;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.8417120107915252;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.2053547145333141;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.5495761523488909;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.3034986872226;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.5488289780914783;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.6014384315349162;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.8719128284137696;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.22146524349227548;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.5704236847814173;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.9422941852826625;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.2648474373854697;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.07054948271252215;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.3716182317584753;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.40461022639647126;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.40006989566609263;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.07612618315033615;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.6072588788811117;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.7350868484936655;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.24004066409543157;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.26734971813857555;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.4950646637007594;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.24260286916978657;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.9978826825972646;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.4256700682453811;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.7683840873651206;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.23500693053938448;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.6500863512046635;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.6281487515661865;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.8244102604221553;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.23358562914654613;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.1869141231290996;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.12029622681438923;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.08231322164647281;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.5482571930624545;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.9884255477227271;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.20912237698212266;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.4097654486540705;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.9329069731757045;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.2769792943727225;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.8800651282072067;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.6319167565088719;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.7958790108095855;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.6975499901454896;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.4061983530409634;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.8675455937627703;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.8998629713896662;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.9517165350262076;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.4682759998831898;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.5885644969530404;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.054570163832977414;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.9483433389104903;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.6990226423367858;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.3059465568512678;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.4180120099335909;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.0013508812990039587;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.03939293557778001;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.7430325672030449;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.9023249228484929;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.6591434848960489;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.20903046964667737;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.5932133018504828;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.053087338572368026;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.8212365943472832;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.5095415906980634;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.06592084746807814;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.8223292545881122;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.9905188714619726;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.7357192973140627;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.2667162702418864;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.310923041542992;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.25078026694245636;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.49084988608956337;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.2635702604893595;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.6047854139469564;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.8222578435670584;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.24448291235603392;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.9811496436595917;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.4318996600341052;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.30330579867586493;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.34243196970783174;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.33015028946101665;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.42897203378379345;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.22999294009059668;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.17966763372533023;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.7065441124141216;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.16124789486639202;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.4141575647518039;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.4867992892395705;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.4309914391487837;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.5866990415379405;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.699848665855825;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.20196474995464087;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.9624195257201791;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.3109875353984535;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.9343390453141183;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.45332808583043516;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.9944553272798657;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.9080585348419845;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.7354725140612572;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.17430134606547654;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.27372830058448017;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.7434115805663168;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.6938154865056276;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.024219823768362403;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.7995700808241963;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.0031564603559672832;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.038920917781069875;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.1640093291644007;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.8854147654492408;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.3110551026184112;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.9576637803111225;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.5889454202260822;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.09064334048889577;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.12487163487821817;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.2514949054457247;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.24642158742062747;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.26194248674437404;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.5737591376528144;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.38900034013204277;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.29032784956507385;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.6436449110042304;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.39664546423591673;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.15679399785585701;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.6869636811316013;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.49949035490863025;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.6926761292852461;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.989364197710529;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.6962116847280413;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.4187261452898383;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.6019886340945959;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.7605352750979364;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.28667715191841125;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.04730269708670676;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.46376569103449583;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.6362165354657918;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.41967399790883064;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.8020794701296836;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.6551020545884967;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.04581531975418329;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.6956869419664145;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.23079125653021038;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.751851886510849;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.2733192094601691;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.7103668532799929;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.8787394522223622;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.7410757404286414;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.18598113884218037;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.4294788450933993;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.28177626756951213;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.30886910296976566;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.8413138054311275;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.29329576063901186;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.8028793297708035;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.4862482405733317;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.6998075786978006;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.42897093505598605;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.3943406429607421;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.7941117349546403;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.2307767274323851;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.7197499603498727;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.5327882133424282;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.30405662790872157;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.5569998193532228;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.5438497213181108;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.8950606640428305;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.2181225053500384;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.16778948018327355;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.16168117569759488;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.3759287428110838;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.7409108700230718;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.2332714085932821;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.98548229993321;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.7778969462960958;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.6378431275952607;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.20595659408718348;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.18569818791002035;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.7582558006979525;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.1054641583468765;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.9589986242353916;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.2835114407353103;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.1858085603453219;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.9151262936647981;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.017545956186950207;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.2424882862251252;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.5869590980000794;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.40723050222732127;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.2624266224447638;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.2878612098284066;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.07679632399231195;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.08772358763962984;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.41373483766801655;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.6144151780754328;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.5883526168763638;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.6513942624442279;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.8405417557805777;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.7387539425399154;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.520608649821952;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.728827754734084;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.47937332931905985;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.6438907040283084;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.03367095976136625;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.43700913432985544;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.854278240352869;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.39543155510909855;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.8575755909550935;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.625278654973954;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.44784032367169857;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.024034338304772973;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.48581961262971163;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.018870636587962508;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.5339964388404042;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.8622565022669733;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.40703594451770186;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.041631947038695216;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.8104526801034808;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.7662921252194792;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.19076004717499018;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.011595182353630662;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.7692978337872773;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.23263190011493862;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.6064287216868252;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.9102936992421746;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.08432040084153414;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.06468284828588367;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.5842202610801905;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.02796013792976737;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.4741796413436532;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.7251332791056484;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.22647702298127115;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.3257751844357699;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.9379114350304008;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.14487227937206626;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.20773054216988385;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.8027353405486792;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.4161697681993246;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.3452547802589834;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.829252134077251;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.3318450879305601;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.9763494867365807;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.6768429994117469;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.8036761009134352;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.11153394030407071;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.8803401947952807;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.5815628222189844;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.27543334709480405;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.7871740227565169;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.16236023837700486;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.6193587612360716;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.5228435231838375;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.0009602496866136789;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.5375417917966843;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.6575889226514846;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.21510448143817484;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.48479078779928386;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.18994545144960284;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.6450885371305048;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.6803391093853861;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.07880036882124841;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.548601892311126;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.24816895532421768;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.3534405427053571;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.6847003884613514;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.003495939774438739;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.5241059449035674;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.727758354973048;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.07521402952261269;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.3820551042445004;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.8809828509110957;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.37139900331385434;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.9953521320130676;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.7321589177008718;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.1518863462843001;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.38725057360716164;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.10050878208130598;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.19587977207265794;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.9832926758099347;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.9851153146009892;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.7401563574094325;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.021106928819790483;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.8496317022945732;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.22175757330842316;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.46847376856021583;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.26197306509129703;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.531643271446228;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.3096943835262209;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.1356923831626773;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.6387639588210732;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.0846403802279383;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.5295117385685444;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.5422320936340839;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.9287220407277346;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.8846061758231372;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.5382570819929242;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.23463657428510487;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.2561479334253818;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.5025278448592871;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.4590340608265251;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.11016147374175489;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.9663781896233559;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.17664065957069397;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.9868233401793987;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.0857329296413809;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.5650783991441131;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.44480289425700903;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.4440787397325039;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.1565402562264353;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.5493605195078999;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.5699995851609856;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.5514613662380725;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.6768621515948325;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.923126827692613;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.3347290598321706;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.9689474548213184;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.7392197195440531;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.6834910546895117;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.26193500496447086;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.17988369753584266;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.9710442321375012;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.16563903470523655;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.45536333485506475;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.940492611611262;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.4148865018505603;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.04282239335589111;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.08407148928381503;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.28681539790704846;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.5470549648161978;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.3185337632894516;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.30366595019586384;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.3183025068137795;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.9129407636355609;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.10677124815993011;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.08626209991052747;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.6508998898789287;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.34437621640972793;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.06417551240883768;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.3783370153978467;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.04440145706757903;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.21014660503715277;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.7129303296096623;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.035905542550608516;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.1183059262111783;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.68885871139355;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.9487166197504848;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.6316544660367072;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.3197789154946804;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.11705391434952617;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.35636924928985536;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.04324187431484461;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.49337793281301856;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.37546516163274646;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.5164000317454338;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.7086745039559901;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.9784103455021977;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.4304357939399779;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.6934580497909337;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.7710922597907484;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.5111472655553371;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.7478043192531914;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.4822636586613953;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.38158940942958;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.4320511305704713;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.5050622019916773;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.061152279144153;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.45423401636071503;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.31676628277637064;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.302126795751974;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.901740990113467;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.5391756594181061;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.10371291660703719;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.3499876856803894;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.1936113703995943;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.2167597645893693;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.2460524970665574;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.4703533153515309;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.966647015651688;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.8530261756386608;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.09776194207370281;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.9542382440995425;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.3491130901966244;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.8177014673128724;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.07893203967250884;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.8096689104568213;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.1577701848000288;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.11072527640499175;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.19285916513763368;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.3462940384633839;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.6557569210417569;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.4308639974333346;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.33748608361929655;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.5271786611992866;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.32690824614837766;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.48731121933087707;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.4887140041682869;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.20738425734452903;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.03347492264583707;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.18929613986983895;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.8023618925362825;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.5202087890356779;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.9123667881358415;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.5050257497932762;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.9851720598526299;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.13299803365953267;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.647197812795639;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.5047941009979695;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.27667916379868984;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.6518370416015387;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.1301261205226183;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.6326055251993239;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.7036452733445913;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.7756643581669778;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.4824269199743867;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.3807352262083441;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.8680084205698222;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.7990353575441986;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.5155441390816122;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.7712388383224607;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.17377067380584776;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.7986017889343202;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.09988306020386517;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.5382116253022105;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.4686176695395261;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.05208002729341388;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.7713198871351779;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.08860513055697083;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.9154607844538987;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.06809147028252482;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.3059185571037233;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.5705701466649771;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.782279159873724;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.5858735654037446;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.8701103480998427;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.010234449990093708;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.7408911806996912;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.19192116963677108;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.59666748624295;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.17375040636397898;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.9804227855056524;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.13627409050241113;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.3317561838775873;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.8252416120376438;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.9922700310125947;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.02397425612434745;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.2610621093772352;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.7942243814468384;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.8648870163597167;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.8125404505990446;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.6185394956264645;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.26108983741141856;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.8783775558695197;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.7382220649160445;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.7574066061060876;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.5641836700960994;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.7396885498892516;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.6279678093269467;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.981961572309956;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.420827355934307;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.08147439104504883;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.7292595698963851;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.2747823803219944;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.5640303888358176;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.8602623746264726;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.972256168955937;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.5012514968402684;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.7394281818997115;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.6551451676059514;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.2812327314168215;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.809674484655261;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.8789783725515008;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.7478388140443712;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.887695224257186;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.7228377400897443;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.5007881531491876;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.09028951521031559;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.45204478851519525;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.43957421253435314;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.43183265603147447;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.04839787818491459;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.3915672122966498;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.16783318831585348;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.6395743265748024;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.12533426145091653;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.767472640844062;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.9143805876374245;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.6752466245088726;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.05299286055378616;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.734287764178589;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.7916624182835221;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.9833118172828108;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.8933835877105594;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.9406412774696946;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.07595196319743991;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.717868035659194;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.8298269873484969;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.8385688487906009;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.5618389134760946;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.9531904195901006;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.025601952569559216;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.16682229842990637;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.8012591691222042;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.9762334108818322;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.8875046900939196;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.18893490359187126;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.7631984411273152;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.9822487796191126;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.316704684169963;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.002361962106078863;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.49488569935783744;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.20812657941132784;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.3722772067412734;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.267712322762236;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.8223844084423035;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.4691009568050504;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.24317849753424525;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.9185971657279879;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.29548078565858305;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.44077261816710234;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.09175343229435384;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.17378465156070888;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.7537108417600393;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.16953481384553015;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.9699893423821777;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.3223697307985276;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.826655343407765;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.09373766928911209;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.9059712868183851;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.05601924262009561;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.5073048030026257;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.4339754858519882;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.9855905035510659;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.24835266615264118;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.20528880204074085;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.9076346012298018;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.577910459600389;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.9885192902293056;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.9364697227720171;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.8573927050456405;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.2364014049526304;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.8683956374879926;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.4802225180901587;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.44056067732162774;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.031194797484204173;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.75354925962165;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.33614210202358663;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.10369985247962177;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.13766030757687986;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.7294804118573666;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.9215694579761475;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.49562535318545997;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.07061140052974224;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.7034781852271408;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.8645574771799147;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.5484750911127776;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.9157239880878478;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.23055521491914988;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.38929803227074444;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.47189439949579537;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.958043965511024;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.17928798403590918;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.673444218467921;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.3285583583638072;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.31847801664844155;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.9182669834699482;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.9790143356658518;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.8144054487347603;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.6785244988277555;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.2181462428998202;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.3240037390496582;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.16654859972186387;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.5750623494386673;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.9365774018224329;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.6260344032198191;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.4031170669477433;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.7189067944418639;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.1389177767559886;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.01661081239581108;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.729496399173513;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.07792395912110806;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.1564246250782162;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.8362982347607613;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.8282895442098379;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.8182255830615759;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.5859559797681868;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.9145924795884639;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.26139413961209357;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.11577835353091359;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.4076538938097656;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.7443248925264925;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.4281124551780522;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.8502005985938013;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.49428525217808783;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.009604888502508402;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.1519098407588899;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.41784533206373453;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.28076125029474497;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.020469258306548;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.0033576765563338995;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.5923012716230005;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.0473825188819319;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.7461636122316122;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.2651332123205066;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.6191944973543286;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.8520106559153646;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.0685574128292501;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.8710239296779037;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.19348965142853558;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.1330294052604586;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.15509148058481514;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.535666290204972;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.4716627418529242;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.5239829928614199;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.358791247010231;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.08896905765868723;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.39160954277031124;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.8809559748042375;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.7339596562087536;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.3202828804496676;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.25884356163442135;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.8686489067040384;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.47921553417108953;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.9322458722162992;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.23590117879211903;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.9494565355125815;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.2919684781227261;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.35324897011741996;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.6349116284400225;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.3567601339891553;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.5189215664286166;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.6862711205612868;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.3072054923977703;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.7302082106471062;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.8213953750673681;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.4727798458188772;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.32422619801945984;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.31451912969350815;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.8115545946639031;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.058314788388088346;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.5122640251647681;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.7236117189750075;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.32641927734948695;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.02129657892510295;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.06552296201698482;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.1459311917424202;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.5127237301785499;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.7397923842072487;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.36054212832823396;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.14607339398935437;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.5505002397112548;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.5949252406135201;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.8658161137718707;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.9493074326310307;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.9072526169475168;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.4441457202192396;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.7794730511959642;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.7748935520648956;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.9286511682439595;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.581395523622632;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.29648020723834634;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.21965924161486328;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.3228151386138052;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.39094387041404843;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.990781509783119;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.06332505703903735;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.5744023725856096;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.35146058863028884;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.8568166233599186;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.7455220727715641;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.2345169393811375;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.7519570386502892;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.901046201819554;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.7388161355629563;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.1735457784961909;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.4189853162970394;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.6063192607834935;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.5524415280669928;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.1801790038589388;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.7474363935180008;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.623128630919382;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.5406148049514741;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.21597350877709687;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.1745996461249888;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.2634334701579064;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.6292268484830856;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.9080820344388485;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.8086127056740224;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.9643424972891808;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.08983585936948657;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.04055764153599739;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.32992367539554834;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.8041615262627602;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.052645167568698525;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.869556488469243;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.4730174446012825;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.37040305021218956;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.9029664415866137;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.2362380267586559;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.561083932640031;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.44587837741710246;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.3338016443885863;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.23440205049701035;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.6950672063976526;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.1312446561641991;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.6456803097389638;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.01570450351573527;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.00945878610946238;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.6354236488696188;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.3021659245714545;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.05333314323797822;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.4506213313434273;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.6062640829477459;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.021154483314603567;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.4039693863596767;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.6569448565132916;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.9494567746296525;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.33778639836236835;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.5460871041286737;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.04267404251731932;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.7109448544215411;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.7879647058434784;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.8786235698498785;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.7766348691657186;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.6103835632093251;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.8041934047359973;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.15989750786684453;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.5946348155848682;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.6118173364084214;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.895855040056631;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.348536599194631;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.9443701710551977;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.011192550882697105;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.030881761806085706;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.676551571348682;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.10879090917296708;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.2611635716166347;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.04863236355595291;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.15498032863251865;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.12220462691038847;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.8776679926086217;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.23491182154975832;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.4891271856613457;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.48280247766524553;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.26037921220995486;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.9965712486300617;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.8996974690817297;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.8758049141615629;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.31975849671289325;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.7012346982955933;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.682013998972252;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.7232951943296939;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.1729267267510295;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.2160346817690879;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.02471770509146154;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.20674943062476814;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.24023403436876833;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.866972295800224;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.674744461895898;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.5137852183543146;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.8703161287121475;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.896703346632421;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.15219977498054504;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.04570604022592306;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.9101310321129858;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.5225994701031595;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.7150408250745386;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.2653295898344368;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.5026423886884004;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.8502577128820121;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.4064119658432901;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.2751801812555641;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.44234535517171025;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.13539312477223575;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.7869726915378124;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.8153068150859326;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.8979401241522282;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.04226064891554415;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.22974246204830706;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.944599979557097;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.4649831927381456;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.9085270673967898;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.7343004064168781;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.6980056848842651;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.9112408827058971;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.24724458856508136;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.8306800466962159;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.7052708356641233;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.15573451993986964;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.5085195573046803;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.5691645033657551;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.6697342155966908;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.9308072901330888;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.4767028377391398;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.40124300587922335;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.2650589041877538;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.3725344066042453;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.5449359484482557;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.682170974323526;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.09510944900102913;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.011612127535045147;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.7034687104169279;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.38227811455726624;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.9590813165996224;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.8550432324409485;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.9436009251512587;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.31847441755235195;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.7369327433407307;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.5385062757413834;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.6782268083188683;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.18618853553198278;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.8343266388401389;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.1149423848837614;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.6038257202599198;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.6312381888274103;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.9007691536098719;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.5291800268460065;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.20726854191161692;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.5109202596358955;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.5092115818988532;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.8683003121986985;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.45805665641091764;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.9126145474147052;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.871038019657135;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.7179002668708563;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.7849287856370211;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.39192782109603286;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.7879421594552696;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.6238603424280882;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.5895701828412712;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.44070150959305465;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.3013686565682292;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.6198861037846655;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.3737539437133819;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.4774850127287209;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.7554991936776787;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.31860591075383127;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.753036558162421;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.3245651018805802;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.9107111878693104;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.647274675546214;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.609310386935249;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.667423777282238;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.08191710035316646;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.20572998630814254;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.0035438858903944492;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.5523477529641241;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.8712284418288618;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.5661030921619385;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.6207018210552633;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.03318250738084316;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.07045662496238947;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.6480927676893771;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.12986904103308916;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.9955532429739833;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.0810935974586755;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.2764232868794352;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.33354797842912376;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.4496618357952684;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.031207666965201497;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.9865953994449228;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.20336457062512636;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.5462010931223631;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.8068008094560355;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.648557678097859;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.33949277037754655;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.8232811188790947;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.4835254035424441;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.49348454480059445;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.15740396385081112;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.6537950832862407;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.1610212333034724;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.576625305460766;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.15524660213850439;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.6153329673688859;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.3304302420001477;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.4830045271664858;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.3462741116527468;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.12168362573720515;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.00016241520643234253;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.28002061741426587;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.5458337967284024;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.29339800402522087;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.47424366511404514;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.9503019624389708;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.4116314647253603;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.9797015408985317;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.8834373184945434;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.12225678307004273;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.9980778181925416;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.6248970027081668;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.1509521461557597;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.13477188511751592;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.25771328597329557;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.52265096292831;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.28818030282855034;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.4857843518257141;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.20870143524371088;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.3097921200096607;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.880495194112882;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.627058656187728;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.19886554242111742;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.44649437023326755;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.4808594782371074;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.1603204575367272;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.2860260736197233;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.8942494296934456;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.6171421345788985;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.5559440341312438;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.2984663066454232;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.5442112286109477;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.6250638412311673;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.29123409814201295;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.46413903101347387;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.40214867098256946;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.0338234871160239;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.5257901947479695;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.6840157804545015;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.8126858349423856;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.06817485671490431;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.20710747875273228;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.5297868482302874;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.9668912647757679;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.27431936492212117;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.1023048700299114;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.17931750952266157;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.10104182898066938;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.5593197913840413;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.8252001311630011;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.5180732631124556;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.18148483522236347;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.35656893183477223;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.7545905273873359;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.6984735724981874;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.1506560395937413;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.652193441754207;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.03589613223448396;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.19411844899877906;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.4105432808864862;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.5013887421227992;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.19114558375440538;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.3128205386456102;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.29346215818077326;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.7199011892080307;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.35866904677823186;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.26305220020003617;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.6604951955378056;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.05520017957314849;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.4855363625101745;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.5908711026422679;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.9843083226587623;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.717827325919643;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.6301519894041121;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.7655416990164667;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.19059685873799026;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.15150345233269036;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.7913821735419333;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.825453007593751;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.03536263830028474;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.07720831246115267;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.3449647256638855;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.09031002665869892;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.404841982293874;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.802967774681747;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.21350228157825768;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.651042889803648;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.9620906070340425;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.9710917912889272;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.6053918618708849;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.39887684397399426;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.5635077801998705;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.658034096704796;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.576100041391328;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.9172928407788277;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.5897513418458402;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.29506422858685255;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.8455884275026619;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.5979511404875666;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.6547440304420888;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.29271612130105495;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.6724752373993397;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.2455809402745217;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.06130284466780722;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.12063802592456341;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.4524332096334547;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.5284009273163974;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.2900994236115366;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.9422138438094407;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.9292496975976974;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.7507424666546285;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.8901225433219224;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.34213664708659053;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.8966110486071557;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.08838596870191395;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.07864642748609185;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.8635693967808038;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.6012927747797221;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.2655874649062753;
                        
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
        