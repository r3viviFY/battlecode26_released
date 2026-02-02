
        package thread_6;
        import thread_6.*;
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
                        return 0.3693356211297214;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.4441660523880273;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.6230979482643306;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.9383596717379987;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.8994064249563962;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.09577397722750902;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.31333097885362804;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.5211437789257616;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.6397514014970511;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.8203171051573008;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.9679292866494507;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.24068406107835472;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.666299685370177;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.023786036297678947;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.7719111146871;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.8482167723122984;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.35525850928388536;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.901990499580279;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.8712218466680497;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.44334436603821814;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.18390040448866785;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.14787545939907432;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.37106189341284335;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.29564082412980497;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.888611909467727;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.7376847837585956;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.07109392108395696;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.10553399310447276;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.8902073591016233;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.05713432305492461;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.4208433299791068;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.5490447396878153;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.7425462913233787;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.10872179944999516;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.03546611056663096;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.7391377731692046;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.8352786179166287;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.05185499112121761;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.5397474099881947;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.42885473347269;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.2037194969598204;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.6077148327603936;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.4063550429418683;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.4257971120532602;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.10668393294326961;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.5713731970172375;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.3428915145341307;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.674847565125674;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.5474982485175133;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.7215344230644405;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.9214649994391948;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.5685726802330464;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.7841110024601221;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.6584757617674768;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.39970801305025816;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.6738189875613898;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.2944650442805141;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.7669243416748941;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.7177523048594594;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.27242558542639017;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.0754588027484715;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.020374730695039034;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.8591649965383112;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.9346014263574034;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.9979056031443179;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.4571681232191622;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.19434863375499845;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.8060512812808156;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.7732015969231725;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.7294351591262966;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.07188078854233027;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.6931671679485589;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.7092148209922016;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.16114674718119204;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.937341584591195;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.4619448056910187;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.5378625376615673;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.34157372754998505;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.5396717456169426;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.27269880333915353;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.14884858136065304;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.5117696197703481;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.2574333914089948;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.3933463576249778;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.5265850573778152;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.32428473187610507;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.947788595687598;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.6557465731166303;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.5384289852809161;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.12312764814123511;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.8019097037613392;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.9329668590798974;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.20255765365436673;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.3160726286005229;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.7035445654764771;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.8004481233656406;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.7509363412391394;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.3018585245590657;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.41433796426281333;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.4716319392900914;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.5460294424556196;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.9277659421786666;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.010741307400166988;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.23047927906736732;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.43221237673424184;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.9742998848669231;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.0007682477589696646;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.6493580921087414;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.7780011885333806;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.8182631756644696;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.9209956484846771;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.5774738444015384;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.1520561990328133;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.7642788060475141;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.2237690498586744;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.4073253667447716;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.3219991789665073;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.4701969267334789;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.8206066903658211;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.15834142523817718;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.4477762326132506;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.289051563013345;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.737872802419588;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.521429588785395;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.10908039612695575;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.7152519265655428;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.9689586013555527;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.9284664448350668;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.13904249016195536;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.1566503024660051;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.7829610754270107;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.09077089140191674;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.9516277841757983;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.945520370034501;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.6223895626608282;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.31673864112235606;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.5481128480751067;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.7264617208857089;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.83301064488478;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.10879763541743159;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.032656473107635975;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.5703541457187384;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.7486380427144468;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.31501843105070293;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.5727238175459206;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.0636681611649692;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.9866639631800354;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.47986282990314066;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.7318768273107708;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.16093715536408126;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.6388846056070179;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.990053285844624;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.9556270241737366;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.005981027614325285;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.7435431212652475;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.711457317462191;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.561081470688805;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.5519007216207683;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.574414012953639;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.9276899837423116;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.47217520023696125;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.5631868597120047;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.19315125094726682;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.9587235779035836;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.6985339536331594;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.0894348609726876;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.8626672006212175;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.36384006263688207;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.46973429387435317;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.2162501399870962;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.48450653720647097;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.9930570649448782;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.26787406066432595;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.2252667471766472;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.6896861349232495;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.06841060356236994;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.3690218790434301;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.8420620583929121;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.7201591413468122;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.41600931575521827;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.34209397668018937;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.04695678222924471;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.8268258427269757;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.060957565903663635;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.7274067911785096;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.36141339549794793;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.15177910402417183;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.9605052382685244;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.12740225484594703;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.14052521670237184;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.2550986185669899;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.7757836866658181;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.5884286419022828;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.3994674317073077;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.5212497478350997;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.14820247003808618;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.5525819107424468;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.45597084844484925;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.8634482999332249;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.653435917571187;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.8908410123549402;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.582110223127529;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.8303399616852403;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.36373083014041185;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.4382827708031982;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.9045346037019044;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.9047864314634353;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.13068801746703684;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.7860915025230497;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.5300125845242292;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.9577136235311627;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.04326850362122059;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.5181878486182541;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.12247933610342443;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.8942737013567239;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.020551837282255292;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.7120068646036088;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.5098254310432822;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.592662358423695;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.7288295770995319;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.669902325142175;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.18626075144857168;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.0008010368328541517;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.7363568511791527;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.08382202894426882;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.6304178719874471;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.7181383131537586;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.5371748553588986;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.5068580908700824;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.34163834620267153;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.7874665178824216;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.9565903053153306;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.6718939992133528;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.3622549599967897;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.9727476502303034;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.8729088921099901;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.09704455197788775;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.6831710753031075;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.5785967342089862;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.24850822985172272;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.39373910054564476;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.5668527150992304;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.7330095781944692;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.16544102947227657;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.23690113332122564;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.6773584140464664;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.6067163224797696;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.07285653124563396;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.12217592564411461;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.8352867218200117;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.5217840825207531;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.9369795615784824;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.7291360995732248;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.7228445936925709;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.9773848727345467;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.6228541492018849;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.6598158671986312;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.4609049139544368;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.6822618355508894;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.6561195144895464;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.1602306542918086;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.5874525939580053;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.48995835497044027;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.13021938456222415;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.7238967288285494;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.9425508833955973;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.32897200086154044;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.8353320120368153;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.9308981401845813;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.47439453983679414;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.08846804569475353;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.871456939028576;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.4644855430815369;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.3273343399632722;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.2230394366197288;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.2193346917629242;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.07146341679617763;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.354917214717716;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.4327769288793206;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.2369529705028981;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.3039014486130327;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.14878968917764723;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.7458864566870034;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.3271767180413008;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.9040660322643816;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.7253337479196489;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.90591986826621;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.982940369984135;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.956472140038386;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.8000566873233765;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.28653196850791574;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.8978874150197953;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.9874539251904935;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.015099523356184363;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.2201934210024774;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.41594148869626224;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.28553259931504726;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.2678929716348648;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.648647946305573;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.9279885801952332;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.9845508767757565;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.7615011283196509;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.712746623205021;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.43369093094952404;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.8304499690420926;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.4198704482987523;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.2249765801243484;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.390249936375767;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.23082417994737625;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.9305298046674579;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.9023735467344522;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.5060094958171248;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.45182213420048356;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.776769811520353;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.20121811795979738;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.35199586441740394;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.15384990046732128;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.2209934601560235;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.6387357567436993;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.6322952893096954;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.7103775341529399;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.5056048054248095;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.9681959829758853;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.05690761632286012;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.5154211849439889;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.6413791321683675;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.20045898109674454;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.3572773344349116;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.43517951224930584;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.036355260759592056;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.4025406166911125;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.4387139219325036;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.37029087520204484;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.6805918070022017;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.37426020624116063;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.8474377072416246;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.1064622460398823;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.49706294597126544;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.5931194780860096;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.6979846719186753;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.45771565893664956;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.7485183239914477;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.5768865528516471;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.5460732756182551;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.543502195738256;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.7400013387668878;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.821081088623032;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.1991753422189504;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.31718265265226364;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.46700678626075387;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.6195027471985668;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.7389291203580797;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.45478797401301563;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.48846497875638306;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.2556248283945024;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.6301116517279297;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.6906322771683335;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.4829415518324822;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.5115921916440129;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.4681345047429204;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.59731828677468;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.14205715944990516;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.8646477041766047;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.8958929830696434;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.3251980731729418;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.2098126201890409;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.030905735678970814;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.5386196230538189;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.6515173024963588;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.8769240835681558;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.9996794734615833;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.5257058797869831;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.5399754950776696;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.6468556257896125;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.7646370641887188;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.2602357631549239;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.8745183548890054;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.5116512230597436;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.7030212441459298;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.5522742562461644;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.012794530019164085;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.2884921233635396;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.6364680270198733;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.08838976314291358;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.055648565758019686;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.8245783664751798;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.2549015711992979;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.8264581358525902;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.3559875499922782;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.3758914228528738;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.9872086360119283;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.5835761500056833;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.8379866902250797;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.5189059805124998;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.46498138876631856;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.3833535376470536;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.9119351997505873;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.13172403327189386;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.6838222376536578;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.6194936044048518;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.12362049450166523;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.6535044205375016;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.16040962212719023;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.8701538280583918;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.6387448881287128;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.7767441750038415;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.838089031400159;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.1406969588715583;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.35192115255631506;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.8677621721290052;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.902821704512462;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.9949187627062201;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.47973464359529316;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.954032939625904;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.2666038549505174;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.08317878912203014;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.4478618470020592;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.8221008004620671;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.16227901354432106;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.5826621779706329;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.7822278889361769;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.11069049569778144;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.5302414933685213;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.5087235232349485;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.020058780908584595;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.5861245018895715;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.5260193145368248;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.8363877777010202;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.42675042268820107;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.3720984635874629;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.5939421122893691;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.015053594717755914;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.37844446301460266;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.9480260573327541;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.2851107972674072;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.5982139185070992;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.6977849823888391;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.8875460135750473;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.9236199595034122;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.9063151590526104;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.28435883368365467;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.718629987211898;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.595449855318293;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.4415954302530736;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.7833527754992247;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.7136349105276167;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.185886446852237;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.2423329094890505;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.38239362090826035;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.8172532219905406;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.6586257598828524;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.3276976488996297;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.767603597138077;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.06908810301683843;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.3622582552488893;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.9939422716852278;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.6487719863653183;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.19303730316460133;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.9331027492880821;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.9946587849408388;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.03876054962165654;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.17913122801110148;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.48196290945634246;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.7002544505521655;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.8416049068327993;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.9675889404024929;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.3518016485031694;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.32341452222317457;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.2637962060980499;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.027338509913533926;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.21638933452777565;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.7174146277830005;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.5687065967358649;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.354813271202147;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.8124752221629024;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.5021181046031415;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.9266148598399013;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.5478690785821527;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.9174600329715759;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.5614058715291321;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.7018005629070103;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.48043718631379306;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.933551378082484;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.9265689146704972;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.5830008469056338;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.2875513678882271;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.8690530708990991;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.8561963245738298;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.34311457397416234;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.05602744081988931;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.6035369792953134;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.326462542405352;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.10690620820969343;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.8582154149189591;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.19078338937833905;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.06280289497226477;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.4074749550782144;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.9379764162003994;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.8196221438702196;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.7382269115187228;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.459246626123786;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.5960733140818775;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.23940060078166425;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.5646224378142506;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.4742600864265114;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.9936420819722116;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.7083160113543272;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.6123484128620476;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.7833668873645365;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.4555088309571147;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.9827583685982972;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.4271553778089583;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.29341339669190347;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.3285006231162697;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.2972095862496644;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.5551390466280282;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.0980467377230525;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.20872162538580596;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.06704581738449633;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.7172574722208083;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.6633402537554502;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.8096250675152987;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.8739017909392715;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.6975255799479783;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.12256572837941349;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.5754129444248974;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.3816135353408754;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.13863730221055448;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.425328450743109;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.7280849735252559;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.908649266930297;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.9539432097226381;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.18753079371526837;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.9752680612728;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.8180054773110896;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.21272468916140497;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.5801398777402937;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.7863951525650918;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.6971412298735231;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.6824295814149082;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.3737020322587341;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.1577178027946502;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.8152781219687313;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.43461196427233517;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.4683361465577036;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.07326453132554889;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.4396875698585063;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.4933777377009392;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.9167763628065586;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.7557077496312559;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.653006677981466;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.2938367130700499;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.5361457937397063;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.8942472618073225;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.6663958372082561;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.4205262712202966;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.020062269177287817;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.1834190485533327;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.12170434417203069;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.17213741457089782;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.07920412439852953;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.2318865682464093;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.29246062552556396;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.6204291901085526;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.8635280639864504;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.5123727258760482;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.9513069097883999;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.58331203693524;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.36836954252794385;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.7430201356764883;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.4138973322696984;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.7047508300747722;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.5610543149523437;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.7916423876304179;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.9873300034087151;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.5274631432257593;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.3516948374453932;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.48937458102591336;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.1255223979242146;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.12181264348328114;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.82743970467709;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.399696750799194;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.5567340576089919;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.6211911763530225;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.7613722893875092;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.02744714915752411;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.37033404246903956;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.8726102481596172;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.09139792039059103;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.22272782493382692;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.7392171216197312;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.45484737982042134;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.4739991396199912;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.19352364889346063;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.45796248014084995;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.12876420933753252;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.5664148482028395;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.5352118299342692;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.49238052289001644;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.8467293202411383;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.8864627317525446;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.11520344228483737;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.22102419985458255;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.33648038608953357;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.4957152714487165;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.2998263540212065;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.28998343111015856;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.4419263950549066;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.4820481368806213;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.7151421343442053;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.5241542586591095;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.9141687983646989;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.5125377723015845;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.33524590195156634;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.9009372235741466;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.8326184072066098;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.4301610589027405;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.060023306868970394;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.4446873813867569;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.6771374074742198;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.2883031459059566;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.0580911252181977;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.7009755512699485;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.1258481745608151;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.9092658443842083;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.4008753397502005;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.85929982108064;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.8206635704264045;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.4268611816223711;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.1360717003699392;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.25409599067643285;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.6152133943978697;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.025040518958121538;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.6762490314431489;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.05175331444479525;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.2259733162354678;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.07355338498018682;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.9662283810321242;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.14363862969912589;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.7325770799070597;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.5391690069809556;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.8221271536312997;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.22122368006967008;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.9979503792710602;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.2750118866097182;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.01919760718010366;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.8684501249808818;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.28388619842007756;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.836048525525257;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.538935826625675;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.3798453223425895;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.6585810086689889;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.12016789079643786;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.6111141555011272;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.41451619239524007;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.4335350387264043;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.5405696982052177;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.07843895186670125;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.8630301523953676;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.9163853069767356;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.4847426265478134;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.9309455801267177;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.5473361276090145;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.2922536237165332;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.918781497515738;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.4540600364562124;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.1391059006564319;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.7895704403053969;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.2009718450717628;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.47943653422407806;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.46219352167099714;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.5118729292880744;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.5109430253505707;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.3266169955022633;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.24450900591909885;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.7975715042557567;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.2850050129927695;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.9765642418060452;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.7943579885177314;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.4233439473900944;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.9239083582069725;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.05832175328396261;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.7248718666378409;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.2202597197610885;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.19553866935893893;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.5923832524567842;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.6387803452089429;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.06514249695464969;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.23980740271508694;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.5875374570023268;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.6427369178272784;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.5692161514889449;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.7969623899552971;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.6279331885743886;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.8991898412350565;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.12439251295290887;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.8264545099809766;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.9233436505310237;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.299619996920228;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.700278636533767;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.6016367967240512;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.9425814733840525;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.06675504799932241;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.5708343510050327;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.6841375317890197;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.9930830490775406;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.10738501138985157;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.47403142997063696;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.23150176601484418;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.5929839613381773;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.8257792848162353;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.8078585502225906;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.2930486402474344;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.11341927037574351;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.6517583490349352;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.20487315254285932;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.33546846080571413;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.059438515920192;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.9143079381901771;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.2129350295290351;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.6391043874900788;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.9543824305292219;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.24500649562105536;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.9037397988140583;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.8490201439708471;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.8321489368099719;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.6634496932383627;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.27881233184598386;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.4684380057733506;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.4989605152513832;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.5003785067237914;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.47178778424859047;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.6748748959507793;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.08669953909702599;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.4520330363884568;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.3683325992897153;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.633015148807317;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.8201710153371096;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.5867080620955676;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.6324647071305662;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.06811845628544688;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.5779495236929506;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.3322213841602206;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.7253119919914752;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.32938387361355126;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.48659240547567606;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.7384052397683263;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.573917530477047;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.7576670167036355;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.7998990637715906;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.2270920944865793;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.7952983155846596;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.7518836094532162;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.9782563883345574;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.5266420401167125;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.34493175335228443;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.3147364866454154;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.13772565661929548;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.17190323979593813;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.65546091995202;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.7292136359028518;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.2031210397835821;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.6949678328819573;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.345178252318874;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.8200815126765519;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.7810092410072684;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.8295391325373203;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.1897190441377461;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.41658855276182294;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.4913454244378954;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.3414788325317204;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.20100533333607018;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.1341355408076197;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.2252567841205746;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.08871541684493423;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.8582714921794832;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.0488703662995249;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.16224764310754836;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.6392009055707604;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.6157852411270142;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.2117489934898913;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.7392404300626367;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.09113681083545089;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.9674465290736407;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.573620623210445;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.20715176686644554;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.40618055732920766;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.26271385699510574;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.5354340798221529;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.28146515670232475;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.25776602094992995;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.6768713223282248;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.08126536128111184;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.09773925761692226;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.5997893430758268;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.716947298264131;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.6078718802891672;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.2596624025609344;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.8852134051267058;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.698084776988253;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.9219992745202035;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.2848599925637245;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.7856532041914761;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.5497903944924474;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.970656416611746;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.18069098237901926;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.5937140081077814;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.041941227624192834;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.6722650453448296;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.6897768657654524;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.8172073140740395;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.05045955372042954;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.7860328203532845;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.35868582036346197;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.4625645640771836;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.3391369213350117;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.9876925789285451;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.054501445731148124;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.6539064485114068;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.0970147680491209;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.9080956771504134;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.6474796645343304;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.9575150611344725;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.29438574821688235;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.5298368653748184;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.2152864516247064;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.5594097848515958;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.31683233520016074;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.4110995652154088;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.35455522569827735;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.41936458204872906;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.3733690658118576;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.08758102543652058;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.45791229978203773;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.4575225180014968;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.2476489027030766;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.9633761923760176;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.5475470698438585;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.14985510031692684;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.486383916111663;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.0779080439824611;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.9292009314522147;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.10108551802113652;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.8512450058478862;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.3886211330536753;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.6769383163191378;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.6448710791300982;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.4463069934863597;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.5351949092000723;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.35297792754136026;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.17057365993969142;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.39415375841781497;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.04586093360558152;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.16657054075039923;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.6156647908501327;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.3678141660057008;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.6223177020438015;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.7083430637139827;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.0910257447976619;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.9804572518914938;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.5114020530600101;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.07600339408963919;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.628203860251233;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.69465013127774;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.11488969437777996;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.6945163924247026;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.3489621691405773;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.7968429171014577;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.0022316330578178167;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.8119452947285026;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.7733470858074725;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.7243485562503338;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.5842729741707444;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.5925898626446724;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.6524126804433763;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.9008091539144516;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.5209115506149828;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.6328488057479262;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.015472139464691281;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.7775649633258581;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.8818099612835795;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.2618927117437124;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.8914513261988759;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.6336035870481282;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.28070976957678795;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.25437066657468677;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.9758221469819546;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.9189743036404252;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.2379367866087705;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.41424756520427763;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.1259463366586715;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.8149688206613064;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.2683783918619156;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.987063390435651;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.3658522928599268;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.46784076117910445;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.8169131884351373;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.24650970078073442;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.3177573587745428;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.17233650432899594;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.5507402794901282;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.28856072132475674;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.7146650373470038;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.28235998726449907;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.5635070060379803;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.9889946926850826;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.6544936886057258;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.203108842484653;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.39573884359560907;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.6387666305527091;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.5254122579935938;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.1372678792104125;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.8914963798597455;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.9622551766224205;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.9928926734719425;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.8687694421969354;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.8876140816137195;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.07165041472762823;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.348027559928596;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.056185760302469134;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.4208771139383316;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.650391036644578;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.89245071914047;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.5472955154255033;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.43475077068433166;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.5621224548667669;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.325205909088254;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.5188156957738101;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.7074532641563565;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.252542075002566;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.2892111539840698;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.7267716836649925;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.3887515105307102;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.20629245066083968;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.17082436033524573;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.9806711778510362;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.3593379247467965;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.9387260018847883;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.14238469838164747;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.09257016354240477;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.3366523638833314;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.7360292093362659;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.6200999985449016;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.38308956124819815;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.316035799914971;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.6557844602502882;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.6014737919904292;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.7429180482868105;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.9643422306980938;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.3797610553447157;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.2895249594002962;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.6503716746810824;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.4431402408517897;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.897413587430492;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.3943185491953045;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.8254163595847785;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.5566270668059587;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.9734692459460348;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.6097365322057158;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.15390946785919368;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.5197557748761028;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.49026412470266223;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.7013397996779531;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.3906932179816067;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.5441598654724658;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.20811888226307929;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.8266978815663606;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.4340941773261875;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.8543870493303984;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.7318279936444014;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.7091559625696391;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.6584455466363579;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.13287078705616295;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.5523467345628887;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.33798444760032;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.582928563002497;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.7684131320565939;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.49039358901791275;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.1233982106205076;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.24226229591295123;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.5869734364096075;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.3910109498538077;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.45117316069081426;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.976119248662144;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.8477326538413763;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.9542697858996689;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.7503645452670753;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.25818266975693405;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.031795257702469826;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.42819647188298404;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.9344290068838745;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.5343556494917721;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.12441589473746717;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.07215988961979747;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.4258677437901497;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.6706963197793812;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.8747966433875263;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.12817306187935174;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.7406579696107656;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.4674973462242633;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.9127321483101696;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.9568534647114575;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.1407708409242332;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.3139398396015167;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.9313965081237257;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.8523809968028218;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.023304494796320796;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.8795657753944397;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.8045985309872776;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.5684500385541469;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.1929988053161651;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.8700383729301393;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.24654737301170826;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.8458516742102802;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.10879754438064992;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.043442778987810016;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.9359315391629934;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.13428297592327;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.24715638277120888;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.22501735109835863;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.2870989879593253;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.8288293769583106;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.8307595839723945;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.7888990794308484;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.5733448206447065;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.15263654431328177;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.8719456761609763;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.07589395926333964;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.8832473421934992;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.4558127464260906;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.6777905193157494;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.07653246307745576;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.029498933581635356;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.5003849151544273;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.10188852902501822;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.6256261260714382;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.13992786686867476;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.31677158479578793;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.09486132999882102;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.8728494718670845;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.25223896699026227;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.5157751678489149;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.4397428862284869;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.915185512509197;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.9534195926971734;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.9597137435339391;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.4452576916664839;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.40984672447666526;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.6941811845172197;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.06163091980852187;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.9529457108583301;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.1698600617237389;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.049299533013254404;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.587635331787169;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.25000112201087177;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.7455324677284807;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.060707308584824204;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.6753691923804581;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.37425728724338114;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.6397750647738576;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.2623391831293702;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.12972061173059046;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.640075808390975;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.3552694630343467;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.0521256651263684;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.24536347948014736;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.2383294354658574;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.09169707773253322;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.9785545817576349;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.22010420775040984;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.42180292191915214;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.06334215961396694;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.7930775464046746;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.27740903943777084;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.7544361711479723;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.6480777533724904;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.31751874438486993;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.9332411324139684;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.0166641753166914;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.33727660425938666;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.8001287840306759;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.140325398882851;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.8429689849726856;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.9922071013133973;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.5079197224695235;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.7980441856198013;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.6121597667224705;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.5509233884513378;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.419019291177392;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.5423347498290241;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.0010447469539940357;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.4291273036506027;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.23047077446244657;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.9300626288168132;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.5498974644578993;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.5870112660340965;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.1994650939013809;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.650080420775339;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.40633661672472954;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.20853090239688754;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.843549313256517;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.136550213675946;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.7403665231540799;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.3369940831325948;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.7407724321819842;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.13498784322291613;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.38194517279043794;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.3199939636979252;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.23455862468108535;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.5788586789276451;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.6378715641330928;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.44434886961244047;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.2594895812217146;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.18483922095037997;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.6450498688500375;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.18425388960167766;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.9366682588588446;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.5361332334578037;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.1457116750534624;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.7065486460924149;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.36264256737194955;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.468928748043254;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.31991570233367383;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.4832908809185028;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.3018697346560657;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.520503525622189;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.5232068805489689;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.4304492981173098;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.9249736666679382;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.6481068525463343;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.6606775920372456;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.167171536013484;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.706840502563864;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.7307228150311857;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.6232783563900739;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.7121231521014124;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.34141888306476176;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.2435216847807169;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.6193857749458402;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.6303703794255853;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.18394887819886208;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.16968032903969288;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.6653037848882377;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.11130546662025154;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.34058995451778173;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.04242992680519819;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.46663708542473614;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.6355841618496925;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.983936344506219;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.23679044866003096;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.002218375913798809;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.11771040898747742;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.008719774428755045;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.511386735830456;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.7609137715771794;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.14436254324391484;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.33337722532451153;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.33245390933007;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.8845722742844373;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.7588224364444613;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.5681887669488788;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.31247606920078397;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.7319447274785489;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.8997320742346346;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.8628652258776128;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.5797158158384264;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.5824784480500966;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.901084536453709;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.7689597676508129;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.9135221051983535;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.3946969099342823;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.005182409193366766;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.16461102338507771;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.350045423489064;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.394266044953838;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.6417888265568763;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.29346040985547006;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.32077205646783113;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.02659951150417328;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.034056016243994236;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.9009687835350633;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.7887534224428236;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.7154883940238506;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.6211385366041213;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.15281935106031597;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.883253114297986;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.7045524877030402;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.06269057421013713;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.4636459513567388;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.23210803652182221;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.9018591050989926;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.9033820596523583;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.09742118860594928;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.42921682144515216;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.12208000989630818;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.7233060684520751;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.536216587992385;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.05155185400508344;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.09291940717957914;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.668929714942351;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.9685283720027655;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.9301623536739498;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.6843905560672283;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.8577718988526613;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.46897780429571867;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.8933494079392403;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.031770223984494805;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.7231850437819958;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.8955381226260215;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.7012141433078796;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.5327797664795071;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.8662494618911296;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.3250455753877759;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.9508525340352207;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.869022062048316;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.7410583514720201;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.7173724614549428;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.1535976582672447;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.9561882263515145;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.11857354803942144;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.6259870079811662;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.6318979929201305;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.7201541140675545;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.3751221930142492;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.4194564367644489;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.0625481044407934;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.12827807641588151;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.7946700106840581;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.4706523648928851;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.5330947362817824;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.42371814674697816;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.5701021056156605;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.4378176301252097;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.6849182762671262;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.3089454425498843;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.009980675531551242;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.580664437962696;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.9889854150824249;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.930964071303606;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.9362515427637845;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.45215699379332364;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.5297261844389141;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.45063906349241734;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.6343108944129199;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.2440672896336764;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.4518017787486315;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.2981985511723906;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.6051711174659431;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.13113073608838022;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.5677810136694461;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.020892773289233446;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.6552944085560739;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.33336520101875067;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.3840121820103377;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.17093359655700624;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.5711987719405442;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.4088063712697476;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.9804361483547837;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.07425450393930078;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.5899094534106553;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.2590614799410105;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.752638500649482;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.30251571722328663;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.2182005550712347;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.9157883999869227;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.3870508479885757;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.41608221852220595;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.7041971248108894;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.58932637097314;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.44312973343767226;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.4303814899176359;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.12488781078718603;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.8661499915178865;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.8427199367433786;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.985551071818918;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.8310713975224644;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.7155827640090138;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.104034693678841;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.4499996043741703;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.4720414117909968;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.3275096525903791;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.4861891861073673;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.9237443208694458;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.1579212248325348;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.45912401704117656;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.4196888308506459;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.301043109735474;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.6040494251064956;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.5666470476426184;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.784985926002264;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.333828201983124;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.27416670229285955;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.31547759124077857;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.396550468634814;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.8167723722290248;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.2242784092668444;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.14665091433562338;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.8019075172487646;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.4534907601773739;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.6828063812572509;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.38933822326362133;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.30387491057626903;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.9502118048258126;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.5712349894456565;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.7025608725380152;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.09111299901269376;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.9920688362326473;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.10563462506979704;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.8150199828669429;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.48965302179567516;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.46470395126380026;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.0646835770457983;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.2586967262905091;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.8117629105690867;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.8386078700423241;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.5833028936758637;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.07355197728611529;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.7902133187744766;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.0826368595007807;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.9050213326700032;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.7795055280439556;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.3228566381148994;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.6425862004980445;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.25893120490945876;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.25401070923544466;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.032269169576466084;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.45594831090420485;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.4224373851902783;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.9325615458656102;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.41579927154816687;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.763339112047106;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.12122797989286482;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.1522435317747295;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.23640903853811324;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.4852535710670054;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.18724983208812773;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.5432987192180008;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.17424578755162656;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.02174237254075706;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.7867219801992178;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.34602643526159227;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.8264782645273954;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.10111036244779825;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.6778512941673398;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.12620519939810038;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.424070994136855;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.21840125205926597;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.24469631165266037;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.8611829960718751;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.30975391366519034;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.5938260187394917;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.34478321694768965;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.8074307893402874;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.5517224716022611;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.8978461844380945;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.17780844192020595;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.4855683324858546;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.54330870276317;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.6413490830454975;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.8178926303517073;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.9814422051422298;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.9926312742754817;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.2643828256987035;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.13172391499392688;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.0013376777060329914;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.9115550478454679;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.2757184461224824;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.006246697390452027;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.4788124682381749;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.6521011530421674;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.020203073974698782;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.597241472452879;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.2239305933471769;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.015164261916652322;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.9807045112829655;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.4023633140604943;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.27092832140624523;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.8985935081727803;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.0264828666113317;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.13792713498696685;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.8855469503905624;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.12895108293741941;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.6073315679095685;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.3875105516053736;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.49235715181566775;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.1450276745017618;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.9066373300738633;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.2384702367708087;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.36518057924695313;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.5036539724096656;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.9907708575483412;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.43970698839984834;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.012870537582784891;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.6248415117152035;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.4462572722695768;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.117142996750772;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.47804680885747075;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.42694777133874595;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.9943769592791796;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.2438010792247951;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.5164459028746933;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.9129240636248142;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.1483853233512491;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.6115844715386629;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.6010631863027811;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.33363989810459316;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.6396349584683776;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.7832750102970749;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.7513817755971104;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.1791795790195465;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.6459358383435756;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.805207691853866;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.9513235543854535;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.627020288258791;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.9413938198704273;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.8672413488384336;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.035000082571059465;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.12780019151978195;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.39852418983355165;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.32283194456249475;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.6643485722597688;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.5757766244933009;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.49034463451243937;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.8028005585074425;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.7819590030703694;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.4619831370655447;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.11536505934782326;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.48836445924825966;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.5092221507802606;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.7774823023937643;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.17856735968962312;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.34296282986178994;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.6629421389661729;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.9938886375166476;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.5600803238339722;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.895389772253111;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.0413048155605793;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.30915602785535157;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.08791645453311503;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.9543743876274675;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.6932996036484838;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.2535679789725691;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.5112615081015974;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.7739458177238703;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.4010075193364173;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.9092341607902199;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.4273459149990231;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.7435629877727479;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.8724600332789123;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.0436702985316515;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.26316030882298946;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.29532900056801736;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.3861406210344285;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.0778843485750258;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.6352875635493547;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.3574431559536606;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.7296748335938901;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.8572780096437782;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.21483932412229478;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.5167743677739054;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.34979742765426636;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.2843965138308704;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.21837234240956604;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.7885765589307994;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.6799550354480743;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.9569712243974209;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.21282893395982683;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.10041517368517816;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.8494629415217787;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.783395258942619;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.8058234700001776;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.7290636813268065;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.3677292722277343;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.17257219599559903;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.5388621422462165;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.8513698615133762;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.7872908932622522;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.5457493055146188;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.0884354873560369;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.21205488312989473;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.4014830400701612;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.9863419767934829;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.5666031776927412;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.6665703351609409;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.0508704234380275;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.7296076489146799;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.8714836908038706;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.8023592019453645;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.4848842448554933;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.2617870287504047;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.3845377038232982;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.4745830059982836;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.7299642686266452;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.6791938073001802;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.20302251097746193;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.6694694682955742;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.9643246196210384;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.4437240962870419;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.3858352154493332;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.396092910785228;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.48910454055294394;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.9538361546583474;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.23087733169086277;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.7989552121143788;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.5198895095381886;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.7176346711348742;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.7978929006494582;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.2859256030060351;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.5149170202203095;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.16125120362266898;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.22300551715306938;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.7581650731153786;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.022161042783409357;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.8536348724737763;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.9171398202888668;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.9005783614702523;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.6401751702651381;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.1304925351869315;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.1813138392753899;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.9045683043077588;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.8303510134574026;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.5758117809891701;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.37620397564023733;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.4492475218139589;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.23628751887008548;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.1508470899425447;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.9525824976153672;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.7263587007764727;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.4224857920780778;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.9867252772673965;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.09078385075554252;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.6224578199908137;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.8844147478230298;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.6900682349223644;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.7974152194801718;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.5866537070833147;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.6706840719562024;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.739234431181103;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.30421969876624644;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.861903736833483;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.4392432526219636;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.5548543366603553;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.9546242377255112;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.9807089662645012;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.6926184620242566;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.2538281846791506;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.650944544468075;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.11570217693224549;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.6367302380967885;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.8852978385984898;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.24242207827046514;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.7720887234900147;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.00677391211502254;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.78868453274481;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.7567303320392966;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.47566648363135755;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.8637086891103536;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.2572042550891638;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.10090333968400955;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.8186287318821996;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.2805481208488345;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.5422867541201413;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.8066817650105804;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.8124924967996776;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.966430006781593;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.4971745475195348;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.29217094788327813;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.8747849415522069;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.6358708799816668;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.34637095825746655;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.3771987857762724;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.3919306802563369;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.6513368936721236;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.3857101716566831;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.9767786778975278;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.5046804521698505;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.8369647648651153;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.7571754639502615;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.02632716274820268;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.2550723559688777;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.8486840173136443;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.6839185899589211;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.10417315643280745;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.7275599646382034;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.981927917804569;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.3478558608330786;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.9025487978942692;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.978202149271965;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.8012974245939404;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.830669428454712;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.6926447665318847;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.18661956791765988;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.06145772757008672;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.21790286991745234;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.6547732569742948;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.2577360498253256;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.8059453158639371;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.9397158406209201;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.21262727165594697;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.23650273215025663;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.5042879758402705;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.5618911951314658;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.4098423917312175;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.9620009150821716;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.5215296030510217;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.8966537730302662;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.6044791811145842;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.9901643448974937;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.3328938109334558;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.36032089800573885;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.5222158094402403;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.7810081711504608;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.5931366065051407;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.6691309481393546;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.4204922260250896;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.4029879148583859;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.1278835611883551;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.3204981351736933;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.2592444927431643;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.7120671251323074;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.14571807207539678;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.3489073049277067;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.3503228190820664;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.8139011764433235;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.5391687881201506;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.5324798747897148;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.2626332058571279;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.8899720329791307;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.7657006371300668;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.8876302209682763;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.20737632107920945;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.15404965193010867;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.1611216680612415;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.19034221675246954;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.027297459077090025;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.17919963761232793;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.34831743873655796;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.837440453004092;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.8350663287565112;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.6057663697283715;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.8490774047095329;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.3370230165310204;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.49176369397901;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.7460294859483838;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.08501823153346777;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.33093213313259184;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.787085585994646;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.48473017616197467;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.3042672104202211;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.6732209348119795;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.32368197734467685;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.4071624849457294;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.6248955656774342;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.12312781787477434;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.1696891642641276;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.5970600235741585;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.10662672552280128;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.6313386170659214;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.8011218232568353;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.8236270984634757;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.7110995675902814;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.33522668527439237;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.4967772690579295;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.15463142725639045;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.30234075780026615;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.02161523886024952;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.9023994982708246;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.2298274226486683;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.818246605573222;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.5562823859509081;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.5687196520157158;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.6579046447295696;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.6196018375921994;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.17473638663068414;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.39528753189370036;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.206941285636276;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.367145775584504;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.17764499853365123;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.7583534598816186;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.33120715781114995;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.696712295524776;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.5104629567358643;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.947311865631491;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.26349265151657164;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.7596573501359671;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.7426040435675532;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.7737794981803745;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.2794805106241256;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.5111626961734146;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.11264387029223144;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.4714953852817416;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.7571616815403104;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.922957077389583;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.925783134996891;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.6788183527532965;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.6676652531605214;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.5808035123627633;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.4196931167971343;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.8964139558374882;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.29452378139831126;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.46800089278258383;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.6125117025803775;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.31381017388775945;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.9334051690530032;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.7220521189738065;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.7215615508612245;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.5712577793747187;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.713329404592514;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.014244577614590526;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.31441955058835447;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.9958223395515233;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.060362201649695635;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.2935828431509435;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.6085805534385145;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.002152991248294711;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.1936545327771455;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.5900926529429853;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.4691658988595009;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.39300177758559585;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.2552348989993334;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.33758674119599164;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.8589747832156718;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.9024469386786222;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.7041020498145372;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.7398889106698334;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.7996849748305976;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.2168406406417489;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.08172709192149341;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.05970457987859845;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.7533695460297167;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.8135412493720651;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.649888223502785;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.7053536369930953;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.5996891942340881;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.08540869411081076;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.8684328000526875;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.6840696919243783;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.8291811428498477;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.861820922465995;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.9471383092459291;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.9285042644478381;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.5125357746146619;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.17165684886276722;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.585491806967184;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.8186227506957948;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.5021338074002415;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.9464029241353273;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.39528384734876454;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.14809122681617737;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.05187770677730441;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.15993112744763494;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.09094381402246654;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.9657454963307828;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.9373650900088251;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.48680869373492897;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.1476014528889209;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.6754637353587896;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.258273045765236;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.9341987045481801;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.36355902696959674;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.4825505849439651;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.5394848790019751;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.8135866057127714;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.34317445382475853;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.6572762206196785;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.34259729110635817;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.38402478117495775;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.05855286121368408;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.44466994795948267;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.5508842784911394;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.2987119995523244;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.6069952952675521;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.4356472874060273;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.9035969946999103;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.4430567044764757;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.9721192917786539;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.32710117171518505;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.6518377668689936;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.6026572950650007;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.31537347310222685;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.6144366341177374;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.5542880289722234;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.4888626276515424;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.7642156423535198;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.8711125461850315;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.7531873187981546;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.7415268737822771;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.0066508036106824875;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.8241116916760802;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.39944350090809166;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.6833463441580534;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.6015055647585541;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.6031177176628262;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.940297162393108;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.42507748981006444;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.27449692017398775;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.5148755579721183;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.653787293471396;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.3285232668276876;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.7656719796359539;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.33948868210427463;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.7403857868630439;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.38800892140716314;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.23001559637486935;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.5808566680643708;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.84440035559237;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.5082667397800833;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.6541611135471612;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.9964298820123076;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.448083819122985;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.11982622882351279;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.31244857981801033;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.01474824734032154;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.6599805182777345;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.7209181862417608;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.9649363320786506;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.9226235104724765;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.8647145577706397;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.00932675926014781;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.13040460785850883;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.22150812880136073;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.7215607471298426;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.001456917729228735;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.4441243330948055;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.4467225361149758;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.8006825561169535;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.28434541216120124;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.9558230875991285;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.9067961897235364;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.3019394155126065;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.19174785306677222;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.031860333401709795;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.9754461254924536;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.7729455223307014;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.022726606111973524;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.21050641522742808;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.9223186245653778;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.7507036291062832;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.0973486746661365;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.8272111127153039;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.48639512760564685;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.3554325057193637;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.40446562645956874;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.19519463530741632;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.3892662071157247;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.38873218977823853;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.562884115613997;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.7094809636473656;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.676820924738422;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.7223204807378352;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.8027594713494182;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.764487068168819;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.42828262061811984;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.934936752775684;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.663889836287126;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.37593140290118754;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.32819460588507354;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.9163376537617296;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.6557576488703489;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.2910088230855763;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.2587329572997987;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.43288999586366117;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.20188341196626425;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.06363832880742848;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.4504391031805426;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.4081109198741615;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.15075602941215038;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.715871045133099;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.9063299272675067;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.08256243984214962;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.8743938049301505;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.6735298507846892;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.5380602146033198;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.9687540275044739;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.7705598650500178;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.19502284354530275;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.8941535691265017;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.47796054114587605;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.37220562482252717;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.18790228920988739;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.31611036183312535;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.6486285016871989;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.7337967352941632;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.8594770641066134;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.6328234930988401;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.0264383009634912;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.7365507974755019;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.44260237109847367;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.36990766297094524;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.6522398991510272;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.9590443961787969;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.8662884600926191;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.2921703460160643;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.07861937745474279;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.8339813519269228;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.34669717284850776;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.07072783750481904;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.030053243972361088;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.7535112041514367;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.08650017180480063;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.00799978757277131;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.17569925007410347;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.008864304982125759;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.9132941954303533;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.1769941900856793;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.055721339071169496;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.05927573028020561;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.8417209116742015;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.992414461215958;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.7261352720670402;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.10800821892917156;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.5512550929561257;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.2790377945639193;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.31425098003819585;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.5825069604907185;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.16696698917075992;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.5207690736278892;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.18731313268654048;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.03153342776931822;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.632371591636911;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.4753831517882645;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.6742865573614836;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.31450304738245904;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.45645730942487717;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.660799598088488;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.5334454586263746;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.15198999759741127;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.637153621762991;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.6292303369846195;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.17340236902236938;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.6799298615660518;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.7079249282833189;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.5179905188269913;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.029629216995090246;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.0661131995730102;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.056854816852137446;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.0493588256649673;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.7212249459698796;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.3555209001060575;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.4703579512424767;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.23056727391667664;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.7500061085447669;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.26118279178626835;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.10737263527698815;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.3622660022228956;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.05599004030227661;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.5230146525427699;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.46587293315678835;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.9325050269253552;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.678939601406455;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.1056225176434964;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.7840526555664837;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.49884377839043736;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.9109937220346183;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.9052062968257815;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.8466876696329564;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.1865659721661359;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.8791823470965028;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.16801533661782742;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.7260280307382345;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.8995552565902472;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.586112436838448;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.5090241853613406;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.1445917976088822;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.9541050461120903;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.3788772621192038;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.6219544778577983;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.09676346951164305;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.8611230177339166;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.5214681026991457;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.7218959054443985;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.6361626468133181;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.9675023856107146;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.9549196164589375;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.9738033737521619;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.5022877180017531;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.8580190038774163;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.28021954209543765;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.6524182253051549;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.1740305854473263;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.8052484202198684;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.05239428556524217;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.044125490356236696;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.7697031507268548;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.34064318309538066;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.10693619819357991;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.30995086138136685;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.7073909565806389;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.3171061323955655;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.8099865645635873;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.18009374244138598;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.2540825605392456;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.189488923875615;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.8981920070946217;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.0638800049200654;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.4795920015312731;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.7024554864037782;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.3557681757956743;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.17703416966833174;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.16055658366531134;
                        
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
        