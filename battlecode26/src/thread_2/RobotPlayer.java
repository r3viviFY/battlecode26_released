
        package thread_2;
        import thread_2.*;
        import battlecode.common.*;
        public class RobotPlayer{
            // Static variable definitions
            static int moveCount = 6;static int turnCount = 0;static RobotController rc = null;static RobotInfo[] enemyRobots = new RobotInfo[8];static int enemyRobotsLength = 0;static RobotInfo[] allRobots = new RobotInfo[8];static int allRobotsLength = 0;static RobotInfo[] ratKings = new RobotInfo[8];static int ratKingsLength = 0;static MapInfo[] passableLocations = new MapInfo[8];static int passableLocationsLength = 0;static MapInfo[] visibleCheeseLocations = new MapInfo[8];static int visibleCheeseLocationsLength = 0;static MapInfo[] visibleDirtLocations = new MapInfo[8];static int visibleDirtLocationsLength = 0;static MapInfo[] visiblePassableLocations = new MapInfo[8];static int visiblePassableLocationsLength = 0;static double[] mapEncoding = new double[81];static double[] robotEncoding = new double[20];static float squeak = 0f;static int kingIndex = -1;static int lastRobotPassSize = 0;static int lastCheeseValue = GameConstants.INITIAL_TEAM_CHEESE;static enum ratKingStates {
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
                        return 0.21081227087415755;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.023399151396006346;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.8079354208894074;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.8584495950490236;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.8712730132974684;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.5388167968485504;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.8606715414207429;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.5495938719250262;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.7046336350031197;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.07301050168462098;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.7287615220993757;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.5414333629887551;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.5173136224038899;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.3061006588395685;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.4698956860229373;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.6293701254762709;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.44787286245264113;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.9612991632893682;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.49424776365049183;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.2971607868093997;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.49190457514487207;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.9066335838288069;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.6767550744116306;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.4491062080487609;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.18092576880007982;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.9228160195052624;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.9283084413036704;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.6895907083526254;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.1578337480314076;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.6408340805210173;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.2269371880684048;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.8585400481242687;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.8186869905330241;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.28688799194060266;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.3411545059643686;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.5447117276489735;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.3907691079657525;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.6488593500107527;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.49928699363954365;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.30129147809930146;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.6740297307260334;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.06888953456655145;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.26549123832955956;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.4804529962129891;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.4753234290983528;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.4159300026949495;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.20880217431113124;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.11382822250016034;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.4246354540809989;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.0929203589912504;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.5134285239037126;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.1274899949785322;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.06607570359483361;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.28364457725547254;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.4289208403788507;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.206376621266827;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.6747526007238775;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.42325287451967597;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.9002873494755477;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.45460283500142395;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.06689308234490454;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.8250819810200483;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.7763221641071141;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.22399068414233625;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.8027369505725801;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.07616914878599346;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.7778172714170069;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.415726613253355;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.15657047810964286;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.7897312801796943;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.8660521807614714;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.4557126145809889;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.5774637842550874;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.21605501882731915;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.26264955615624785;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.5184848438948393;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.17931516584940255;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.10240622516721487;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.12344733183272183;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.7134995493106544;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.32213322655297816;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.1807391771581024;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.2766762843821198;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.7435259560588747;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.3632760599721223;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.338489182991907;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.23413020186126232;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.3895017630420625;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.18765660980716348;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.47810612712055445;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.3550321639049798;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.018239261582493782;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.5650234934873879;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.6149176834151149;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.6742230288218707;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.8824215056374669;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.6469373267609626;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.9588314206339419;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.8427246955689043;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.6789558453019708;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.8074252607766539;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.8834367657545954;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.6649721986614168;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.9311933421995491;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.36030293302610517;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.1326756370253861;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.30531342909671366;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.8343756806571037;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.6135119632817805;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.9353334179613739;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.23280716384761035;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.2234171552117914;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.5554820629768074;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.253886811202392;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.5508738225325942;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.3823626982048154;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.06672995234839618;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.06352654239162803;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.954146197065711;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.8400263532530516;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.9869615256320685;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.36784127121791244;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.4839198035188019;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.9993534206878394;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.29593100026249886;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.5635893989820033;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.675088097108528;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.2219470706768334;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.5221496988087893;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.9518968001939356;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.4955487970728427;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.9393907538615167;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.5998526075854897;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.45690377056598663;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.7990198875777423;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.8714447543025017;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.22082961513660848;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.1936934948898852;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.011849218513816595;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.1488129934296012;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.9932417473755777;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.06271775788627565;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.565781757235527;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.7461584839038551;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.8635012120939791;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.1130030460190028;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.9725924383383244;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.7472938564606011;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.9602936410810798;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.4811116592027247;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.4253925788216293;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.4582471805624664;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.44384431513026357;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.14112367550842464;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.9942376986145973;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.6987947672605515;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.7547603107523173;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.9845280565787107;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.005204804008826613;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.40889224340207875;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.5199188825208694;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.8143188974354416;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.09457290545105934;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.7148847007192671;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.710556120146066;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.23366847704164684;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.6222761392127723;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.5721165596041828;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.7458795343991369;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.2265176228247583;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.6929176307749003;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.7271779736038297;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.6005927987862378;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.683849286288023;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.6046039927750826;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.46778459288179874;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.009956624591723084;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.4811364668421447;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.8055147090926766;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.11141364905051887;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.03931219480000436;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.36279563256539404;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.44441915792413056;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.024058196926489472;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.8006592455785722;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.24462733953259885;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.8985767145641148;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.4749608486890793;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.21392921288497746;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.6430131201632321;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.3448059188667685;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.8327296078205109;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.6872256097849458;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.6236002168152481;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.11060131038539112;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.679549629567191;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.33173078089021146;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.11738209472969174;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.2317819686140865;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.5561751704663038;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.005781098734587431;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.24627805035561323;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.28734274860471487;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.66221037437208;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.2937588836066425;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.4324043553788215;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.6307543946895748;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.7990372639615089;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.015641825972124934;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.6847262016963214;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.01820153370499611;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.6914349179714918;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.846344129415229;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.7320556922350079;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.3002202690113336;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.16614407231099904;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.6788540652487427;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.04922932479530573;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.49058314017020166;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.5523303360678256;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.04720595199614763;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.014290696009993553;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.1719219966325909;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.566000149352476;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.5178304028231651;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.697469326434657;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.3858677037060261;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.5559380755294114;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.13593123038299382;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.19454891490750015;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.9763259496539831;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.6771603159140795;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.9865790654439479;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.7105611287988722;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.6075365580618382;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.5355287210550159;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.3690506143029779;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.8691086026374251;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.5365705275908113;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.09328339528292418;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.43676140648312867;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.42356874397955835;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.8092413290869445;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.5211478131823242;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.20900986925698817;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.429301229538396;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.8786203472409397;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.5848901744466275;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.7416980238631368;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.6767973157111555;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.8839430115185678;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.2645707889460027;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.9559170959983021;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.8085945819038898;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.21480450429953635;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.9633436445146799;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.9288554089143872;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.16642491123639047;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.16361528169363737;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.542159877019003;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.6513957686256617;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.4329984481446445;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.6001888089813292;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.24485221318900585;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.921906276140362;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.07600472844205797;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.15449564973823726;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.26790711656212807;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.11559300473891199;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.41313349502161145;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.7576930052600801;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.45039593521505594;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.2847517393529415;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.4826788497157395;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.029399269027635455;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.8805042940657586;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.9629683126695454;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.6715517609845847;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.3581851916387677;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.6822330851573497;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.3899859501980245;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.3398056053556502;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.7094944417476654;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.21255150507204235;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.0970718723256141;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.06430819281376898;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.061861632158979774;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.07910416694357991;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.6991020701825619;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.2776310828048736;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.3359424734953791;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.8343489058315754;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.6693693085107952;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.633141334168613;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.10418393253348768;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.46537553053349257;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.04711311892606318;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.23249480687081814;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.36530607426539063;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.1145822461694479;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.6025090967305005;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.880399732850492;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.7666878353338689;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.9536102497950196;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.9850428604986519;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.95773567375727;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.21520996442995965;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.10641609481535852;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.9519779039546847;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.29988280893303454;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.8970396283548325;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.12176554347388446;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.03710409952327609;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.21271941787563264;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.30146496556699276;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.8233310705982149;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.920660741860047;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.3508352709468454;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.30989284277893603;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.459237658418715;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.5199288809671998;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.6492550582624972;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.060398844070732594;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.653297504177317;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.2865092733409256;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.6057248611468822;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.8461553938686848;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.8173749160487205;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.35618918715044856;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.37020529177971184;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.1395043965894729;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.8617077230010182;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.721838291734457;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.38768023275770247;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.7501216761302203;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.9240928692743182;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.2912754565477371;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.5464145794976503;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.5268292361870408;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.7778446639422327;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.5583811430260539;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.5446863432880491;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.305614807177335;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.3497935817576945;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.1646282570436597;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.5572156216949224;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.4890656052157283;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.23210559762082994;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.49633066775277257;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.631685197353363;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.6992821735329926;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.1089800032787025;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.06417468725703657;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.01955501176416874;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.838799525052309;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.715228131506592;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.5216853064484894;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.7996449377387762;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.23456267011351883;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.08135946816764772;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.7010967191308737;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.05753010464832187;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.4687511185184121;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.03754797927103937;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.22678066091611981;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.7044999459758401;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.9214717105496675;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.8070118222385645;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.5100044540595263;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.22783710760995746;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.42738880799151957;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.8476437462959439;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.7888752238359302;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.515559246763587;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.31829776032827795;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.08872785768471658;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.6519428018946201;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.9661249404307455;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.7141654037404805;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.4173939609900117;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.33440143638290465;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.24895740300416946;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.7260636473074555;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.2086041287984699;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.5130436706822366;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.07174792047590017;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.7437449744902551;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.72839290718548;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.16983519005589187;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.5811022347770631;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.3104000356979668;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.9913443687837571;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.4589501968584955;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.6272494799923152;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.5077783255837858;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.273639953462407;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.17396188993006945;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.9553711200132966;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.678780147107318;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.6363064204342663;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.34770280844531953;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.5841355142183602;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.9799967422150075;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.064460241002962;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.0391520916018635;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.8585923837963492;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.28526568808592856;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.9320764699950814;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.4856820460408926;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.8793992605060339;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.40853277826681733;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.035763313760980964;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.9833428531419486;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.36658607539720833;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.36848236969672143;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.029069736367091537;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.103466572239995;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.5623453634325415;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.7505274431314319;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.839610364753753;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.30824532569386065;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.06772311986424029;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.2342001257929951;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.6173734539188445;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.6635689758695662;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.7767383602913469;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.446112408535555;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.7644058526493609;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.7232252294197679;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.07910998188890517;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.5499989744275808;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.5913192671723664;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.8512461523059756;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.5270856728311628;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.3004294589627534;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.5775596932508051;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.784278045874089;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.8549725445918739;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.3350122047122568;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.14446373330429196;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.26125715021044016;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.18377182306721807;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.8763862634077668;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.7782916591968387;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.19113425770774484;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.45730409817770123;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.4499995969235897;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.8159908100496978;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.3312535253353417;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.11369562451727688;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.15789961349219084;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.24456301424652338;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.8474898424465209;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.5190370106138289;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.4365557061973959;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.20774983917362988;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.7060614097863436;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.20843692892231047;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.008423072751611471;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.7888760997448117;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.4900465754326433;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.8167905251029879;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.7675006811041385;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.1083912244066596;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.8218464755918831;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.7685851494316012;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.6851458577439189;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.9031818329822272;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.8385771682951599;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.7367126625031233;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.2393288144376129;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.15753345331177115;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.03786759776994586;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.2157233776524663;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.086396265309304;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.9867371101863682;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.2366105888504535;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.5526982331648469;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.2606103632133454;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.183810209389776;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.8545060656033456;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.8356301633175462;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.11071035778149962;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.2713376733008772;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.39152874145656824;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.4161446893122047;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.2173102619126439;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.8152126462664455;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.6942745631095022;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.8056663433089852;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.0730184568092227;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.3613412296399474;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.8147231137845665;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.516667949501425;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.6172855291515589;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.9838716150261462;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.37319456576369703;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.19986216351389885;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.6356429087463766;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.0025219034869223833;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.3165473290719092;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.46724060946144164;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.6364876988809556;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.9455905733630061;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.04118579486384988;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.496288109337911;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.6116369755472988;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.25911250547505915;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.9358247637283057;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.8434264757670462;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.3173470227047801;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.6300149399321526;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.14518623240292072;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.021801268914714456;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.03713456727564335;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.6830990388989449;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.022479563718661666;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.08759927237406373;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.6840264615602791;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.022790886228904128;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.08722874382510781;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.9393299859948456;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.9340192072559148;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.28941751434467733;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.6212010472081602;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.4963049702346325;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.11726842098869383;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.7308619469404221;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.26464393688365817;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.6387005944270641;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.6254587252624333;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.6460627019405365;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.38956775632686913;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.031309291953220963;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.9475410031154752;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.42016666987910867;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.9282852546311915;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.9065925874747336;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.46492180367931724;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.35904577537439764;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.8341673193499446;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.9487127969041467;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.5959871360100806;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.4623601152561605;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.24189087725244462;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.37163953529670835;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.9922412184532732;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.801173149375245;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.9787003558594733;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.7094882677774876;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.7045360621996224;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.08410469745285809;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.4347406020388007;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.17195686558261514;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.7548346102703363;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.134121501352638;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.6447195212822407;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.4521208694204688;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.8024605417158455;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.8496431722305715;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.6603289952035993;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.9162502458784729;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.02852129377424717;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.974329647840932;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.775361887877807;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.057560995453968644;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.14161103800870478;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.033585806377232075;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.9795576080214232;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.08473163330927491;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.3921074466779828;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.5261066355742514;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.8245153666939586;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.3250482415314764;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.8088479118887335;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.8892204202711582;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.9513964517973363;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.9802429208066314;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.08316835481673479;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.9872718576807529;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.3196618431247771;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.3030740041285753;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.0026609008200466633;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.9423160110600293;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.6446301816031337;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.07068139780312777;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.8126029276754707;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.5852387670893222;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.43762042839080095;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.5886653121560812;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.29021606920287013;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.8373126650694758;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.6301348598208278;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.7877943268977106;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.30005219974555075;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.4376100122462958;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.16686167591251433;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.6906328881159425;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.48059461591765285;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.4094530597794801;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.9788979820441455;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.26994813908822834;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.4902634029276669;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.3560059438459575;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.5368929766118526;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.5776732414960861;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.6353385869879276;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.18965910910628736;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.9499916611239314;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.39244633610360324;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.1384890922345221;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.04901034408248961;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.22287549311295152;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.9232095335610211;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.9123609671369195;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.5483936844393611;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.10930880391970277;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.9753804847132415;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.01627910020761192;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.04207687615416944;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.09357107523828745;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.3828335830476135;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.28795351809822023;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.8100103607866913;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.6548096891492605;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.6494549463968724;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.7515331089962274;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.9962941999547184;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.9657985048834234;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.05561381462030113;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.6920169461518526;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.8421157456468791;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.8580961497500539;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.19244068791158497;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.9445342882536352;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.30188728123903275;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.561770619591698;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.9982791875954717;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.24241939675994217;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.36982267955318093;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.7028103761840612;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.07713558850809932;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.3372108924668282;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.4332725068088621;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.054691453697159886;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.13904160726815462;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.5541815818287432;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.9988882124889642;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.28370687924325466;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.3383224483113736;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.9472380499355495;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.6425476795993745;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.3684622375294566;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.0009172926656901836;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.19149021059274673;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.9011531823780388;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.9364335981663316;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.9155690344050527;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.10846248595044017;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.594656974542886;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.22149931290186942;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.8647796153090894;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.43135859770700336;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.5955454821232706;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.8662135957274586;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.9824982720892876;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.6074035603087395;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.3614604570902884;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.7880891137756407;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.5871579146478325;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.5268387396354228;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.06589811481535435;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.7096924872603267;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.4469464593566954;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.008627203991636634;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.414857275551185;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.9609471985604614;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.7695008276496083;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.3350476361811161;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.8983561350032687;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.32788393925875425;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.6757807740941644;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.596678416011855;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.2335376194678247;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.4110244063194841;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.8153762712609023;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.2709663228597492;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.6612888379022479;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.465438132872805;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.8721104913856834;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.5390201038680971;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.5279606145340949;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.9759330989327282;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.1650774006266147;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.11550239939242601;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.41709560062736273;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.045019565150141716;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.9486836500000209;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.42666098987683654;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.26285694260150194;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.629444622201845;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.7377564539201558;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.8766823990736157;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.5008580160792917;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.5596852144226432;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.7839028614107519;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.3690444198437035;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.8405775327701122;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.060576486866921186;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.11167085776105523;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.7855439349077642;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.8438616716302931;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.10456729447469115;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.43151736026629806;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.2945697058457881;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.4281901391223073;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.5565401811618358;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.6631613376084715;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.7636841733474284;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.07511300221085548;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.7236856801901013;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.8436271836981177;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.3617801375221461;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.3911880780942738;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.5461759220343083;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.8931849354412407;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.24990290636196733;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.5743512329645455;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.08614040934480727;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.2641866693738848;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.028539108810946345;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.38807705976068974;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.21325582615099847;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.41994177806191146;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.8665420059114695;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.3492547092027962;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.8715493502095342;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.6666230871342123;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.7187341281678528;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.47391863400116563;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.8105173860676587;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.5485279853455722;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.646572791505605;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.02863409952260554;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.8375262543559074;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.045613150810822845;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.9503539144061506;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.08801084547303617;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.7932654467877001;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.7216995069757104;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.03294324246235192;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.2741052664350718;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.5673148219939321;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.03678242792375386;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.07453962578438222;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.7879328993149102;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.1549869051668793;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.5995218316093087;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.07604211731813848;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.7500590379349887;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.3408848075196147;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.650594802107662;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.11786149744875729;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.8430701880715787;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.944385776296258;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.44058725400827825;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.9429841828532517;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.8542388025671244;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.5113487832713872;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.12534480495378375;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.9835020918399096;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.0982590785715729;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.3647550225723535;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.5201266563963145;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.45825996343046427;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.05551524925976992;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.8722989573143423;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.36641451832838356;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.6658901111222804;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.4247604317497462;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.21490246639586985;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.6723935003392398;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.018237712094560266;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.8343349110800773;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.8621193449944258;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.9471060677897185;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.19639673572964966;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.8780528409406543;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.3695655483752489;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.4566308681387454;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.8174934431444854;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.5205348550807685;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.6682737274095416;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.9144066956359893;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.06276218802668154;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.7138433365616947;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.7586612852755934;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.6953569524921477;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.7699802902061492;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.5862911213189363;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.9939795988611877;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.665123678278178;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.1393162664026022;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.821987766539678;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.9246198488399386;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.9731310729403049;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.9486944237723947;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.5825217347592115;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.8843836889136583;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.3979233808349818;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.37032670876942575;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.6303250698838383;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.36816850677132607;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.7654108668211848;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.6172944977879524;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.10463531478308141;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.20005019917152822;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.9471418156754225;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.41585871600545943;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.7994430060498416;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.3627343950793147;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.6607920327223837;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.04293089173734188;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.2730564493685961;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.17450020252726972;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.058687999844551086;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.17046662862412632;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.8964916612021625;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.356684825848788;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.5322240761015564;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.535585070727393;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.26507958536967635;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.029929529642686248;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.8040563985705376;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.32198323821648955;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.2694522126112133;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.5258635722566396;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.5877756644040346;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.04820884531363845;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.49523981963284314;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.10737676289863884;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.45177631289698184;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.18381261243484914;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.6978493416681886;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.9172788425348699;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.7840378219261765;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.011077468050643802;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.7619256603065878;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.0920284993480891;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.3133585702162236;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.10840055858716369;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.15464607486501336;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.21506562642753124;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.2884180722758174;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.8819687617942691;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.5316592222079635;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.9852991516236216;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.7231910733971745;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.5859235804527998;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.14227955671958625;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.04154778039082885;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.0172984441742301;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.027613088954240084;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.015192697057500482;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.6632098096888512;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.7374819440301508;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.5379692600108683;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.26779862050898373;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.9656395763158798;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.7167990072630346;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.362374798161909;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.24302244395948946;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.6258099598344415;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.28860611910931766;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.4982161456719041;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.9484695149585605;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.8579567666165531;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.23671084525994956;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.09567046561278403;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.7740741984453052;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.39935145783238113;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.5810808793175966;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.8326552608050406;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.2334403577260673;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.44823830923996866;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.5052258688956499;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.004977693781256676;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.17434798227623105;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.4196843111421913;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.7547817395534366;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.1872752564959228;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.6360346837900579;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.5395880225114524;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.3700782221276313;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.6276221198495477;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.059456077171489596;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.6148063358850777;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.3027737697120756;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.2645221361890435;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.12694420316256583;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.9912783764302731;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.6761345921549946;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.9504567664116621;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.7659088259097189;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.6279393390286714;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.08065720205195248;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.3572509242221713;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.6118715617340058;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.889523470774293;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.30616429168730974;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.3932445056270808;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.7809880743734539;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.8939836018253118;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.7258355512749404;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.39086669543758035;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.715133675839752;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.15908570447936654;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.72795016085729;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.983949726447463;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.9782040638383478;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.10690141865052283;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.045237861573696136;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.42487176577560604;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.09035292081534863;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.9946484453976154;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.1726913657039404;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.41957843443378806;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.5599067830480635;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.7116497815586627;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.5607102680951357;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.3783890027552843;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.14235504250973463;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.5754192320164293;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.6761472849175334;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.4781990945339203;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.7762522210832685;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.21794096822850406;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.988853179384023;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.2424095517490059;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.19515675981529057;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.3805918167345226;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.21916371048428118;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.15922313556075096;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.710731856059283;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.017100590281188488;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.7550420563202351;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.04541279771365225;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.7336760794278234;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.6337627789471298;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.39648942230269313;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.5446599035058171;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.5012831471394747;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.21727093518711627;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.2735642429906875;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.6417364240624011;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.6464415539521724;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.4958017119206488;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.6165693341754377;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.4997985267546028;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.7027057704981416;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.31658576033078134;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.9572529254946858;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.30210959794931114;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.5100193007383496;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.15221983497031033;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.5776619156822562;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.034002626314759254;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.47041310579515994;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.8873043754138052;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.8136626991908997;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.4242328037507832;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.9976958457846195;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.7323334964457899;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.3419849490746856;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.5598808508366346;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.9492676325608045;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.023358039325103164;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.47900394001044333;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.7712806407362223;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.312352895969525;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.21721324790269136;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.8941537193022668;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.9615151979960501;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.9207470079418272;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.5938918883912265;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.32356458925642073;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.508991114795208;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.4060258544050157;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.32998565258458257;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.08699198276735842;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.26140823191963136;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.2768173054791987;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.4827655889093876;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.8987883538939059;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.5678942971862853;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.12850990844890475;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.2691669911146164;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.3594661671668291;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.22243860643357038;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.622017574030906;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.02009621076285839;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.838684760266915;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.9204725599847734;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.7577427672222257;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.9336800831370056;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.32870242837816477;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.2556730874348432;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.7654424267821014;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.5636116676032543;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.038320337887853384;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.5967248412780464;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.02471308223903179;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.629737279843539;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.6682372244540602;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.367460630601272;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.942536017159;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.5446298525203019;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.675109502626583;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.09305223263800144;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.3316602730192244;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.8239574765320867;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.6327824553009123;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.6112836943939328;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.3639864046126604;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.5403679166920483;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.6598145919851959;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.7936796171125025;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.6562113452237099;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.7134083332493901;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.5040036898571998;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.5786019251681864;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.9417673849966377;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.8850211526732892;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.06609345157630742;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.5624042444396764;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.5479094060137868;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.8304995119106025;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.30784854921512306;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.7000904644373804;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.893890566425398;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.31445220625028014;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.5543931110296398;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.7009983737953007;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.5577771258540452;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.14994782069697976;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.9769090344198048;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.3755861248355359;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.689953557215631;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.8524460264015943;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.30436189169995487;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.12355634826235473;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.5768934928346425;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.6211385771166533;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.060989684192463756;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.4065389467868954;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.5669771244283766;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.8012926410883665;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.5245136397425085;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.20736689306795597;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.5120094213634729;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.36074081459082663;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.8883286672644317;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.11213748599402606;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.9724938671570271;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.5468934429809451;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.19211963075213134;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.6540240917820483;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.4335355891380459;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.7620371957309544;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.8947581173852086;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.40360663505271077;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.4424756111111492;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.7328626338858157;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.2921047443524003;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.696107909316197;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.9035509268287569;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.9651567691471428;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.8816259864252061;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.4954254131298512;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.9689454280305654;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.5094669945538044;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.23251956584863365;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.12507274793460965;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.3667241893708706;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.6847608634270728;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.4502540649846196;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.12307287356816232;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.8242935002781451;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.9197335713542998;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.6997733237221837;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.7327528432942927;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.2777034759055823;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.8132853351999074;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.993506943108514;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.1733435275964439;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.020453012082725763;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.37013034615665674;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.7063065222464502;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.5307605743873864;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.3767813388258219;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.7262573803309351;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.001057616900652647;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.6749103476759046;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.470785393146798;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.603345601586625;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.7727633307222277;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.05410146969370544;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.26079850643873215;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.7875471094157547;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.8822893518954515;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.6444584529381245;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.3914145063608885;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.38335083960555494;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.7528246298898011;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.3651361302472651;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.1719483530614525;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.5756187255028635;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.027856839587911963;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.31472611823119223;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.8348633386194706;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.004381945822387934;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.11741781048476696;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.6062094159424305;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.8378079796675593;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.6118514314293861;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.3016488761641085;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.28139376221224666;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.7163483505137265;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.2536556252744049;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.12146642105653882;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.8791960154194385;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.1135713760741055;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.32244269317016006;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.16601573769003153;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.7314010967966169;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.6070309085771441;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.7860236414708197;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.9312194113153964;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.1526893184054643;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.40567608969286084;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.9789462264161557;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.5756745040416718;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.9416360394097865;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.17794684460386634;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.27781095122918487;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.15951812081038952;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.43253078148700297;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.6380475328769535;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.15437944303266704;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.10551263252273202;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.6598173987586051;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.24670998402871192;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.7345023446250707;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.005084991455078125;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.4829395725391805;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.21435395418666303;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.08037331094965339;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.310142659349367;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.4537483456078917;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.8726775969844311;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.774121941998601;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.5141663937829435;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.8841751038562506;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.8048437626566738;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.14749928680248559;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.013300876365974545;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.016800030134618282;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.046600052155554295;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.547610358800739;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.7099052390549332;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.18360167276114225;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.35980912600643933;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.8296454511582851;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.7490124413743615;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.9575428497046232;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.7212472807150334;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.688033947488293;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.6403848088812083;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.050932188518345356;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.7865547894034535;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.17744597792625427;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.9880441918503493;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.9200387389864773;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.7951654372736812;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.36391767184250057;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.5744765414856374;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.7803180459886789;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.2479308487381786;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.031259828014299273;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.2789536283817142;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.5169856213033199;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.10942874848842621;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.5979115003719926;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.9666965787764639;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.09193883510306478;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.302888753823936;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.9346707125660032;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.47480239253491163;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.14136168383993208;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.8376234534662217;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.9685700160916895;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.926677604438737;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.026227862341329455;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.5433263971935958;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.3311322305817157;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.8833848019130528;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.1993034495972097;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.4086676179431379;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.8858581390231848;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.8039402274880558;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.6388679842930287;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.48275957396253943;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.595063982065767;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.7044638223014772;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.1343680932186544;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.5253413610626012;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.4626711271703243;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.5570212651509792;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.15636155265383422;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.5944373961538076;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.9494253776501864;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.4762744626495987;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.8337006813380867;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.40144989802502096;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.24582833447493613;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.819566935999319;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.16429092129692435;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.6901081937830895;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.8011362764518708;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.25453123007901013;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.19881507172249258;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.4400795381516218;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.08439241861924529;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.8320203116163611;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.9743659822270274;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.9505797922611237;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.3317764450330287;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.11796139320358634;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.8924326747655869;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.36336181382648647;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.5286731054075062;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.05816235509701073;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.6816768171265721;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.04968788870610297;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.5195324507076293;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.47856754227541387;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.1986892898567021;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.599697119789198;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.12049347860738635;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.19104579114355147;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.12683301884680986;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.23877495131455362;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.5742720887064934;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.6133756169583648;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.6551019831094891;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.5657699075527489;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.9073751063551754;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.6618886131327599;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.5430735882837325;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.6331880043726414;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.30175356613472104;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.1556632937863469;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.6312967878766358;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.6315249633044004;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.8964054491370916;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.3716828397009522;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.9193188222125173;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.6860413779504597;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.33106849947944283;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.9168395437300205;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.7688645543530583;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.4789727642200887;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.03483223682269454;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.1867888541892171;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.5245440665166825;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.20524506270885468;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.9545352959539741;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.42801793408580124;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.04294594284147024;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.6408368200063705;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.2633705872576684;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.9390035686083138;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.7638842212036252;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.07087534759193659;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.5323266971390694;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.9229507385753095;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.07426548120565712;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.8941266050096601;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.015908448491245508;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.9697658012155443;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.830500828102231;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.6795824454165995;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.41841619671322405;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.3979310893919319;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.018942651571705937;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.9493824553210288;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.5968175355810672;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.8698738373350352;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.6814252506010234;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.6558892000466585;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.8838400202803314;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.23376042186282575;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.8284692680463195;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.09376512840390205;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.6420707143843174;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.873428535182029;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.46591329271905124;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.16322733974084258;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.3689991452265531;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.5953822715673596;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.6362412765156478;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.6833455024752766;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.5350286345928907;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.41132834856398404;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.8895461664069444;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.8649496617726982;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.4512497615069151;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.06118618953041732;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.175833331188187;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.5613386770710349;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.010399330407381058;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.43352511362172663;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.15508133172988892;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.8030287071596831;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.5834459094330668;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.30191454058513045;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.8696086702402681;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.6277310599107295;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.6144609362818301;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.8510907464660704;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.8115716848988086;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.6201716896612197;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.681360631249845;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.04106280952692032;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.3498280954081565;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.42739248438738286;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.26497357175685465;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.9014915600419044;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.7859155498445034;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.8754806648939848;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.7373009603470564;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.3827240604441613;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.866633708588779;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.5368751781061292;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.6723030132707208;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.991411000257358;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.7311195677611977;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.3272748631425202;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.8833661307580769;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.10627055377699435;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.07485457346774638;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.04301423882134259;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.20881735580042005;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.7691751620732248;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.48872855328954756;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.005288613261654973;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.981898392084986;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.32768772821873426;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.8690885254181921;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.21687654638662934;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.8217353434301913;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.11825762549415231;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.8113530133850873;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.5046194472815841;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.8240905858110636;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.10587547207251191;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.804079124936834;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.7345940999221057;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.5202742570545524;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.3355130504351109;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.5797451753169298;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.33136139740236104;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.46409353893250227;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.16306282812729478;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.789239643374458;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.7981797710526735;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.1055004158988595;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.8435033238492906;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.24583975761197507;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.15162681019864976;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.5149676573928446;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.2563176518306136;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.8317389562726021;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.20748699945397675;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.9575475133024156;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.5433118995279074;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.8920389504637569;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.13992968574166298;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.29714761837385595;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.5464397065807134;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.7305411626584828;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.5052303357515484;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.24867411167360842;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.32656896975822747;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.10695950360968709;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.6486555675510317;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.6652444954961538;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.8051952249370515;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.7982292303349823;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.12122793891467154;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.2601234179455787;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.7809834950603545;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.9560442625079304;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.37123130029067397;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.707068479154259;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.7321738547179848;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.6147265234030783;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.4566437064204365;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.6884784495923668;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.2566619389690459;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.04728992283344269;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.15099998004734516;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.16412903042510152;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.9576555266976357;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.8519308737013489;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.843991412082687;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.6677799932658672;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.6180525524541736;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.3964809379540384;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.4740376763511449;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.9855809982400388;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.8007790909614414;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.6720635739620775;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.5724223463330418;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.22777403239160776;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.6395128881558776;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.922462610527873;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.9866977308411151;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.7251331037841737;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.9938075754325837;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.6026487131603062;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.0654423413798213;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.4883037921972573;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.8542769160121679;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.24691980867646635;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.7496828865259886;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.5854126326739788;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.9857237876858562;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.2219164257403463;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.1782739849295467;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.6583279455080628;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.2651331501547247;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.6812715374398977;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.3426742770243436;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.06785104889422655;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.905655705370009;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.2996696187183261;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.4739344378467649;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.2786055104807019;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.02253176597878337;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.1408379974309355;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.6200141028966755;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.7578302635811269;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.9539414369501173;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.9642326605971903;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.16683791228570044;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.7173445606604218;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.22475993819534779;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.09901123796589673;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.1933104523923248;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.6322042883839458;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.7174773029983044;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.8430429592262954;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.882320826407522;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.285582595737651;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.949411170789972;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.9128113661427051;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.2718645054847002;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.011818270431831479;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.935069766594097;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.29638969991356134;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.03714384767226875;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.0599776275921613;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.07892800681293011;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.982369237812236;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.34634428401477635;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.022325875237584114;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.6738689094781876;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.7388043985702097;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.3623093601781875;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.1673427859786898;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.24287529103457928;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.5508872577920556;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.6516103851608932;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.3012664052657783;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.6786039276048541;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.8552727224305272;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.8273828644305468;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.3174851562362164;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.3542070316616446;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.7028063258621842;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.2596753812395036;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.45952697680331767;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.7505842833779752;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.07597005227580667;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.5328989287372679;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.575602276949212;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.32995840068906546;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.3743908191099763;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.2657351272646338;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.20657120482064784;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.3093288999516517;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.37981663923710585;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.17080669989809394;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.8845015668775886;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.7272055491339415;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.22713226918131113;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.3542389643844217;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.6943158360663801;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.5291802657302469;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.42128776013851166;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.11979180458001792;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.9414303207304329;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.03797705308534205;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.4981418491806835;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.327149422140792;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.27174926409497857;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.7056619981303811;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.08636166900396347;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.042381318751722574;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.00980720715597272;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.7442702716216445;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.8459565043449402;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.3995133501011878;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.4679751298390329;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.26763019035570323;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.11591646983288229;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.8624421514105052;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.023158723022788763;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.676504319999367;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.7093866039067507;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.15926962764933705;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.599539167014882;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.8880662946030498;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.3156051526311785;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.7412991761229932;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.8293248096015304;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.24457339965738356;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.1206967830657959;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.44526377506554127;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.3054516320116818;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.958388032624498;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.6554130497388542;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.5714390743523836;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.768721830798313;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.9840151290409267;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.806965562980622;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.05469806515611708;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.44292580825276673;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.532792431069538;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.7753530347254127;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.47808422870002687;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.209095009136945;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.989525593817234;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.44978936901316047;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.6746551799587905;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.5028830389492214;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.028247182723134756;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.4262456581927836;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.8949797300156206;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.8428536634892225;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.04883201466873288;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.519208715762943;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.10229524224996567;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.6621492167469114;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.7384364961180836;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.8595930221490562;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.4530626507475972;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.3799925404600799;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.8228782447986305;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.31868889555335045;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.6447898177430034;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.37457406846806407;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.7209174144081771;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.14098100154660642;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.9978273436427116;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.5724580043461174;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.6483806865289807;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.06146605499088764;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.5233227130956948;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.45236422936432064;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.04284799168817699;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.3680625061970204;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.6152178817428648;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.7349162702448666;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.6508871987462044;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.23459548084065318;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.32299192645587027;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.9390646403189749;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.5978937388863415;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.3307497799396515;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.10896029812283814;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.6705774813890457;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.4189455574378371;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.4826514411251992;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.7970109099987894;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.14101045671850443;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.5313857023138553;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.07597274030558765;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.16618670267052948;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.2814025338739157;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.37326964107342064;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.3119643214158714;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.37517122086137533;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.5335600699763745;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.8314919432159513;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.23915051040239632;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.9232704874593765;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.8197392360307276;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.4426720105111599;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.9107994937803596;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.08657241449691355;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.5437553322408348;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.2257495888043195;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.5193988678511232;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.2926506195217371;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.6518798295874149;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.8433898140210658;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.08836824377067387;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.571711223339662;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.9457514400128275;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.5334761186968535;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.8926371161360294;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.8877676168922335;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.1622306543868035;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.6589682155754417;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.6832895292900503;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.29092205641791224;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.7802423473913223;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.15566196665167809;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.6437110702972859;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.4236185643821955;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.8455073381774127;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.8175650727935135;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.7887045321986079;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.7597457335796207;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.2978928959928453;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.4446678797248751;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.712418322917074;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.13040088466368616;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.5483566764742136;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.7656234954483807;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.42492350935935974;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.8608676840085536;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.6935779035557061;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.3031022872310132;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.40813175844959915;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.4488996013533324;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.3618209164123982;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.3828857431653887;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.07008885592222214;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.40439454768784344;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.3428466550540179;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.25568148237653077;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.45682097552344203;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.5642037051729858;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.7088492012117058;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.6683724152389914;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.7716963670682162;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.6826583661604673;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.6688201890792698;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.38533210498280823;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.9466631365939975;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.9442837734241039;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.5167916843201965;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.9967991460580379;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.5198508589528501;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.004142346791923046;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.6385090965777636;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.8567711159121245;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.21158621041104198;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.5494097655173391;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.9618878099136055;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.6125235150102526;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.7237319690175354;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.2883336490485817;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.14650306710973382;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.027603744063526392;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.6781008951365948;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.47805942920967937;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.5667298606131226;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.9818100817501545;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.6950621088035405;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.3152379775419831;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.5210335454903543;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.2625115702394396;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.994998965645209;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.5723188680130988;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.1538376142270863;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.3648946634493768;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.8011318382341415;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.9065552330575883;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.11419942625798285;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.9031956635881215;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.9826812352985144;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.03839420317672193;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.8424210981465876;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.24250118364579976;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.20781316002830863;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.5294052090030164;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.8504869637545198;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.5854054363444448;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.08300894917920232;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.34278814890421927;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.4152849637903273;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.07773695793002844;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.5955501436255872;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.49337868159636855;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.9262406304478645;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.14158329064957798;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.4547606697306037;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.4768724553287029;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.9028028296306729;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.7711881543509662;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.3375444340053946;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.8900174826849252;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.933354132110253;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.5588108128868043;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.189115576678887;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.8597781751304865;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.9220229466445744;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.000533584738150239;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.13264572131447494;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.32259690668433905;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.2351644355803728;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.5818922631442547;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.5289979069493711;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.10953620355576277;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.5837324031163007;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.6903739573899657;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.07446658750995994;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.16696722013875842;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.946805342566222;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.025261907372623682;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.18619596771895885;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.6992453513666987;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.994225210743025;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.047493090853095055;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.8319373028352857;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.9992432817816734;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.02007567579858005;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.9629390405025333;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.7953356674406677;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.021379470359534025;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.8819648099597543;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.48483362467959523;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.15898079541511834;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.6420933816116303;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.6133359561208636;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.3634154691826552;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.10312763205729425;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.017677057068794966;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.6630588443949819;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.7250399789772928;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.8646439465228468;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.02336628781631589;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.750284779118374;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.05883852345868945;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.5752738551236689;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.838757730089128;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.08508141408674419;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.7713927463628352;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.19571527070365846;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.30390889826230705;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.6173225892707705;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.40607611439190805;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.3891111742705107;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.46631596283987164;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.9010627327952534;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.3480710219591856;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.9934539624955505;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.2899055811576545;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.19327398808673024;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.6175326693337411;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.9830206723418087;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.2024496088270098;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.20190351479686797;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.33802086720243096;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.5392817894462496;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.3483790878672153;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.05582008697092533;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.8325285650789738;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.8845592641737312;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.13572529423981905;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.3329531252384186;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.8932386613450944;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.611199219012633;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.3082427433691919;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.9486481801141053;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.7989502905402333;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.19179893983528018;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.07706665596924722;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.8080133704934269;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.415212590014562;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.6820996664464474;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.2750951817724854;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.6911875891964883;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.6961787939071655;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.19454887718893588;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.14440458617173135;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.599497236777097;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.48529038671404123;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.031087963609024882;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.3351566365454346;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.24056223151274025;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.23629110981710255;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.8229350666515529;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.5419401780236512;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.4896546774543822;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.86376166716218;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.884555998723954;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.8552694756072015;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.5518705558497459;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.12279594503343105;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.31048499210737646;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.15310341864824295;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.5503551226574928;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.7692655855789781;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.8876090319827199;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.5010456095915288;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.5414275794755667;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.4430791577324271;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.4562634762842208;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.9995791437104344;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.8777946387417614;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.7735788766294718;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.36440018890425563;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.2163468529470265;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.4554258289281279;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.3351850633043796;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.5105166521389037;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.7380010692868382;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.8319925607647747;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.30259005818516016;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.7400577932130545;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.10604173457249999;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.48589694080874324;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.05367143242619932;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.27532540657557547;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.9813687421847135;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.20114144659601152;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.5448130171280354;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.0014722661580890417;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.381102429702878;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.07828730903565884;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.7776846045162529;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.874451975338161;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.7712085705716163;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.6464657764881849;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.37911353702656925;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.5392285790294409;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.33621501829475164;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.9612814767751843;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.7659515214618295;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.12309417524375021;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.690674010431394;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.33709840034134686;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.7840896581765264;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.7796451537869871;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.8721863285172731;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.8702185384463519;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.31999637046828866;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.15748933958821;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.15778511040844023;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.8742818024475127;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.40650956286117435;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.17931050225161016;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.5160878535825759;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.5228604476433247;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.13886017794720829;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.31737391534261405;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.9923102578613907;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.345825276337564;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.7626517778262496;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.44433509767986834;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.463815939379856;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.23945927969180048;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.528270345646888;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.40874857967719436;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.14626800757832825;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.4948322637937963;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.3309737832751125;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.6090802147518843;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.38496790919452906;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.8510383893735707;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.8840482318773866;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.004347085719928145;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.5152148501947522;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.5725584530737251;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.5152019080705941;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.9335794593207538;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.21457147342152894;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.3486585260834545;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.5598626325372607;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.7891269237734377;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.15706467302516103;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.9111072833184153;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.75883738999255;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.8464403187390417;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.1306406508665532;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.9805104625411332;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.5729341900441796;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.09402977023273706;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.09463644749484956;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.08263011882081628;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.8710584565997124;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.25305857928469777;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.9667088990099728;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.4992709173820913;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.4122737923171371;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.038030957570299506;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.2614398563746363;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.8435160941444337;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.3920613315422088;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.32024034205824137;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.3733818647451699;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.6784812032710761;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.34001194778829813;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.8339471931103617;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.8743941220454872;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.5963424465153366;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.35898406407795846;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.7024191925302148;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.7580390076618642;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.5349905530456454;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.21582689112983644;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.9604994640685618;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.2967453836463392;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.48780045192688704;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.5667186402715743;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.015098764095455408;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.6117487668525428;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.6004477010574192;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.9702278927434236;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.29761019884608686;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.2968262720387429;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.4766626157797873;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.6393686935771257;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.5636886288411915;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.8737408029846847;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.844917053822428;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.2874289972241968;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.2700727137271315;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.15706142131239176;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.9902243041433394;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.07227698131464422;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.46064454480074346;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.8776244020555168;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.86460763332434;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.861032742774114;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.32531906431540847;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.7394975665956736;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.7769274085294455;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.2748091658577323;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.5259535457007587;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.6679191605653614;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.6692790158558637;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.6020586171653122;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.2757168023381382;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.27554709441028535;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.4443577139172703;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.6917388862930238;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.6141189583577216;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.80055151716806;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.025983037427067757;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.07733014947734773;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.2436131073627621;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.0637614841107279;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.8613327573984861;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.5749304930213839;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.3758115835953504;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.4529163781553507;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.3169766429346055;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.2229866818524897;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.7923043319024146;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.6768068040255457;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.7190679854247719;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.48090779315680265;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.3523525265045464;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.840943158371374;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.8152896980755031;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.025522227166220546;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.21429662499576807;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.5158806913532317;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.18814524891786277;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.05031990725547075;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.36633032164536417;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.008391002658754587;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.9260901138186455;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.7129993052221835;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.8930705823004246;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.43276361702010036;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.10666523384861648;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.7896312295924872;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.756935799960047;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.734283726895228;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.04226682847365737;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.9837430466432124;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.1717508346773684;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.020020412746816874;
                        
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
        