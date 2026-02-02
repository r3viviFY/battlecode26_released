
        package thread_3;
        import thread_3.*;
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
                        return 0.5947344477754086;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.8925257008522749;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.9798628496937454;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.9951922993641347;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.09923383803106844;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.03513261047191918;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.4619474890641868;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.7534668978769332;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.15664917672984302;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.002193802734836936;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.6113516963087022;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.3876957811880857;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.6813472476787865;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.22019096207804978;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.31136768334545195;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.31865166733041406;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.28348817164078355;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.6824492658488452;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.48043309221975505;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.8387686165515333;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.10666121961548924;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.8571668199729174;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.22157616331242025;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.430025702342391;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.4146441617049277;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.8233498907648027;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.1565804025158286;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.4106130918953568;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.4102833573706448;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.45051817293278873;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.45905957161448896;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.6273627569898963;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.0007566267158836126;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.13127165008336306;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.9061981965787709;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.4966581743210554;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.11767707625404;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.3238019731361419;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.9788713345769793;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.8741489285603166;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.5311520528048277;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.04228429845534265;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.7148932858835906;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.020445743342861533;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.42589133395813406;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.7633424638770521;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.7085506475996226;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.3341264110058546;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.3023428020533174;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.7528138109482825;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.8977834079414606;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.14976887544617057;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.8655923283658922;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.027867880649864674;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.012906598625704646;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.9578662072308362;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.9598047083709389;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.8146150789689273;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.6021959893405437;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.28669159789569676;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.7764697005040944;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.8664277323987335;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.6639659157954156;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.2847733839880675;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.505618795985356;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.7206778540275991;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.7660439466126263;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.7289673232007772;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.3677820451557636;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.3616895633749664;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.7089099998120219;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.7090931215789169;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.5711807750631124;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.8663180891890079;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.936745127895847;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.3374920063652098;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.9904749086126685;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.38892571069300175;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.3810072708874941;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.10032436577603221;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.2209425752516836;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.006449980195611715;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.010136895114555955;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.13217998575419188;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.8195830034092069;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.28752061491832137;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.25988181214779615;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.2876781136728823;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.4430973301641643;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.21689630043692887;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.40913537167944014;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.8577930878382176;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.2616940822917968;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.761357881128788;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.26609908952377737;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.8734108463395387;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.12431528978049755;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.798330667661503;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.4067341824993491;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.79634910216555;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.04238389362581074;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.7856771119404584;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.30213411967270076;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.7033093820791692;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.3641056688502431;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.7300271694548428;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.27168060978874564;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.20209465571679175;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.651852801674977;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.3798924044240266;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.16160865500569344;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.10486484505236149;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.45524124801158905;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.4661163215059787;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.1306154364719987;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.35588658042252064;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.4312151272315532;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.44319743127562106;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.334350275574252;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.4089140775613487;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.599300011061132;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.9998703191522509;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.021467704558745027;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.8418502183631063;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.8403024219442159;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.9938949649222195;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.7758894897997379;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.2832687178160995;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.04407810093834996;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.2007706535514444;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.0787628572434187;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.45627323957160115;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.3345705207902938;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.7368861737195402;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.5178665847051889;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.5100290174596012;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.14909712155349553;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.6252781131770462;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.6871639741584659;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.2279568442609161;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.14332193695008755;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.48012319789268076;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.41553481691516936;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.09651922807097435;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.8567153802141547;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.16747180186212063;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.5118410468567163;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.5876903950702399;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.9038148212712258;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.9115538441110402;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.5847226453479379;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.7413678204175085;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.5025783225428313;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.14106050389818847;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.060006511164829135;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.3224279209971428;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.4283193068113178;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.007538476260378957;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.11687559448182583;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.5640420126728714;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.6745317007880658;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.9431845161598176;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.4563367806840688;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.784796807449311;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.9602010161615908;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.2715119677595794;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.0925874465610832;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.8532780902460217;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.15262577147223055;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.7289979658089578;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.6142469523474574;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.674808319658041;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.234952979022637;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.9785899985581636;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.9615830485709012;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.3316331778187305;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.7561033847741783;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.4656874106731266;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.9359442866407335;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.5251432715449482;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.0512598748318851;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.9042717264965177;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.46842013648711145;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.2965128500945866;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.5853744028136134;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.9086719725746661;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.11420774017460644;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.3873619397636503;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.6316087159793824;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.10634552268311381;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.8347388913389295;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.8888686182908714;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.8381266833748668;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.9883928967174143;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.2738810833543539;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.41431145928800106;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.3169859463814646;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.8318048680666834;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.12025223136879504;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.18277208623476326;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.9155938678886741;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.30205240612849593;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.6234828066080809;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.941729849902913;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.726188539294526;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.4030037419870496;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.9526739313732833;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.42718892940320075;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.6894539704080671;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.015983765479177237;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.33782763313502073;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.8136254115961492;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.13511017081327736;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.042235616594552994;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.5851104368921369;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.009221124462783337;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.35484435176476836;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.8868604355957359;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.21330112498253584;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.9816414350643754;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.7540450200904161;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.5425764394458383;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.5379745231475681;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.8426699242554605;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.4052033629268408;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.3536626936402172;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.8655660524964333;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.609990393742919;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.5380294206552207;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.06776910764165223;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.5194618999958038;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.5249191145412624;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.3798840050585568;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.8529065598268062;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.0952008559834212;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.406481359153986;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.12073602294549346;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.30024140188470483;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.45700476597994566;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.24865551199764013;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.906075110193342;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.16115505900233984;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.9722024656366557;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.8776645401958376;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.09517435566522181;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.2738890750333667;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.43708354351110756;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.6533774563577026;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.8009994369931519;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.8950782252941281;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.08106835838407278;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.684699259698391;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.860870341071859;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.25584259792231023;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.34115903871133924;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.288629200309515;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.537434944184497;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.20395017717964947;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.09630259755067527;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.9098403786774725;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.9319777167402208;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.6340638322290033;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.33605494629591703;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.6237519269343466;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.819760360289365;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.931107389042154;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.266186750959605;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.5114969934802502;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.21334963710978627;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.7961841362994164;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.003014958929270506;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.42515555839054286;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.46482035075314343;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.8073725299909711;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.478005365235731;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.6383474254980683;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.0577702175360173;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.9382513076998293;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.029389979550614953;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.06095806509256363;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.2026882681529969;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.8386119306087494;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.5879932846873999;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.25307735428214073;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.31071832263842225;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.04869743995368481;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.45951799186877906;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.32333080074749887;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.7970893729943782;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.18743706587702036;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.47524447459727526;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.9585782224312425;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.6301688952371478;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.5304215040523559;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.9138391632586718;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.7711138224694878;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.9368524404708296;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.5033896763343364;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.28394885873422027;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.3164536850526929;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.5065647214651108;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.07535672886297107;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.11003502504900098;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.22451241919770837;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.11184811079874635;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.17216336843557656;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.2027684438508004;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.8224725178442895;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.7803905801847577;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.9290102072991431;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.3663825171533972;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.3365990489255637;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.12815607734955847;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.09370573959313333;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.8928956999443471;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.011197116924449801;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.9214187087491155;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.6743882028385997;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.2656754907220602;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.9447029163129628;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.38020244357176125;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.720406997250393;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.11822641151957214;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.6169808181002736;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.9694897141307592;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.7018928292673081;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.48719178093597293;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.6898147608153522;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.49581274203956127;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.7614826895296574;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.8119677691720426;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.3123144800774753;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.9398717139847577;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.9408486564643681;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.7254047801252455;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.35396846174262464;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.9391190169844776;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.16624118317849934;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.33204413880594075;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.4063738933764398;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.8434641286730766;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.7583687875885516;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.44897507107816637;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.25206797500140965;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.03459739242680371;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.20972927357070148;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.5572914376389235;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.26080531463958323;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.98313730629161;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.27928778040222824;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.3682629799004644;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.45156061672605574;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.40445670019835234;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.5226506311446428;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.3199845324270427;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.20277021289803088;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.1703638860490173;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.7499696479644626;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.715914448723197;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.7645928682759404;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.5639043147675693;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.18186459550634027;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.2466608490794897;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.26101020094938576;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.03396854596212506;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.1705979579128325;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.21417534817010164;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.35565085150301456;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.8062085811980069;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.9632701438385993;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.39927466376684606;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.49820717819966376;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.30324853397905827;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.47096289694309235;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.8900850699283183;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.7495875202585012;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.8757440608460456;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.3293557586148381;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.3664365417789668;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.7691192599013448;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.7314603193663061;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.696190960239619;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.12515454762615263;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.6137864356860518;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.6838428368791938;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.47465286776423454;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.5814797496423125;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.12836874672211707;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.31550381355918944;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.3451718215364963;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.006749568739905953;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.014408804010599852;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.1775595247745514;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.5246334779076278;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.006364945322275162;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.12295068218372762;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.09526397404260933;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.36457942076958716;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.6025651292875409;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.027142681647092104;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.3237036890350282;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.7866044745314866;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.7635813876986504;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.5014448894653469;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.15685171633958817;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.032784403301775455;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.5684612542390823;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.6452935456763953;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.21345548029057682;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.3428689856082201;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.8994955641683191;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.20563232386484742;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.29041359829716384;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.3224451318383217;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.8138692595530301;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.045217253267765045;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.24082732805982232;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.9001302968245;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.04998119082301855;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.27455920074135065;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.8734256369061768;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.9759512660093606;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.6132102315314114;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.41856530867516994;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.8841144398320466;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.35586243867874146;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.7755030894186348;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.39463446266017854;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.4554545022547245;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.5562127341981977;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.8781485087238252;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.47528590774163604;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.3128618113696575;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.5448332214727998;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.34113342873752117;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.49487249250523746;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.5373498182743788;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.6357611757703125;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.9076359341852367;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.37147158617153764;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.08837457047775388;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.18138108938001096;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.18211632780730724;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.30517136165872216;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.2222287345211953;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.5539161264896393;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.49985808483324945;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.7327974301297218;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.06134827993810177;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.025536688277497888;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.4381261707749218;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.7494414367247373;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.3624710887670517;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.9130844403989613;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.9125170514453202;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.44589603040367365;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.32739367545582354;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.5064964343328029;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.4631980953272432;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.15650525991804898;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.8225673588458449;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.3984453300945461;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.5917597676161677;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.33061430766247213;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.6643692129291594;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.6990775293670595;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.9255068569909781;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.4802721729502082;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.7572687568608671;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.7584461034275591;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.9854766335338354;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.06167668988928199;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.7510650241747499;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.6313587152399123;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.9301234029699117;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.03512141085229814;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.9288759385235608;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.1940976942423731;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.44865594734437764;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.9896361611317843;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.9827420976944268;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.39536743564531207;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.1440589795820415;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.47621477651409805;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.963833755813539;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.3706513289362192;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.6465543450322002;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.5001694010570645;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.4383539310656488;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.9557322505861521;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.9485156680457294;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.28448547702282667;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.1413569045253098;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.49044429091736674;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.9663108517415822;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.8057341035455465;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.10608762199990451;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.41713617788627744;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.3758436911739409;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.16070634964853525;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.8995919658336788;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.6518041240051389;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.5144207801204175;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.889802522957325;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.9913424763362855;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.7664413000456989;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.1125916768796742;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.48101432621479034;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.03854480851441622;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.3909415565431118;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.5154542170930654;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.3912188350223005;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.7835044199600816;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.12857837858609855;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.2993659495841712;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.4367637634277344;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.43656406947411597;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.09270719438791275;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.28249584371224046;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.566660737618804;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.5629083593375981;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.8467841756064445;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.215959356399253;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.5126375660765916;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.7598321645054966;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.6493774878326803;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.5944854884874076;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.16290203016251326;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.7358420339878649;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.9614641056396067;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.10133295971900225;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.6208899719640613;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.30801887647248805;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.515848342794925;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.3721938650123775;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.8946609785780311;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.002621155697852373;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.8029854879714549;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.58831448527053;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.17383256764151156;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.019313741009682417;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.1423699469305575;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.9518897971138358;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.25790017494000494;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.8656317829154432;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.7955676973797381;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.823641391703859;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.15161485550925136;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.8816234034020454;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.3481442295014858;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.5413818596862257;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.7751294921617955;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.6397718996740878;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.3063581285532564;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.7237720626872033;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.6756793523672968;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.613004572223872;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.07003829278983176;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.02818602160550654;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.8060069005005062;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.8386235686484724;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.9877662691287696;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.01302079576998949;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.010493806330487132;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.5580522210802883;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.8677723824512213;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.9744383315555751;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.3396122402045876;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.7663219687528908;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.45611900836229324;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.29450398054905236;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.6212649210356176;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.7685481633525342;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.409233080688864;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.5434785075485706;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.5505005104932934;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.9424933907575905;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.7365052523091435;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.008572162594646215;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.21080573764629662;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.11331645585596561;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.1251529473811388;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.3000735007226467;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.5327623905614018;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.6944126223679632;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.7368504933547229;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.7948598058428615;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.3197666008491069;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.9660609930288047;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.7700322819873691;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.35314024914987385;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.23300669994205236;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.26709717558696866;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.23534608469344676;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.3778842685278505;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.22230489156208932;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.740741107147187;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.6628801838960499;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.7627104567363858;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.7113747939001769;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.9579767833929509;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.9819353111088276;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.5412796488963068;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.8192377958912402;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.942253336776048;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.7898589349351823;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.397269583074376;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.7144115439150482;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.930330200586468;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.5578962275758386;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.4154929833021015;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.2019930393435061;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.31168882781639695;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.06218521925620735;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.7787749350536615;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.5983435013331473;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.7652497731614858;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.29888964304700494;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.5093383602797985;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.6209153556264937;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.5150647291447967;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.9720075812656432;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.1112133355345577;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.08068754617124796;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.2290962676052004;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.978106549475342;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.036800469271838665;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.7450680003967136;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.9282305585220456;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.5567184989340603;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.6569184709805995;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.4219209679868072;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.21220046002417803;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.9261274391319603;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.7358678751625121;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.1391009094659239;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.37494717561639845;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.9577479565050453;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.6689543735701591;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.4114462349098176;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.013653869275003672;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.5822026371024549;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.8854716203641146;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.5096886246465147;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.3837335826829076;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.09666017396375537;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.49375710636377335;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.2383469152264297;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.1295255133882165;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.5838826582767069;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.6532365223392844;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.3374054452870041;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.17167345550842583;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.9454354695044458;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.012470141984522343;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.054220289224758744;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.048469687812030315;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.0032798268366605043;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.4157401972915977;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.5060071819461882;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.2514913498889655;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.391800822224468;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.05582505068741739;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.9838504567742348;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.02277437853626907;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.5389654547907412;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.7885944733861834;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.9704079621005803;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.059151437133550644;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.6071947503369302;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.8553442261181772;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.7871066157240421;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.7925232443958521;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.3231559880077839;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.31413950421847403;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.35934912925586104;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.481022393098101;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.01612563361413777;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.2172127370722592;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.31616991967894137;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.30085891182534397;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.19322154484689236;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.9280168872792274;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.10153317102231085;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.6010980058927089;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.8489596389699727;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.35307822935283184;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.9176204409450293;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.32422857778146863;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.7714259570930153;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.20573953888379037;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.561735549243167;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.8743398296646774;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.7690113075077534;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.7051558729726821;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.35061580245383084;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.902160735335201;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.6777057240251452;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.5236465414054692;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.27858974505215883;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.9524324268568307;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.5038685549516231;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.9975763016846031;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.36247873306274414;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.19273081491701305;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.2909038560464978;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.3234811397269368;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.8957284367643297;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.644454829627648;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.058191189309582114;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.9537602427881211;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.3402047378476709;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.1796442954801023;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.8336091903038323;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.4086323771625757;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.8878332211170346;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.2384779048152268;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.08251156634651124;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.18425143556669354;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.8624663101509213;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.22213279246352613;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.39472360047511756;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.31907765730284154;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.1878753900527954;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.01856207847595215;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.36342086433432996;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.6781559959053993;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.14091833611018956;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.18710942403413355;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.5724620572291315;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.5484285063575953;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.023039258318021894;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.6615726265590638;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.022033818997442722;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.9414780018851161;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.022146092960610986;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.21957024070434272;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.5431425366550684;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.5917215880472213;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.41225911886431277;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.5337669646833092;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.23240599688142538;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.03715353412553668;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.5913667012937367;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.8308528484776616;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.8649742191191763;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.914232506416738;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.9503831337206066;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.2605933004524559;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.15642216918058693;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.2993810442276299;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.941103148739785;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.5363353050779551;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.719964140560478;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.7671830786857754;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.019763283198699355;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.8073076969012618;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.6380558151286095;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.3311212141998112;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.7580978774931282;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.56673976755701;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.7596365199424326;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.4016015469096601;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.9802952716127038;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.4454866396263242;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.09100929088890553;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.2952311709523201;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.5378653791267425;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.03702734364196658;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.9695594075601548;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.4673768498469144;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.2982432064600289;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.6378730479627848;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.6419616467319429;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.3290233528241515;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.9896139772608876;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.008211374515667558;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.1379945611115545;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.6199761058669537;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.42139929882250726;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.5796210118569434;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.8483053238596767;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.8313864604569972;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.4295440122950822;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.26398021215572953;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.23999909055419266;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.14454627525992692;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.10357973608188331;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.6547184907831252;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.9659348682034761;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.36275551188737154;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.2437647117767483;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.8423051543068141;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.05744976084679365;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.26986265811137855;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.9068109034560621;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.22773837461136281;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.6538333329372108;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.8381119428668171;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.9276349043939263;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.6249901799019426;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.9967977425549179;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.646002549212426;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.44817711412906647;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.7613868552725762;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.038574373349547386;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.5057729680556804;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.29756678617559373;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.600049069384113;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.4196262755431235;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.7430642882827669;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.14965842966921628;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.47521112160757184;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.053428097628057;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.4406048026867211;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.49884106661193073;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.12580133508890867;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.9943659259006381;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.78090306580998;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.9628663675393909;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.9524863136466593;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.989689918467775;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.01540412474423647;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.9088670797646046;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.08158159907907248;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.5036850408650935;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.07515027117915452;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.22887782170437276;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.9790678226854652;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.2586325400043279;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.48032562574371696;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.9581230781041086;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.3616851980332285;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.7057218980044127;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.7173226452432573;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.21784094325266778;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.013986672041937709;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.7542401845566928;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.2694831946864724;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.23847399931401014;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.6338851652108133;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.8245994492899626;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.3511485708877444;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.27559153316542506;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.23513069935142994;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.8087050984613597;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.4912740923464298;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.898184317862615;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.8841411438770592;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.5702231947798282;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.6556600690819323;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.9351751711219549;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.018181639024987817;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.5424899130593985;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.9753874721936882;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.04121461138129234;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.6286559661384672;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.5403646512422711;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.10578416427597404;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.910068127559498;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.49654061906039715;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.9519088291563094;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.47296963003464043;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.5370910465717316;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.6215934664942324;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.6613520809914917;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.15744835534133017;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.8536423244513571;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.0042837506625801325;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.4415905049536377;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.753842200152576;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.6116047124378383;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.775734739843756;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.03430443233810365;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.9283080177847296;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.9287385663483292;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.6164015289396048;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.6693948616739362;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.010934187332168221;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.2605882261414081;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.9297202820889652;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.15272899973206222;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.43963711080141366;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.5559093588963151;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.4037934052757919;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.18966523208655417;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.13089173659682274;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.6710918012540787;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.3793957200832665;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.6746655916795135;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.04948294395580888;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.6160100321285427;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.8474255721084774;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.09829190094023943;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.2985228693578392;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.7901548256631941;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.9444840289652348;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.5105361589230597;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.33352239918895066;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.645563110942021;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.4894716739654541;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.4316240062471479;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.9470740265678614;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.7935483697801828;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.6912819342687726;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.49527571559883654;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.1689193262718618;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.5157062306534499;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.6875711579341441;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.3982710086274892;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.6243102387525141;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.474353457801044;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.5214114594273269;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.5797130928840488;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.9690908824559301;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.2594213061966002;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.7623761049471796;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.26011191587895155;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.5902404920198023;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.22910555824637413;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.05218402552418411;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.15734424395486712;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.5001653307117522;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.14002240193076432;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.33584194513969123;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.3173387513961643;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.19840895105153322;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.5104480350855738;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.8240255429409444;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.5253302205819637;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.28483556443825364;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.3440534328110516;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.14953415398485959;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.08175747469067574;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.3140977560542524;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.6490034856833518;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.6910640108399093;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.7355700142215937;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.2874271993059665;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.35799012309871614;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.18013838306069374;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.5963848775718361;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.3439060510136187;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.7829669178463519;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.10736927832476795;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.4181827688589692;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.5735985713545233;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.9072924938518554;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.3478267102036625;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.8857776753138751;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.8964905499015003;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.18907252768985927;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.6425464698113501;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.00009302981197834015;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.11718348902650177;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.05830579320900142;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.2505057258531451;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.3046385811176151;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.8298434377647936;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.8779563542921096;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.3919227172154933;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.2656555538997054;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.9384752961341292;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.022148441057652235;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.39935784437693655;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.42392420768737793;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.12330135889351368;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.5509358847048134;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.7562546888366342;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.04242078377865255;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.2120690222363919;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.31971951853483915;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.9188492225948721;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.06446998519822955;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.6628668261691928;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.7112768576480448;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.5550816727336496;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.3359128818847239;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.32094496372155845;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.9694306382443756;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.41517348517663777;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.8662765214685351;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.3042702409438789;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.21409450750797987;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.5573654677718878;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.608680130681023;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.16965817636810243;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.5815174249000847;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.899746019160375;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.5946801339741796;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.296830928651616;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.35659696883521974;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.47024643025361;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.6436987216584384;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.21945183956995606;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.045629385858774185;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.7147534100804478;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.11711952369660139;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.4951560904737562;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.1260842797346413;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.06585076358169317;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.04627916566096246;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.7481769237201661;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.07743219914846122;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.030644532991573215;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.2684169840067625;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.9889082757290453;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.45830638031475246;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.9764684834517539;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.9809348536655307;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.6829212261363864;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.09264497784897685;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.6248584920540452;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.5364099983125925;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.07685833005234599;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.24514054041355848;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.8098316178657115;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.4522038004361093;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.6813756392803043;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.6017893415410072;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.67872284934856;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.3079746076837182;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.5173676980193704;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.5742983117233962;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.5415190882049501;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.7874698117375374;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.5216006133705378;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.6091975094750524;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.06297736335545778;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.1831479782704264;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.4677580436691642;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.5300461652223021;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.8476100021507591;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.0258923911023885;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.3714113333262503;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.8646781633142382;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.6744338318239897;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.8784050862304866;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.4636946842074394;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.49132933863438666;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.932762105949223;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.8467126979958266;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.008564915973693132;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.17473001079633832;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.879413244780153;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.1184414722956717;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.8989123650826514;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.8884356312919408;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.9976594659965485;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.04974294104613364;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.6581089429091662;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.006560824112966657;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.9542082527186722;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.9520788909867406;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.09000256867147982;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.85897888825275;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.38602670771069825;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.36739725596271455;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.051778394728899;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.6696837425697595;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.8480128976516426;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.11884568212553859;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.16821150784380734;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.49569923197850585;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.6611632152926177;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.2454683855175972;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.08674457878805697;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.7269627938512713;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.2334053353406489;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.7068297336809337;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.2207154172938317;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.3664545624051243;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.52754010213539;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.6245821078773588;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.4261368731968105;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.9323223624378443;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.25434554391540587;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.012721847742795944;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.14971778797917068;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.26820951304398477;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.44715534686110914;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.05884892516769469;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.39681711443699896;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.6905566062778234;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.46146047371439636;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.6984456654172391;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.04393966938368976;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.07993334042839706;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.07779186870902777;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.6194281671196222;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.07459972240030766;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.9053561622276902;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.6999294771812856;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.7486328026279807;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.7944470082875341;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.1302386096213013;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.4709642860107124;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.4731341579463333;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.29601423256099224;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.23148169834166765;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.620544662931934;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.19929913780651987;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.8034339423757046;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.275285123847425;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.8120123157277703;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.310778568033129;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.035708562936633825;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.8835232849232852;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.5769147295504808;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.9353121211752295;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.44097688840702176;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.8482474938500673;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.8275496177375317;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.503903693985194;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.7949043433181942;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.36047372687608004;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.1332020580302924;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.5860063668806106;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.9631174933165312;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.4744687753263861;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.5425016628578305;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.5807318992447108;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.227013481548056;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.5668193690944463;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.8323731981217861;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.47491049743257463;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.6330692886840552;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.7567478325217962;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.8771617759484798;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.8414600417017937;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.029261989751830697;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.4373839758336544;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.8165187740232795;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.37826639343984425;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.2841684650629759;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.23723062290810049;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.7582952990196645;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.6952041457407176;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.8705035829916596;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.037730928510427475;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.21704498562030494;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.03936438076198101;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.5702970218844712;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.22229190892539918;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.019632388139143586;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.8306418911088258;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.8341371018905193;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.06595276715233922;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.606448543490842;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.09404354426078498;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.7560251995455474;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.8958936058916152;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.7807297217659652;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.6033313618972898;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.49535039998590946;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.926539083942771;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.3729825452901423;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.5205001388676465;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.5675281349103898;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.4694765964522958;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.015964505029842257;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.5137943343725055;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.8864918961189687;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.6032585129141808;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.908523369114846;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.19560830295085907;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.30899689346551895;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.690064003225416;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.046958222053945065;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.8205692314077169;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.6299121975898743;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.786895215511322;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.9122189588379115;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.8782605475280434;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.9009938179515302;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.8090652944520116;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.35059510287828743;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.935121466871351;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.3793333703652024;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.3008358343504369;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.06173596903681755;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.044477475341409445;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.37896837992593646;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.7404317767359316;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.3237062469124794;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.3471383524592966;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.8462997586466372;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.7047985589597374;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.3536669611930847;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.1834153465460986;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.659136411966756;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.4281070625875145;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.034551304532215;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.015300015918910503;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.17475277627818286;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.22852811659686267;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.12142676627263427;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.2516457138117403;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.07851563510484993;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.9019457481335849;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.5366685194894671;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.304848667467013;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.46280189929530025;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.35253579798154533;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.6650926342699677;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.4772758961189538;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.06919317203573883;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.7785758816171438;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.5101530994288623;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.7934650322422385;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.7647778366226703;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.340940983267501;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.4327078282367438;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.27402816503308713;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.22534048231318593;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.8614830456208438;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.5783705143257976;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.7320018825121224;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.10194251989014447;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.07598790433257818;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.1619649427011609;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.008677386678755283;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.11111135990358889;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.7631461303681135;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.7169606192037463;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.8330631575081497;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.10945052444003522;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.1750570312142372;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.2580696695949882;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.33196692308411;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.8627294157631695;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.83686816948466;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.293844832573086;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.7997125883121043;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.930772865191102;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.397945165168494;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.3955753401387483;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.4712125181686133;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.4224188197404146;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.08049717778339982;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.6415519176516682;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.5178766921162605;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.7820085592102259;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.1949635469354689;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.141604321077466;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.9942594126332551;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.7537373963277787;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.30102244741283357;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.3351607455406338;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.14354618825018406;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.8951489008031785;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.2436571861617267;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.9646039784420282;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.8991343972738832;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.2433771991636604;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.6641612227540463;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.8559329020790756;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.16031748638488352;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.626877359347418;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.9952640568371862;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.29083756101317704;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.17588330060243607;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.6744378241710365;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.7835991710890085;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.1269481792114675;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.4138504429720342;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.35375972860492766;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.3793892690446228;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.531936390325427;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.2741513093933463;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.466949901310727;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.19802608853206038;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.8444405009504408;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.09194490034133196;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.8042068765498698;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.5459248533006757;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.20158512238413095;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.6036553976591676;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.11388158542104065;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.21557546057738364;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.46475740638561547;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.8038753608707339;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.6356408663559705;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.8350444061215967;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.24671462713740766;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.427064202260226;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.7623399645090103;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.9215746561530977;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.9049840159714222;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.8211306396406144;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.43536354578100145;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.23011051281355321;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.5598864797502756;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.26310744835063815;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.3081038622185588;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.562190534779802;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.7215331478510052;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.4717872685287148;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.7235253541730344;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.15874981344677508;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.9086944928858429;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.10785550647415221;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.5854515188839287;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.02935874671675265;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.5735999287571758;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.31209213309921324;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.10988439829088748;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.4893118392210454;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.16470336355268955;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.21684677922166884;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.3832106308545917;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.3943585429806262;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.7149720448069274;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.705805997364223;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.009659443516284227;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.316703389165923;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.4818220706656575;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.8378814000170678;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.19170547602698207;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.4721146959345788;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.9360371271613985;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.8210004384163767;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.7491191693115979;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.9875823266338557;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.33632654300890863;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.8582603421527892;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.050041195936501026;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.5681871015112847;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.9477263740263879;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.07473059184849262;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.013271486852318048;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.8299647353123873;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.8075397990178317;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.5159082973841578;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.2468323779758066;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.33085082843899727;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.915243704803288;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.9767627981491387;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.9143915777094662;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.11269403155893087;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.5199012872762978;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.4979666923172772;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.34562454489059746;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.258079128107056;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.42161152022890747;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.17413845867849886;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.8691999078728259;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.894803703064099;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.9871280775405467;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.02081271749921143;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.010092589072883129;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.27401331649161875;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.9547817746642977;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.3607839068863541;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.5363362883217633;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.12573531339876354;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.6163985524326563;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.8706497892271727;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.45630625425837934;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.5339891307521611;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.5415334471035749;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.4360576723702252;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.9640652842354029;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.6783646140247583;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.7316140923649073;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.1596519637387246;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.85380252241157;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.14497493137605488;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.6404732039663941;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.9969897868577391;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.48381630470976233;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.6587109451647848;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.44796516629867256;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.45336458808742464;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.3061524801887572;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.5732264460530132;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.09924397151917219;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.09088931255973876;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.7058393228799105;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.9214946278370917;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.6181677703280002;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.31157896388322115;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.6694219578057528;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.36324045108631253;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.7004778583068401;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.5380820636637509;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.4113139626570046;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.7407568141352385;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.7450183387845755;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.9526193274650723;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.5501665303017944;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.23945321748033166;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.4394126932602376;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.7828990169800818;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.6824692862574011;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.8609098880551755;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.9252092116512358;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.9106719358824193;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.14604871603660285;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.5045407831203192;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.29336523078382015;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.01144617865793407;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.09257752145640552;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.886452657636255;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.28402508492581546;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.497408430557698;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.48564739944413304;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.3245207949075848;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.5172114730812609;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.4566249349154532;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.5755802455823869;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.7147975156549364;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.16743908659555018;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.8852209493052214;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.8320862280670553;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.15995078976266086;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.5407789391465485;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.6904613620135933;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.5752147843595594;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.4833409965503961;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.2678503158967942;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.9285113245714456;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.4189699918497354;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.1990107325837016;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.8169825691729784;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.3066535892430693;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.2742438088171184;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.2521420493721962;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.1924979817122221;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.11520680296234787;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.48776916484348476;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.1926085667219013;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.9912094380706549;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.7318606353364885;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.16572661604732275;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.13517536502331495;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.984906415687874;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.10343430284410715;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.6670271758921444;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.5011514006182551;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.6922515707556158;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.5748597115743905;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.09959932207129896;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.8846889932174236;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.6702551082707942;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.7693788381293416;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.7781999476719648;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.3576781980227679;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.0668765353038907;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.5715100758243352;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.2097354105208069;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.6416932991705835;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.5615518500562757;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.6602796269580722;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.539407200878486;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.06009051320143044;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.1892628560308367;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.8747767703607678;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.6164820003323257;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.2150143887847662;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.05755504057742655;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.5595712908543646;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.5838752824347466;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.3337548465933651;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.8855848570819944;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.5140240357723087;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.6478985922876745;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.722110620001331;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.6744997948408127;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.5564243113622069;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.8776829652488232;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.012657928047701716;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.3209839640185237;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.36984924715943635;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.31442790594883263;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.5147775632794946;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.5867309276945889;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.9533115245867521;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.8932841829955578;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.9139170569833368;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.5524637799244374;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.17740033916197717;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.38668372272513807;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.45393262314610183;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.10965971578843892;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.754427187377587;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.7165132975205779;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.14472196297720075;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.8779616891406476;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.13227910525165498;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.6399063598364592;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.7035146080888808;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.3889583144336939;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.9948670919984579;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.6744295950047672;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.7169713177718222;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.3173181633464992;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.6270493997726589;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.0760346301831305;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.7365442081354558;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.5007851687259972;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.7029338318388909;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.8377853233832866;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.1806412844453007;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.838772876188159;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.3768371953628957;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.8422914687544107;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.7765419650822878;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.30612824368290603;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.7105395442340523;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.19556327885948122;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.6928096439223737;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.7018335247412324;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.04454359831288457;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.8113618968054652;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.025719650788232684;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.2895995026919991;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.8169483446981758;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.8431262962985784;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.9524801932275295;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.9764880582224578;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.13652152987197042;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.4095526479650289;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.036280424101278186;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.09331393172033131;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.9379620479885489;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.47113991738297045;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.5545883174054325;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.8306245834100991;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.8488929118029773;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.9875268042087555;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.35688017401844263;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.005665737669914961;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.553728261962533;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.48698050365783274;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.6433928115293384;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.10633318987675011;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.9212715737521648;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.7062017270363867;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.7350705582648516;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.10937936184927821;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.11486409557983279;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.8907676476519555;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.3689247553702444;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.016209034016355872;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.6214754849206656;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.481391693232581;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.011865746462717652;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.41767969308421016;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.4703605701215565;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.0009127624798566103;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.6988688791170716;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.5182780192699283;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.13364493427798152;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.2907626386731863;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.9868650208227336;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.11846666317433119;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.6076324626337737;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.3020619763992727;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.640389122068882;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.3096034643240273;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.17850288725458086;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.29552415921352804;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.6023704963736236;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.4096836803946644;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.3854644021485001;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.41524613136425614;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.9283638515044004;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.6721253436990082;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.5271599730476737;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.8052747671026736;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.1830255191307515;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.9302776132244617;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.21781940618529916;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.20343094947747886;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.2468703619670123;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.3681322536431253;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.25186955579556525;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.8214583536610007;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.19718261039815843;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.8967167637310922;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.8065898844506592;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.09203800209797919;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.7595196955371648;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.49902438395656645;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.6661398613359779;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.8223100416362286;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.6064960721414536;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.3582418807782233;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.015551968943327665;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.7967395402956754;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.6079624011181295;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.620765378465876;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.1459015605505556;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.7014591903425753;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.6550337756052613;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.9734960068017244;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.4602898627053946;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.7555690445005894;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.9008462177589536;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.7398080979473889;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.8163335979916155;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.5504468416329473;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.14163327706046402;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.6844322562683374;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.25586099922657013;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.42155225900933146;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.640664967475459;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.1755710116121918;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.42809423501603305;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.6579527975991368;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.9659807372372597;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.4241218089591712;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.03194779111072421;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.14380796113982797;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.2924970514141023;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.20686114323325455;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.4729870120063424;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.7793128844350576;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.39537587645463645;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.25364639423787594;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.6625242629088461;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.7253377153538167;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.8304674171376973;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.18415673030540347;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.13091501174494624;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.5776860057376325;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.612392281414941;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.6944720833562315;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.012238363968208432;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.020169612020254135;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.53122059837915;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.731764507247135;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.37615707027725875;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.5845033230725676;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.10812620213255286;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.768140122294426;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.4060208008158952;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.4092600697185844;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.26071360311470926;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.702515073120594;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.8335042011458427;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.15839424007572234;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.42018126184120774;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.9897834626026452;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.35187455196864903;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.5523860834073275;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.0573019958101213;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.2375255844090134;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.10654899920336902;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.40397750469855964;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.7569817246403545;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.49015040253289044;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.3431706626433879;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.7186164832673967;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.1930334153585136;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.8133782558143139;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.8233607490547001;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.5329309164080769;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.6134833304677159;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.9164951497223228;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.7972121110651642;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.9393228045664728;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.10881088743917644;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.9304676267784089;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.5780318190809339;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.22531309397891164;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.41581956041045487;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.6287870802916586;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.1572615907061845;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.3454891045112163;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.9851170799229294;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.39790952717885375;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.029892196878790855;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.1327837724238634;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.6638674407731742;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.3298324388451874;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.8975537423975766;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.5355071201920509;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.9456763023044914;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.03488899231888354;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.20867710653692484;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.8159568093251437;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.5708490901160985;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.8480505594052374;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.9003521390259266;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.18204129906371236;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.12998359580524266;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.752432923996821;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.2483236261177808;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.1356563069857657;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.8084129155613482;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.31626000977121294;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.6299423410091549;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.7114957589656115;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.8805171733256429;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.39647815003991127;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.6694956358987838;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.028581873048096895;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.31503427028656006;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.12596204783767462;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.5779253588989377;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.6032604028005153;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.9112126510590315;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.19206006755121052;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.12240794021636248;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.06637693615630269;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.8099815452005714;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.36500005843117833;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.2474010745063424;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.03566869185306132;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.6187611473724246;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.3039166033267975;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.5015698857605457;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.02218758757226169;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.47529482981190085;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.10737110045738518;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.5359746413305402;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.17787237791344523;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.851698239101097;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.14091831631958485;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.17544608702883124;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.7904773314949125;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.19354677922092378;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.11858976818621159;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.04734803247265518;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.30189533927477896;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.07582037313841283;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.719911701278761;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.7588046018499881;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.8929258924908936;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.9437446068041027;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.8897762426640838;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.20161368558183312;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.0894343014806509;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.08278386876918375;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.21921936771832407;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.6982890074141324;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.2271013103891164;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.353406791575253;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.2520368620753288;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.9586097509600222;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.14559485437348485;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.9430182320065796;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.6596207600086927;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.25145282223820686;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.9023778687696904;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.2889678212814033;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.5371816654223949;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.2856168665457517;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.2775438700336963;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.5708576568868011;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.6781687310431153;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.14850867190398276;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.24187877029180527;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.43079540482722223;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.6694670764263719;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.1889953517820686;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.6969672269187868;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.5965072221588343;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.9704944612458348;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.7049244707450271;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.020615508081391454;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.9335709579754621;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.10301567404530942;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.6148980401922017;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.5836974747944623;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.6721267942339182;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.05724196042865515;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.11900512268766761;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.37667372985742986;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.22872479865327477;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.025774505455046892;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.19856778415851295;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.9207065559457988;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.33993494720198214;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.30296847503632307;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.25436776760034263;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.5239404528401792;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.2896390587557107;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.7437523691914976;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.9897212726064026;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.858794953674078;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.6826871316879988;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.19951011100783944;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.03376864059828222;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.46558787720277905;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.3181769228540361;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.7719090722966939;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.16108910972252488;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.3906446632463485;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.47154983482323587;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.7762674503028393;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.6101088393479586;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.4693783577531576;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.2717940660659224;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.47814768739044666;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.8607506600674242;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.35485733509995043;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.6824795817956328;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.3579368623904884;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.4383787636179477;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.41081746737472713;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.3572290742304176;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.6146737933158875;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.2709051629062742;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.6387573869433254;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.9705801666714251;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.6973933430854231;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.06974702444858849;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.6863918034359813;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.7819466544315219;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.030650685541331768;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.7999455246608704;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.7574378824792802;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.1447372876573354;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.500363647704944;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.9439200300257653;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.6497404284309596;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.260988961905241;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.08136860583908856;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.16912697884254158;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.6315475322771817;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.9629925244953483;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.619544783141464;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.8959698320832103;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.32757985196076334;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.46769650327041745;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.7692048100288957;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.508312659105286;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.8160486638080329;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.8112384076230228;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.12482572207227349;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.4987235078588128;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.7571407915093005;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.3783054081723094;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.4848980610258877;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.5290354732424021;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.5416000883560628;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.5028749252669513;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.08640851220116019;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.1386211602948606;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.49522351613268256;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.5098285356070846;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.12557457620278;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.3594083299394697;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.22133056842722;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.12583698774687946;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.2804072618018836;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.18378728930838406;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.6961388485506177;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.33436130196787417;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.8074859820771962;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.6612895899452269;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.6078197525348514;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.668178818654269;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.33725138450972736;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.3605246120132506;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.38573066238313913;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.010027058655396104;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.812622758327052;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.3464657536242157;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.8495622335467488;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.33148238924331963;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.23803065344691277;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.859383475035429;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.8108273330144584;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.09024839452467859;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.8384969905018806;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.39470229065045714;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.08692575572058558;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.17337991669774055;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.837824989343062;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.8281107482034713;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.45319109107367694;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.8606188187841326;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.39643283816985786;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.19294276391156018;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.9222073776181787;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.21357035776600242;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.21138471993617713;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.4209533790126443;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.3008762269746512;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.47287873388268054;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.6200322087388486;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.4693980971351266;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.6106416245456785;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.5427808556705713;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.9177128460723907;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.9179999988991767;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.15418645925819874;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.7258833078667521;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.5139649172779173;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.6741385515779257;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.72140530240722;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.4991134738083929;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.6024920446798205;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.7769145043566823;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.08440914680249989;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.02523665875196457;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.24360240111127496;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.4778982636053115;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.6610719051677734;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.5652379440143704;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.18059639120474458;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.6243401595856994;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.8100556330755353;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.5707004179712385;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.03551075025461614;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.7653241758234799;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.7457171243149787;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.1998888833913952;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.26306162774562836;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.4685108372941613;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.07495051599107683;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.21328719099983573;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.0882037365809083;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.7011817800812423;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.24719762383028865;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.0392351602204144;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.24736133869737387;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.0303442538715899;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.1712811931502074;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.738167192786932;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.7444168005604297;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.6113663001451641;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.6561212202068418;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.29048936325125396;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.7119295452721417;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.16086381464265287;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.8198944840114564;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.3413877566345036;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.1539418688043952;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.8704879789147526;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.8600673256441951;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.537950873374939;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.08229163638316095;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.07494084350764751;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.22634446364827454;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.9580743580590934;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.2763830153271556;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.7593102953396738;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.9051846894435585;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.1518207909539342;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.7929338307585567;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.49272509990260005;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.7617438277229667;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.5778820673003793;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.7528576196637005;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.037017950089648366;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.1422857753932476;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.534421865362674;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.9355817320756614;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.8653970875311643;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.018225039821118116;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.26735725649632514;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.8760267253965139;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.06703597796149552;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.7189572029747069;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.20351117406971753;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.8638526885770261;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.07891765423119068;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.9848244627937675;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.7221501220483333;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.6740603649523109;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.8351328654680401;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.9265070918481797;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.027743087150156498;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.7530653399880975;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.12411215738393366;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.43260807916522026;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.27770218905061483;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.29774711560457945;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.0813336216378957;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.37837852188386023;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.5563707388937473;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.036704352824017406;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.9512415553908795;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.19448633072897792;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.7705120595637709;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.48446552245877683;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.8403213517740369;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.8737986281048506;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.8916177498176694;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.4565115016885102;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.7711992207914591;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.7345936470665038;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.7360738234128803;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.745579882292077;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.5995080263819546;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.29288847371935844;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.3256440246477723;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.7398548205383122;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.7688589810859412;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.26286691799759865;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.2838126390706748;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.05686207767575979;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.7952768907416612;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.8974484514910728;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.27152094966731966;
                        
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
        