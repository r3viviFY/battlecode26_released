
        package thread_4;
        import thread_4.*;
        import battlecode.common.*;
        public class RobotPlayer{
            // Static variable definitions
            static int moveCount = 8;static int turnCount = 0;static RobotController rc = null;static RobotInfo[] enemyRobots = new RobotInfo[8];static int enemyRobotsLength = 0;static RobotInfo[] allRobots = new RobotInfo[8];static int allRobotsLength = 0;static RobotInfo[] ratKings = new RobotInfo[8];static int ratKingsLength = 0;static MapInfo[] passableLocations = new MapInfo[8];static int passableLocationsLength = 0;static MapInfo[] visibleCheeseLocations = new MapInfo[8];static int visibleCheeseLocationsLength = 0;static MapInfo[] visibleDirtLocations = new MapInfo[8];static int visibleDirtLocationsLength = 0;static MapInfo[] visiblePassableLocations = new MapInfo[8];static int visiblePassableLocationsLength = 0;static double[] mapEncoding = new double[81];static double[] robotEncoding = new double[20];static float squeak = 0f;static int kingIndex = -1;static int lastRobotPassSize = 0;static int lastCheeseValue = GameConstants.INITIAL_TEAM_CHEESE;static enum ratKingStates {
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
                        return 0.14150549820624292;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.5006193702574819;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.4898223914206028;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.582004840252921;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.9425411417614669;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.874366280855611;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.7137671508826315;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.2999180380720645;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.17311277147382498;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.4013485328759998;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.9074345894623548;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.3258452534209937;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.7554905305150896;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.9992795067373663;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.1809361285995692;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.9808098808862269;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.5992823538836092;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.6086813472211361;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.5060997293330729;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.12665204633958638;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.7228848114609718;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.5728852532338351;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.5027135140262544;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.935616894159466;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.7902324378956109;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.5803349362686276;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.5704213920980692;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.3556178421713412;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.596934218890965;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.32752437656745315;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.5644845764618367;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.2391382458154112;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.20787726319395006;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.9531454928219318;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.30361804412677884;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.8296998559962958;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.1014725067652762;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.937830057926476;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.14645524392835796;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.9206228309776634;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.626578678842634;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.46202674647793174;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.09139180323109031;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.37784336088225245;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.13273191405460238;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.7080502435564995;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.302341973176226;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.5168719538487494;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.1299804882146418;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.909358800156042;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.7356171177234501;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.02899322286248207;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.3828690880909562;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.7923209767322987;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.814554394222796;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.45317523390986025;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.06972005846910179;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.9208183551672846;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.3124754256568849;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.05500826775096357;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.5773344940971583;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.7460160637274384;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.9914661315269768;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.03987386985681951;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.9711392989847809;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.42767822789028287;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.7340912516228855;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.6414111030753702;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.6947429461870342;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.09784664353355765;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.7051731932442635;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.9160960372537374;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.5792341288179159;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.6410964115057141;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.7150008627213538;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.28190419473685324;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.44027739111334085;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.006162075791507959;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.9218121396843344;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.2861614194698632;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.7844548090361059;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.46410825522616506;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.7305006531532854;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.2959416143130511;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.8545238703954965;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.6760147456079721;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.3037360021844506;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.5261554375756532;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.9341661175712943;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.4034476086962968;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.8673045667819679;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.8435603650286794;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.9665786609984934;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.8499152869917452;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.015315780183300376;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.5984605585690588;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.46374233323149383;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.2645352492108941;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.22309237672016025;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.834320368943736;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.18040446820668876;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.6537743231747299;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.754276140127331;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.4683744045905769;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.34461356420069933;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.6975598325952888;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.43761721439659595;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.14478793600574136;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.33805437106639147;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.8267965379636735;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.507594803115353;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.453376024030149;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.38244492490775883;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.6568948375061154;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.7390330808702856;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.978470686590299;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.8379756105132401;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.9858872322365642;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.45995248877443373;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.9967076249886304;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.8037639099638909;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.8977800116408616;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.16446898179128766;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.5332327126525342;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.8755991910584271;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.5260694683529437;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.026874452829360962;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.8995722674299031;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.7267441819421947;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.15077229752205312;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.5584035436622798;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.2718325946480036;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.49378568725660443;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.2712360315490514;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.2941623907536268;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.13324671215377748;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.6014483142644167;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.6336341658607125;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.12067679152823985;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.16461124713532627;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.2196604460477829;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.22173082176595926;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.800061164656654;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.47509639454074204;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.10201070760376751;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.0560944639146328;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.08224079362116754;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.2505018312949687;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.9942006273195148;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.4598706876859069;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.21991730714216828;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.7541638382244855;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.6313157000113279;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.22442179475910962;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.9376856973394752;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.08306748047471046;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.797961987555027;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.5152590204961598;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.6708599235862494;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.5232988211791962;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.37547819083556533;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.05306915333494544;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.8662486069370061;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.6118626510724425;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.2935094272252172;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.3383653361815959;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.09212919510900974;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.4730795305222273;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.15246869530528784;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.9410150093026459;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.2740543137770146;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.7984211870934814;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.9009471053723246;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.6062551809009165;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.7211633957922459;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.7382969844620675;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.9849090012721717;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.4185373322106898;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.687763960333541;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.2994841078761965;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.9990480307023972;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.5634500994347036;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.9189465616364032;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.9596107944380492;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.7181677964981645;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.6305206739343703;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.9588066535070539;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.10344451339915395;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.028272640891373158;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.9269066792912781;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.8638261542655528;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.7318183821626008;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.8144624084234238;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.885513856774196;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.5523038769606501;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.8511219217907637;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.797165367519483;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.3446341708768159;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.40124813839793205;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.7675621218513697;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.239717036485672;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.6382518524769694;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.25444805761799216;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.36725914431735873;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.16076177777722478;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.5956782961729914;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.19141142047010362;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.5876002481672913;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.6556137399747968;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.8523587577510625;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.6181195885874331;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.1614250005222857;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.4787130325566977;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.5763690511230379;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.0024566147476434708;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.26095667271874845;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.7183406050316989;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.8918662033975124;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.4218916823156178;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.22108470392413437;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.0597555018030107;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.8388231943827122;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.20040011499077082;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.3248597562778741;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.9997536595910788;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.7242927900515497;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.094761879183352;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.9256287659518421;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.240514149190858;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.79985611140728;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.03824416478164494;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.11947863060049713;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.7789251310750842;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.4412904800847173;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.8165028060320765;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.3194662011228502;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.5198525215964764;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.382135376567021;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.16992171807214618;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.9263908120337874;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.18642628146335483;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.9092978751286864;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.7079003115650266;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.06283812993206084;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.32446643128059804;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.029657454462721944;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.25386949931271374;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.1781670288182795;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.015447287354618311;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.6429502109531313;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.11274516652338207;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.3297551067080349;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.4195004999637604;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.20872087171301246;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.1768799729179591;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.8257754412479699;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.6099584689363837;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.6809858141932636;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.0018527470529079437;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.7437406601384282;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.42812918638810515;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.7668286855332553;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.3543049958534539;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.7937725479714572;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.3828998780809343;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.7607491307426244;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.02284787385724485;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.5166837733704597;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.08749123709276319;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.3262606388889253;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.3188790259882808;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.3503929392900318;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.988971380982548;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.6057842378504574;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.6564967471640557;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.060435394290834665;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.25393634010106325;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.008595556020736694;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.6756953750737011;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.26500332332216203;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.65666140941903;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.11512758838944137;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.29356809332966805;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.01886201952584088;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.13263380737043917;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.5238081172574311;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.25336122792214155;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.39351457986049354;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.953231766121462;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.5455889729782939;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.2673785472288728;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.9229010310955346;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.7789849711116403;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.5802229568362236;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.3798802455421537;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.43745596846565604;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.4244468610268086;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.46748905372805893;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.7866116284858435;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.09136828524060547;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.6595987407490611;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.5423610026482493;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.17484387662261724;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.16615731618367136;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.47179402597248554;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.24851156189106405;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.18431859440170228;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.8375259500462562;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.27456570882350206;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.7981911888346076;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.73286890424788;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.9955702738370746;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.055643084459006786;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.005004240898415446;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.04731223871931434;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.46322740497998893;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.5510609813500196;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.01271591056138277;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.517846388509497;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.3125424631871283;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.2782833569217473;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.07188234874047339;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.3218899676576257;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.7351277291309088;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.42280893702991307;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.426326303742826;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.7837314975913614;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.679468187969178;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.5477973483502865;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.5528934469912201;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.08739353995770216;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.3802744394633919;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.728921506088227;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.18242320069111884;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.016730197938159108;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.041167066898196936;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.2514317349996418;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.9241535700857639;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.23561014491133392;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.07513096509501338;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.3819909712765366;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.2319088028743863;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.7704522151034325;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.18778971396386623;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.8237951539922506;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.25665887049399316;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.3571977529209107;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.6268638598266989;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.8139147525653243;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.27379337255842984;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.33223249088041484;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.8251111838035285;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.4542097526136786;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.42724425066262484;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.07234023255296052;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.2443517993669957;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.0329187388997525;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.637512806802988;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.5433516032062471;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.8739775731228292;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.32969963969662786;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.5194647803436965;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.35770494770258665;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.5118950747419149;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.8739136278163642;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.20017631072551012;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.6366790258325636;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.7025027335621417;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.057092336006462574;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.91988032637164;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.08834695094265044;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.6452821071725339;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.4939308757893741;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.08786094980314374;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.4551885963883251;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.11750915739685297;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.5086962580680847;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.5798449374269694;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.00011732708662748337;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.2964978541713208;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.05679872375912964;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.2563821782823652;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.3053544743452221;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.9045627135783434;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.13449216866865754;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.5038853429723531;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.6000018452759832;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.4982926482334733;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.43157923012040555;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.4631816865876317;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.8247072640806437;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.9447689270600677;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.9870047674048692;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.6841599084436893;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.4496472319588065;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.5192497950047255;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.8418389481958002;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.7648642451968044;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.09408754552714527;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.3718802200164646;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.9073142656125128;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.07383529376238585;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.1845023196656257;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.15249448246322572;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.10867086984217167;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.3601356241852045;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.39856849727220833;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.7472709647845477;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.6561144397128373;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.2692061539273709;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.8034255460370332;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.34979123366065323;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.9245309703983366;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.18284459714777768;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.15683509409427643;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.5539008069317788;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.7733213750179857;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.10669635701924562;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.1715889482293278;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.9279807812999934;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.913601228967309;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.7393351073842496;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.9922984796576202;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.26912646857090294;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.28143613738939166;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.32647661305963993;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.10767176933586597;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.6611262396909297;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.1708993185311556;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.529859722359106;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.30979158473201096;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.21117874677293003;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.932856977917254;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.9872471033595502;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.7602130440063775;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.6825252980925143;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.16632712492719293;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.30917189782485366;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.968846186529845;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.9942630049772561;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.34991867328062654;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.4958285747561604;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.38048334675841033;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.21632825280539691;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.8654663336928934;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.2073455334175378;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.7467064934317023;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.6425066695082933;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.566961006494239;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.02777419565245509;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.8920000828802586;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.7008437761105597;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.06704903091304004;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.8980579948984087;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.47025579726323485;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.6845550059806556;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.6554596011992544;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.9018487106077373;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.27132819732651114;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.6248975419439375;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.2747143213637173;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.648712104652077;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.9096627256367356;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.6301575512625277;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.7838940811343491;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.6975030764006078;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.22055175574496388;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.040852344362065196;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.2317988423164934;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.6200508309993893;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.9103752272203565;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.6424695625901222;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.8956850923132151;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.11986198648810387;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.6601797712501138;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.4994731948245317;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.7329821155872196;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.9814192010089755;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.9232357414439321;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.7100627066101879;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.576299900887534;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.8443352000322193;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.7897255497518927;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.1758483094163239;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.029868567828089;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.964312685886398;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.512261351570487;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.4185004567261785;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.709091919939965;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.5996316438540816;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.6706002606078982;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.3459163010120392;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.0201105575542897;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.6060165711678565;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.47551557375118136;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.6176127917133272;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.3481271250639111;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.1054794976953417;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.5501925749704242;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.75068468763493;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.8047239866573364;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.7229520732071251;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.7375006503425539;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.44780515343882143;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.27802350581623614;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.4691530140116811;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.6899240892380476;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.8420952099841088;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.4083031387999654;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.557632603449747;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.7085847030393779;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.46423246804624796;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.3950879564508796;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.14775052177719772;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.4425936338957399;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.4492643103003502;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.8064644965343177;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.9285548874177039;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.26447909395210445;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.45419081184081733;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.877299927175045;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.19028526241891086;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.12907485314644873;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.2561538899317384;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.9115877773147076;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.03140265238471329;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.6146075769793242;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.037140258587896824;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.6985087932553142;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.07714969920925796;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.5112496556248516;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.2970114927738905;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.5295071506407112;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.9187680361792445;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.2631749864667654;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.89259665296413;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.6038372688926756;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.477385459234938;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.9270923407748342;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.8187209826428443;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.11764250881969929;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.40614880924113095;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.9876107275485992;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.6539151044562459;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.13298251456581056;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.013362093828618526;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.5531918399501592;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.24118331214413047;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.9259173439349979;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.1950685866177082;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.6344754248857498;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.8745632972568274;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.9690580707974732;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.47383406735025346;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.22108065383508801;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.8476853789761662;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.49706166237592697;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.6390826851129532;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.9680747166275978;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.650591752724722;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.37270079040899873;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.4655391115229577;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.07989779440686107;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.76311393850483;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.3025466448161751;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.8482708358205855;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.48808413930237293;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.27553585823625326;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.29193077329546213;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.30321414885111153;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.29471028014086187;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.6491589650977403;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.039136695908382535;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.5164428595453501;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.2329540690407157;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.6483307518064976;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.45297909365035594;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.2228749340865761;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.11081011220812798;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.34872222295962274;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.9713392911944538;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.2773286825977266;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.4541814799886197;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.5276963931974024;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.012778347358107567;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.4046893357299268;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.20700997114181519;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.4342198255471885;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.4123868145979941;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.07365028630010784;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.9237124612554908;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.4298376718070358;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.011272043222561479;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.1397146328818053;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.24166539846919477;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.5551378410309553;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.49815681972540915;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.7192627110052854;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.900751706911251;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.28785817022435367;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.14263578038662672;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.4553180381190032;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.01432273699901998;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.7461031675338745;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.3726753909140825;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.19855256844311953;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.4501022913027555;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.8172739038709551;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.05931984540075064;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.30223574093542993;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.047411267179995775;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.8035297305323184;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.5500132688321173;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.6411169182974845;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.05290635395795107;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.7517784864176065;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.7145313965156674;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.812588476575911;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.8546281366143376;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.2677712307777256;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.46689256420359015;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.828630173811689;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.32089875009842217;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.310456644045189;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.30281390994787216;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.10746795707382262;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.18523773225024343;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.2732123686000705;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.4692377911414951;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.584882551105693;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.8644726371858269;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.6871937231626362;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.06375671294517815;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.8574235425330698;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.6253708505537361;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.9534792311023921;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.28680274449288845;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.77131876652129;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.8951096243690699;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.028581384103745222;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.09762379084713757;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.8416965375654399;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.5083907868247479;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.5550475630443543;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.7995299161411822;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.8020888241007924;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.7592732640914619;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.8270083626266569;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.9960177345201373;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.6845308218616992;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.8430408746935427;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.823684137314558;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.044646764639765024;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.38359979912638664;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.8256216216832399;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.3718001323286444;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.5648562542628497;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.25460119685158134;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.21586838155053556;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.902982312021777;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.6472598246764392;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.9370868552941829;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.7566754538565874;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.9166342355310917;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.1696368178818375;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.9911932435352355;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.3460893377196044;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.20754035469144583;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.8901972195599228;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.14723177230916917;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.062059930292889476;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.8654492802452296;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.5395794792566448;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.47417550603859127;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.24868075852282345;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.6245742326136678;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.31767875887453556;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.21796545526012778;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.32764728157781065;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.9608761500567198;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.08305068640038371;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.26487233908846974;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.7823586303275079;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.504651956493035;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.27255536313168705;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.7114886334165931;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.2814591589849442;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.7003649156540632;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.5435916620772332;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.7441397747024894;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.9863214972428977;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.7776046392973512;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.8024834080133587;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.8373733416665345;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.8214245231356472;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.6815544941928238;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.56409852206707;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.5864687513094395;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.09548545279540122;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.7477764231152833;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.6931602112017572;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.15292087150737643;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.18075725669041276;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.7927786118816584;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.6052659989800304;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.39728996832855046;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.42454212880693376;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.8562238528393209;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.8244910351932049;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.22848397074267268;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.11598994093947113;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.15716038481332362;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.061258329544216394;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.7667883425019681;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.17031599231995642;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.004324497189372778;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.8552863919176161;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.21925692120566964;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.5988062510732561;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.054146218579262495;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.4179303920827806;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.3999776968266815;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.6409951322712004;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.9074249644763768;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.5761254192329943;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.009830158203840256;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.6127947571221739;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.3513958815019578;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.05045295646414161;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.43682210287079215;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.3017664875369519;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.6569635330233723;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.23197532002814114;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.45242294226773083;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.44949679262936115;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.8557050544768572;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.3694442149717361;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.12215624214150012;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.25731561868451536;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.16783032868988812;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.039854611502960324;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.08662195899523795;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.8938355739228427;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.622014821274206;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.5249112714082003;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.6443233385216445;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.2584245309699327;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.43760335468687117;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.27711322344839573;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.06036502728238702;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.8208267004229128;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.35716720949858427;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.38341894652694464;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.11843582103028893;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.9472641183529049;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.2230183680076152;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.5217043873853981;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.24928359780460596;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.01354942680336535;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.5707247923128307;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.3089973621536046;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.5349505550693721;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.23606139374896884;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.8302263817749918;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.3834161695558578;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.1560084766242653;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.9656138552818447;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.4321960578672588;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.03203419619239867;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.4710202265996486;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.7780280811712146;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.5778812915086746;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.8552703848108649;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.571157775586471;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.7230032465886325;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.8563865453470498;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.4162375698797405;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.7319656796753407;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.8076466107740998;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.8753641548100859;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.8924286153633147;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.0009246100671589375;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.5178776946850121;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.19319162471219897;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.4426287233363837;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.0768788461573422;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.6302326812874526;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.3797064844984561;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.07394258049316704;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.9664124280679971;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.9761983167845756;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.7431294049602002;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.6994278102647513;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.4924457282759249;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.06147078750655055;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.48124345601536334;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.6878547451924533;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.024732569931074977;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.2904180388431996;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.5721715381368995;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.9164986538235098;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.9921550340950489;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.8952731504105031;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.4170876881107688;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.6262567138765007;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.8782050972804427;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.13438509940169752;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.5815565963275731;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.7427441470790654;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.7722304605413228;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.537049745908007;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.16653033741749823;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.02545186853967607;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.3124649771489203;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.46499958308413625;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.6991347649600357;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.5958818728104234;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.9326291314791888;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.9376907253172249;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.19349748990498483;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.8777059486601502;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.5092306286096573;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.6272833475377411;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.0904252314940095;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.08774012583307922;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.09575325599871576;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.33071420551277697;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.44924533693119884;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.45268774405121803;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.4015100954566151;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.2467178418301046;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.39532752544619143;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.7240162095986307;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.04341779928654432;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.5601489872206002;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.4245076198130846;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.9729884308762848;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.6601603429298848;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.20156382978893816;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.26708820019848645;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.3695270561147481;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.46160329203121364;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.9107018623035401;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.3873099589254707;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.7426788758020848;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.17670326307415962;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.17892315215431154;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.11788725410588086;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.40089838998392224;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.4365646590013057;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.12022753083147109;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.358230073004961;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.678030600072816;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.9708612021058798;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.9392956516239792;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.23851388087496161;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.1294690149370581;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.6515472035389394;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.3555691968649626;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.8286805548705161;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.5695061867590994;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.6213175358716398;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.7712914068251848;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.164037513313815;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.67572374898009;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.3104106558021158;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.8349307652097195;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.9941516125109047;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.7695945503655821;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.6299417943228036;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.716259429231286;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.5991783814970404;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.4177653023507446;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.8027485550846905;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.04610213590785861;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.16780790244229138;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.371311450144276;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.9292752249166369;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.7482063351199031;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.7476839914452285;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.27180058835074306;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.03439446282573044;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.9776457075495273;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.5565653692465276;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.12505378597415984;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.6517477771267295;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.2178476140834391;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.7073335375171155;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.18473026622086763;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.45615218696184456;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.5846488149836659;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.5015421251300722;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.690885083284229;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.3168885135091841;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.7907367656007409;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.6341215008869767;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.42531325784511864;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.06451675691641867;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.28829828975722194;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.1417572374921292;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.1345739928074181;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.03673276863992214;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.544324851129204;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.9484969840850681;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.8451313856057823;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.3393331430852413;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.41586380940862;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.2248548825737089;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.9187604351900518;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.23776686377823353;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.3445264482870698;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.8326826142147183;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.1429892003070563;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.8715058341622353;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.6233651235233992;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.12093306519091129;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.40114656928926706;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.6960991837549955;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.21209554350934923;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.3628902730997652;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.8141059351619333;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.15418840991333127;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.7111820192076266;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.4403964737430215;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.509129096288234;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.16377442074008286;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.6473165957722813;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.3860591989941895;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.5015634377487004;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.9018957330845296;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.21868823212571442;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.057548304786905646;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.12951594265177846;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.7184659233316779;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.11277261865325272;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.43945561768487096;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.4503121585585177;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.5725671369582415;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.5349500353913754;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.8369251363910735;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.7860875399783254;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.7912803224753588;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.026056618662551045;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.74787452747114;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.1647654224652797;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.2757970958482474;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.4225418730638921;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.7479704692959785;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.9768667849712074;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.6641727543901652;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.8528459675144404;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.550590367987752;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.603623639093712;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.6977806438226253;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.3117738722357899;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.03094148077070713;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.49619083921425045;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.47948378580622375;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.8868356959428638;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.23247812036424875;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.9898065077140927;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.6797585894819349;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.3380043723154813;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.4153607399202883;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.35094782686792314;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.39781938632950187;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.7760751720052212;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.8222949178889394;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.7914415958803147;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.4057755742687732;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.7889468690846115;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.9526860162150115;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.00904077966697514;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.004552107769995928;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.25129585596732795;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.6621802162844688;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.018819127464666963;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.09553674422204494;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.7555197267793119;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.8352063603233546;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.3961419891566038;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.08745554438792169;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.299417708767578;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.9287743838503957;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.042030447628349066;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.6971498799975961;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.9940140778198838;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.11440070974640548;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.16254139505326748;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.22936574812047184;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.6112027207855135;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.19090932374820113;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.8544887257739902;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.9786384194158018;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.29806567868217826;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.36571812396869063;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.8744967393577099;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.19047363358549774;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.8375543728470802;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.4208457365166396;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.25624426756985486;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.4747192398644984;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.5781997933518142;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.6332240006886423;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.17812929372303188;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.6306392333935946;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.03005966590717435;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.45810181158594787;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.33140612370334566;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.9808236833196133;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.7211898141540587;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.2637610165402293;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.7063502394594252;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.9072750676423311;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.44995732023380697;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.4646173466462642;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.8580001008231193;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.6079212380573153;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.18583006924018264;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.5671027172356844;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.9422357007861137;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.2985295671969652;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.2511511854827404;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.4448275628965348;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.8481992022134364;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.9871149403043091;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.12126396875828505;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.08743478916585445;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.8035763737279922;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.615952369524166;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.14142347476445138;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.51182393101044;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.05350006767548621;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.6477669382002205;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.4735898224171251;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.9089710465632379;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.7922780790831894;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.15918583027087152;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.17537953006103635;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.055718942545354366;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.31764435302466154;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.2734540272504091;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.22059754678048193;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.6906371098011732;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.5021375059150159;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.38872372079640627;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.19677730463445187;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.047568662790581584;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.26903480594046414;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.11848779092542827;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.7152641012798995;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.8494448438286781;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.7571402855683118;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.4840509323403239;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.3993448137771338;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.6153058873023838;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.759376049041748;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.8150207665748894;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.6577953658998013;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.3598241002764553;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.7141462732106447;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.10955343255773187;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.8483260963112116;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.9212865668814629;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.3685107210185379;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.820686025545001;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.5628591834101826;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.6920902761630714;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.5892665369901806;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.9632696395274252;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.19446310331113636;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.5978734300006181;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.34326862799935043;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.6666083973832428;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.09600061527453363;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.6375451581552625;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.012695452431216836;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.3790221044328064;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.7041343213059008;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.20733360783196986;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.9509646934457123;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.9822153239510953;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.6880707151722163;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.9410716460552067;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.2811821100767702;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.494680711068213;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.15060747554525733;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.24820977309718728;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.31859791628085077;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.761548247653991;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.570486874319613;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.566485010785982;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.0772679871879518;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.8659875199664384;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.7131198234856129;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.445335570955649;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.18270500074140728;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.3109576147980988;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.1579981790855527;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.13004006049595773;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.05819366336800158;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.9425336639396846;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.35189601848833263;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.7627487115096301;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.30369038693606853;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.6163802600931376;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.07737879664637148;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.9944853368215263;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.17360513261519372;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.7186507191509008;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.8496948042884469;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.4077678108587861;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.057146806037053466;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.5041901688091457;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.6718920848798007;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.3880607085302472;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.5115281927864999;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.6494242816697806;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.017636140808463097;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.09975281660445035;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.24290058435872197;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.1433882296551019;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.3053714244160801;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.8057540007866919;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.11380941444076598;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.9145896330010146;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.5623022466897964;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.6758212009444833;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.5425323504023254;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.4207921188790351;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.8618761736433953;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.8012131394352764;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.005351595114916563;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.7557903279084712;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.4152946942485869;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.7272550372872502;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.9484429487492889;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.8459687507711351;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.549173193750903;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.23503940110094845;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.7827942417934537;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.2241576120723039;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.8277867217548192;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.5378331814426929;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.564745893701911;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.5966367186047137;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.25113526033237576;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.7831013600807637;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.6724064345471561;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.9427316647488624;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.7772580839227885;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.6679388480260968;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.6982133598066866;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.825574689777568;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.6594552351161838;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.8246757974848151;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.15066134347580373;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.14446890028193593;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.05751605820842087;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.2222304716706276;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.018620128044858575;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.058933159336447716;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.7724306003656238;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.04636716214008629;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.16690158424898982;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.5584657487925142;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.26436478924006224;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.8806079952046275;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.48930946947075427;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.34916330641135573;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.6487477493938059;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.3599121500737965;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.6552037119399756;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.7500714268535376;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.4548942977562547;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.47279675118625164;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.5008395973127335;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.7416106688324362;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.5584353464655578;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.38793636206537485;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.528829354327172;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.7723931432701647;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.7858311592135578;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.17383639072068036;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.9448262250516564;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.8938955322373658;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.7287808102555573;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.44661776232533157;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.007799589075148106;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.4954699657391757;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.41595040168613195;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.8139685015194118;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.5698386474978179;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.257517128251493;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.39157601445913315;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.8750853464007378;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.49347544205375016;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.8683350430801511;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.3869077160488814;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.12250397284515202;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.7133634826168418;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.2724445129279047;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.41307360609062016;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.07216856209561229;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.3251231105532497;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.8952188366092741;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.9373260214924812;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.5600473824888468;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.701377079822123;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.3652036124840379;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.8788134730421007;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.9094557345379144;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.5307250933256;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.6409819056279957;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.4993920982815325;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.9016070351935923;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.29173003137111664;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.22889643418602645;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.9987446432933211;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.5329016286414117;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.6900796103291214;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.8363221450708807;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.0020696569699794054;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.9579854141920805;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.1585803646594286;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.5247300486080348;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.9701507189311087;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.08880728762596846;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.9875391230452806;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.6968017581384629;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.7391381899360567;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.8824901632033288;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.8070477698929608;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.9221541623119265;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.6064396323636174;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.37614876101724803;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.3399285487830639;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.7366283356677741;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.6501829503104091;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.2599077795166522;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.4286129395477474;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.562773474957794;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.21477036317810416;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.2916698104236275;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.4016147966030985;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.8326662518084049;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.1753439453896135;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.7250223415903747;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.7488370428327471;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.9009881503880024;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.06809015898033977;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.211760911392048;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.2012395686469972;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.6731194262392819;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.8827527486719191;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.20290015381760895;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.592538716737181;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.48701577773317695;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.235852935584262;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.1426037661731243;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.9873330399859697;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.38612987450324;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.11435528402216733;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.9836326087825;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.32319967937655747;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.2824340567458421;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.23767177248373628;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.9502707188948989;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.15852016606368124;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.7903844767715782;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.2852972517721355;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.6320647469256073;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.10283557465299964;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.8225917085073888;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.5081863673403859;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.773954437347129;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.7686499916017056;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.7957476815208793;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.39015728794038296;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.8265295701567084;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.8540286282077432;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.706443035043776;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.2849230132997036;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.1388117871247232;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.3193097689654678;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.4759701786097139;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.6715881277341396;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.6811928367242217;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.30680315173231065;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.8048752467148006;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.6754608887713403;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.6744785334449261;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.32495585177093744;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.9821237463038415;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.9302509485278279;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.43816975271329284;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.16110845166258514;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.3089149931911379;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.1991951467934996;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.42181407986208797;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.8939965346362442;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.7659124673809856;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.08116962434723973;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.30227443506009877;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.5696378792636096;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.0038866635877639055;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.6448117957916111;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.6394917296711355;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.09645390487276018;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.7638220586813986;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.2250213308725506;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.8843767419457436;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.38718122290447354;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.07958908355794847;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.41823094920255244;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.14839284564368427;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.05340381013229489;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.1522403748240322;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.191723091294989;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.5278824677225202;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.4740161618683487;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.5725698263850063;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.18241946818307042;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.23378037591464818;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.11570961470715702;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.8435565368272364;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.6998964583035558;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.1439186178613454;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.0059327674098312855;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.13219045847654343;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.7218503635376692;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.7828102435451001;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.15013415808789432;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.6211565232370049;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.7080874717794359;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.3872917126864195;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.47721751080825925;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.9181206992361695;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.4455323836300522;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.3614913511555642;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.25303463404998183;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.37348276749253273;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.6432777417358011;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.6711834964808077;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.5421106312423944;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.949620958417654;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.8894076254218817;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.5227530349511653;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.9929170275572687;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.3180790292099118;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.10247109341435134;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.10206400137394667;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.17573930672369897;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.9393263002857566;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.42208886169828475;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.40901093930006027;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.1158548363018781;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.7602579025551677;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.9496268311049789;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.26573533238843083;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.1301903238054365;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.6481941400561482;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.9830029825679958;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.7582168693188578;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.38276196946389973;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.7243930515833199;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.3248763931915164;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.3271471515763551;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.1728791599161923;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.2920297922100872;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.816045266808942;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.9789850090164691;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.23427632474340498;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.47216897504404187;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.11814587633125484;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.4218558582942933;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.8089357099961489;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.6031087513547391;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.3597307892050594;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.3557779458351433;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.7172731866594404;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.95859136688523;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.9125181348063052;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.31994621152989566;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.3398010223172605;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.5963526931591332;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.7558362018316984;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.15811793017201126;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.20888121519237757;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.2059950758703053;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.7750686074141413;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.6495499587617815;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.4146852013655007;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.39316334505565464;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.4194180150516331;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.1106135812588036;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.43320309976115823;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.8357586739584804;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.5003150573465973;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.4414384120609611;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.39651567162945867;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.9922950544860214;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.033811070024967194;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.9739594431594014;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.539495897712186;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.37878586584702134;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.7585435768123716;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.9616671062540263;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.3195136955473572;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.6570313076954335;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.5140802157111466;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.5010102379601449;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.6610905015841126;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.3900956194847822;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.10733868950046599;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.5429516348522156;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.15897387196309865;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.9222972779534757;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.9955136885400862;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.593031556578353;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.7775927004404366;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.2635990164708346;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.1971102913375944;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.37983706477098167;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.5376170543022454;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.13371023093350232;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.12990511511452496;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.4412435076665133;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.10507886507548392;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.5946248611435294;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.3853025424759835;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.08888457785360515;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.4146985032130033;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.44655273924581707;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.6882860304322094;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.4038663157261908;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.7109296349808574;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.6090883468277752;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.8666680597234517;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.2905615805648267;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.08237805147655308;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.298638149863109;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.7196558541618288;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.09357089060358703;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.3995893751271069;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.02581493416801095;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.600073900539428;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.10453318478539586;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.45244095590896904;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.019547811709344387;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.4610406730789691;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.003554676426574588;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.3160250324290246;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.8973338943906128;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.44929297221824527;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.002222625771537423;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.18257394572719932;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.20054708421230316;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.16336774616502225;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.8053997254464775;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.521535484585911;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.2641138907056302;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.23949783202260733;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.7173297703266144;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.049440323607996106;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.7918813254218549;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.32859704666770995;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.31892750202678144;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.27701394725590944;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.4653031909838319;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.7347963608335704;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.7905928164254874;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.28499786532483995;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.3765607711393386;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.9099636429455131;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.7469706598203629;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.25800058571621776;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.8523333880584687;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.42345980228856206;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.9683660289738327;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.5526565306354314;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.21760479104705155;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.43248357344418764;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.5736430089455098;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.6878127448726445;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.8344090953469276;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.8957374563906342;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.02211953653022647;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.15230720513500273;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.970263916766271;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.9764797780662775;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.05745686520822346;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.7174555179663002;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.36274901195429265;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.40425150957889855;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.9516403283923864;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.5574650277849287;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.42251817183569074;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.529808733612299;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.5323484283871949;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.2948594766203314;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.03834809176623821;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.29251388274133205;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.34590058750472963;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.9700110026169568;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.9236080208793283;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.31113550905138254;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.12268258142285049;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.7112766073551029;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.2691655410453677;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.663898189784959;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.07962420652620494;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.8476961175911129;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.4714994460809976;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.026650579180568457;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.5063122434075922;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.10382724599912763;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.7142127759288996;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.3630196386948228;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.47179009579122066;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.22449191519990563;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.11886566155590117;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.19047653512097895;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.43570461426861584;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.8921199352480471;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.9398385034874082;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.9818329680711031;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.9940761779434979;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.7547652781940997;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.3019199452828616;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.6526306704618037;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.39459593244828284;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.21593869058415294;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.2136820675805211;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.13115337816998363;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.20055434084497392;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.4341549405362457;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.41974645876325667;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.7336987231392413;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.8938003666698933;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.9780274897348136;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.6787125230766833;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.29064084962010384;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.556158306542784;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.07653865707106888;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.47184524429030716;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.6705110468901694;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.10445093433372676;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.7919016738887876;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.32981086103245616;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.3118091248907149;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.8054124591872096;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.5814191913232207;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.33632249291986227;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.9200092046521604;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.33399159414693713;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.6571272134315223;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.8057464479934424;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.8375151751097292;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.19353932118974626;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.30425791605375707;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.5460566321853548;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.4727051069494337;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.6678042362909764;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.25885805720463395;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.49152387119829655;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.2861597391311079;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.7138566186185926;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.04624563059769571;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.16419664351269603;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.004374033771455288;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.27686781785450876;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.9304597212467343;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.17367803817614913;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.9294064480345696;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.9471352780237794;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.7464753156527877;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.2998491171747446;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.45633926591835916;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.19912832346744835;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.4132989817298949;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.2499552967492491;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.390806240728125;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.8263750446494669;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.9560949029400945;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.720305162249133;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.5841183084994555;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.7086201577913016;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.404898612992838;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.4013079290743917;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.2639674576930702;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.21007197769358754;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.5113138819579035;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.10189093486405909;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.2781884823925793;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.602843752829358;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.588181214639917;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.659099186770618;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.5628249600995332;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.10516529926098883;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.16284986143000424;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.8100646447855979;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.6934517887420952;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.45333865843713284;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.605389028089121;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.5350706407334656;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.8433787731919438;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.529289263067767;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.7358700879849494;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.602004773914814;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.783102247864008;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.8022278239950538;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.5345744728110731;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.6723379150498658;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.6548028718680143;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.3669848623685539;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.44136776705272496;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.6541419033892453;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.5080784859601408;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.031272188760340214;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.2750888930168003;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.7867414357606322;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.9009607825428247;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.573506721528247;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.9834736371412873;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.6018139407970011;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.3801125476602465;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.38626356492750347;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.3407227804418653;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.13635784829966724;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.9084738441742957;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.9606500316876918;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.9991728765890002;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.6530862858053297;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.09847121476195753;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.010298602050170302;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.3377145028207451;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.5980054300744087;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.6381632147822529;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.30849297204986215;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.6256182147189975;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.15511390357278287;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.832432096125558;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.5934976758435369;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.5952866245061159;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.6408973515499383;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.26582122244872153;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.8702861580532044;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.8299076945986599;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.816248033195734;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.5681635534856468;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.39854276762343943;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.2548709660768509;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.537652266677469;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.9762542142998427;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.7718077122699469;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.5096299578435719;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.13909531361423433;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.9577418963890523;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.7600675779394805;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.38267931691370904;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.39328016247600317;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.36702649178914726;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.014132428681477904;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.01867784815840423;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.7785597210749984;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.05115350498817861;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.2874564116355032;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.009037627140060067;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.9911376880481839;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.08635708293877542;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.09482561727054417;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.35555203375406563;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.9743943805806339;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.3712991012725979;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.5481799659319222;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.566753602353856;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.5513114074710757;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.9943132442422211;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.015495174564421177;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.842175787081942;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.7888648337684572;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.5452482076361775;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.17342799273319542;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.16797551815398037;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.29902296140789986;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.44814326823689044;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.3701456703711301;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.2047486559022218;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.15429675416089594;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.9140632206108421;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.26541206636466086;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.15224271453917027;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.6899490875657648;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.6178058285731822;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.3338619605638087;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.7219903720542789;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.6053138831630349;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.8605217321310192;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.9482670400757343;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.7716897442005575;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.6431243061088026;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.8885646858252585;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.945169361308217;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.7380362085532397;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.4147223399486393;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.505069813458249;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.6028483919799328;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.5745432826224715;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.5156581031624228;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.7577929035760462;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.5746464554686099;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.4555867847520858;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.9011870310641825;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.5863819131627679;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.02241033874452114;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.2082050908356905;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.5382853201590478;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.6601549352053553;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.8017768089193851;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.6297509134747088;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.7570664079394192;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.8115503673907369;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.2819781380239874;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.9462924255058169;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.4465515078045428;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.16556607675738633;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.5428555684629828;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.7040838974062353;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.8552749755326658;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.28405905910767615;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.9361858151387423;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.10296127758920193;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.046238793758675456;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.8851968888193369;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.11984358448535204;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.09337376290932298;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.008264293195679784;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.25919147790409625;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.3349853898398578;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.840502695646137;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.7373968330211937;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.27678245888091624;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.23869734886102378;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.9809733550064266;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.9310131696984172;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.5219483545515686;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.7920677594374865;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.850115051260218;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.7848235871642828;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.15134283946827054;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.1992011747788638;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.361303118057549;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.8585796500556171;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.7218251512385905;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.0985499145463109;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.8268837796058506;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.33756806468591094;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.6222763592377305;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.7042821396607906;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.5658431323245168;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.6346861224155873;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.8716025787871331;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.1988431306090206;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.13893907074816525;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.8380202872212976;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.21422987803816795;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.7025775169022381;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.8956045412924141;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.751610437175259;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.36176684754900634;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.2560520723927766;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.1530331603717059;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.7600477053783834;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.9635683102533221;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.26790988980792463;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.922612585593015;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.8139208951033652;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.7426441852003336;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.13416424626484513;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.8711690725758672;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.9843042646534741;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.36300464742816985;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.8858957935590297;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.8312599996570498;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.2905400774907321;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.4307542685419321;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.03649580664932728;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.8231318595353514;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.4315683247987181;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.09846743219532073;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.9559902283363044;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.5527827464975417;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.68204868840985;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.1626753390301019;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.1002852595411241;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.37389741837978363;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.788280370645225;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.3899012489710003;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.7311018607579172;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.43368212319910526;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.684115715092048;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.6857141030486673;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.28398820315487683;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.18693139869719744;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.4493879615329206;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.6775098303332925;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.693193876883015;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.8207773305475712;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.7295919074676931;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.8306936998851597;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.2362876411061734;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.3306084854993969;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.07759324926882982;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.5244546292815357;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.1304457646328956;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.9853124893270433;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.22690652799792588;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.5361824270803481;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.7936031410936266;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.9397171507589519;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.08041765377856791;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.8338359710760415;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.5750303091481328;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.48679330316372216;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.4672500458545983;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.9060814755503088;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.6591779512818903;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.14160304656252265;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.15628953091800213;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.45864911493845284;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.8923724547494203;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.4794992490205914;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.828405866632238;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.13383359368890524;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.2902732810471207;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.10266640572808683;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.45512405526824296;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.7453284736257046;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.7488929317332804;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.6451982916332781;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.8463785180356354;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.7154518105089664;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.3093652045354247;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.998304255772382;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.9450678713619709;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.16567952511832118;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.6594509605783969;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.004215895896777511;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.9005293741356581;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.931614474626258;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.6358657579403371;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.08956386707723141;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.5915716972667724;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.9960837073158473;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.5787725213449448;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.9424886668566614;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.8697279051411897;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.938229053048417;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.5329720533918589;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.11082167341373861;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.08890306600369513;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.8818235225044191;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.18281162879429758;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.2658657261636108;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.4839850028511137;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.5246225339360535;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.7540924102067947;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.6967213291209191;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.8803452798165381;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.4446587869897485;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.4561240633483976;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.30151430214755237;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.8810016973875463;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.4702937218826264;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.18501455965451896;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.6549995478708297;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.25784132815897465;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.6537489511538297;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.2425772645510733;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.3886134235654026;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.35469335434027016;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.2310885158367455;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.29695860971696675;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.7531550920102745;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.35288290632888675;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.42369638569653034;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.3429233431816101;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.661614881362766;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.17442615563049912;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.3716455982066691;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.6127310576848686;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.687201723922044;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.11722188536077738;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.05577023490332067;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.6425022773910314;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.8188882553949952;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.6995505876839161;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.004943897482007742;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.6582593116909266;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.43128747353330255;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.19178937119431794;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.4424129549879581;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.9080125342588872;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.9042347983922809;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.924149923492223;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.6177588365972042;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.24534431449137628;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.016403738409280777;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.998430086299777;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.35441439831629395;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.7330863659735769;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.6593159215990454;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.6544477520510554;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.4044094244018197;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.9815647166687995;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.8690459115896374;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.5530479208100587;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.7509745296556503;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.7532297824509442;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.2721805071923882;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.3668674039654434;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.18871079478412867;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.30408071051351726;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.31016372609883547;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.16949503822252154;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.06270891590975225;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.27776776254177094;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.5749093191698194;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.9552377208601683;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.6057710766326636;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.09163170144893229;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.8109573530964553;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.08704419597052038;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.6717420762870461;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.8376928812358528;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.5187110330443829;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.2762588942423463;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.1531928179319948;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.1468941441271454;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.767382332123816;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.06190708884969354;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.876754374941811;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.5761449104174972;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.04573403229005635;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.918793365592137;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.0662196446210146;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.7190273613668978;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.4416285534389317;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.8100739372894168;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.49463687906973064;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.7055347433779389;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.16266510169953108;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.4762897798791528;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.7211186646018177;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.5341407717205584;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.1634750859811902;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.22527938801795244;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.4112353704404086;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.8353433310985565;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.7941283185500652;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.13604667712934315;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.9897870705462992;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.7731484840624034;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.12390816025435925;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.9698912303429097;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.9324681393336505;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.5952361973468214;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.23136090743355453;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.11059849546290934;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.978343975963071;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.2874269001185894;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.31402627495117486;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.9361892621964216;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.07510131923481822;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.42187638278119266;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.5551446152385324;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.8397927929181606;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.1281187783461064;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.36020861845463514;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.41064421692863107;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.5197049477137625;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.8658100580796599;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.8973510118667036;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.7544717411510646;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.7468863190151751;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.5535347177647054;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.59676459338516;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.0815697314683348;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.697957107797265;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.1214853988494724;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.1791930105537176;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.24047451093792915;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.3755698127206415;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.7744357716292143;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.7958834727760404;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.6419848348014057;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.22537435521371663;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.6880364820826799;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.4529913058504462;
                        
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
        