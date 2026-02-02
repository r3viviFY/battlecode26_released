
        package thread_7_teacher_2;
        import thread_7.*;
        import battlecode.common.*;
        public class RobotPlayer{
            // Static variable definitions
            static int turnCount = 0;static RobotController rc = null;static RobotInfo[] enemyRobots = new RobotInfo[8];static int enemyRobotsLength = 0;static RobotInfo[] allRobots = new RobotInfo[8];static int allRobotsLength = 0;static RobotInfo[] ratKings = new RobotInfo[8];static int ratKingsLength = 0;static MapInfo[] passableLocations = new MapInfo[8];static int passableLocationsLength = 0;static MapInfo[] visibleCheeseLocations = new MapInfo[8];static int visibleCheeseLocationsLength = 0;static MapInfo[] visibleDirtLocations = new MapInfo[8];static int visibleDirtLocationsLength = 0;static MapInfo[] visiblePassableLocations = new MapInfo[8];static int visiblePassableLocationsLength = 0;static double[] mapEncoding = new double[81];static double[] robotEncoding = new double[20];static float squeak = 0f;static int kingIndex = -1;static int lastRobotPassSize = 0;static int lastCheeseValue = GameConstants.INITIAL_TEAM_CHEESE;static enum ratKingStates {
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
            PositionEncoder.activate((double) rc.readSharedArray(slotIndex + 1), (double) rc.readSharedArray(slotIndex + 2));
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
                if(rc.getAllCheese() - rc.getCurrentRatCost() + cheeseRate >= ratKingCount * 500){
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
                        return 0.5447094349656254;
                        
            case 1:
            
                        randomGeneratorStep++;
                        return 0.5578376816119999;
                        
            case 2:
            
                        randomGeneratorStep++;
                        return 0.6930281522218138;
                        
            case 3:
            
                        randomGeneratorStep++;
                        return 0.4366010162048042;
                        
            case 4:
            
                        randomGeneratorStep++;
                        return 0.5965465302579105;
                        
            case 5:
            
                        randomGeneratorStep++;
                        return 0.35048239678144455;
                        
            case 6:
            
                        randomGeneratorStep++;
                        return 0.5074133104644716;
                        
            case 7:
            
                        randomGeneratorStep++;
                        return 0.8340302396100014;
                        
            case 8:
            
                        randomGeneratorStep++;
                        return 0.582968465751037;
                        
            case 9:
            
                        randomGeneratorStep++;
                        return 0.0539217134937644;
                        
            case 10:
            
                        randomGeneratorStep++;
                        return 0.20452018361538649;
                        
            case 11:
            
                        randomGeneratorStep++;
                        return 0.010035552084445953;
                        
            case 12:
            
                        randomGeneratorStep++;
                        return 0.4612444012891501;
                        
            case 13:
            
                        randomGeneratorStep++;
                        return 0.7938976543955505;
                        
            case 14:
            
                        randomGeneratorStep++;
                        return 0.4633310839999467;
                        
            case 15:
            
                        randomGeneratorStep++;
                        return 0.3132889603730291;
                        
            case 16:
            
                        randomGeneratorStep++;
                        return 0.7199309908319265;
                        
            case 17:
            
                        randomGeneratorStep++;
                        return 0.8547252432908863;
                        
            case 18:
            
                        randomGeneratorStep++;
                        return 0.663479998940602;
                        
            case 19:
            
                        randomGeneratorStep++;
                        return 0.9839523383416235;
                        
            case 20:
            
                        randomGeneratorStep++;
                        return 0.4510427361819893;
                        
            case 21:
            
                        randomGeneratorStep++;
                        return 0.9705895462539047;
                        
            case 22:
            
                        randomGeneratorStep++;
                        return 0.5951072620227933;
                        
            case 23:
            
                        randomGeneratorStep++;
                        return 0.06807358795776963;
                        
            case 24:
            
                        randomGeneratorStep++;
                        return 0.08728176518343389;
                        
            case 25:
            
                        randomGeneratorStep++;
                        return 0.8249274303670973;
                        
            case 26:
            
                        randomGeneratorStep++;
                        return 0.7014944751281291;
                        
            case 27:
            
                        randomGeneratorStep++;
                        return 0.10150432167574763;
                        
            case 28:
            
                        randomGeneratorStep++;
                        return 0.6813644908834249;
                        
            case 29:
            
                        randomGeneratorStep++;
                        return 0.8981276899576187;
                        
            case 30:
            
                        randomGeneratorStep++;
                        return 0.15475586196407676;
                        
            case 31:
            
                        randomGeneratorStep++;
                        return 0.5878620622679591;
                        
            case 32:
            
                        randomGeneratorStep++;
                        return 0.37379466043785214;
                        
            case 33:
            
                        randomGeneratorStep++;
                        return 0.9389025785494596;
                        
            case 34:
            
                        randomGeneratorStep++;
                        return 0.6804668921977282;
                        
            case 35:
            
                        randomGeneratorStep++;
                        return 0.9541198241058737;
                        
            case 36:
            
                        randomGeneratorStep++;
                        return 0.4993627583608031;
                        
            case 37:
            
                        randomGeneratorStep++;
                        return 0.9464934675488621;
                        
            case 38:
            
                        randomGeneratorStep++;
                        return 0.06844060635194182;
                        
            case 39:
            
                        randomGeneratorStep++;
                        return 0.5074023439083248;
                        
            case 40:
            
                        randomGeneratorStep++;
                        return 0.8660178710706532;
                        
            case 41:
            
                        randomGeneratorStep++;
                        return 0.48112184391357005;
                        
            case 42:
            
                        randomGeneratorStep++;
                        return 0.5502815141808242;
                        
            case 43:
            
                        randomGeneratorStep++;
                        return 0.8596931558568031;
                        
            case 44:
            
                        randomGeneratorStep++;
                        return 0.19045690749771893;
                        
            case 45:
            
                        randomGeneratorStep++;
                        return 0.5247994272504002;
                        
            case 46:
            
                        randomGeneratorStep++;
                        return 0.23537666513584554;
                        
            case 47:
            
                        randomGeneratorStep++;
                        return 0.18987385998480022;
                        
            case 48:
            
                        randomGeneratorStep++;
                        return 0.20014017168432474;
                        
            case 49:
            
                        randomGeneratorStep++;
                        return 0.008565390482544899;
                        
            case 50:
            
                        randomGeneratorStep++;
                        return 0.7075848027598113;
                        
            case 51:
            
                        randomGeneratorStep++;
                        return 0.36859161616303027;
                        
            case 52:
            
                        randomGeneratorStep++;
                        return 0.9568242700770497;
                        
            case 53:
            
                        randomGeneratorStep++;
                        return 0.5785607881844044;
                        
            case 54:
            
                        randomGeneratorStep++;
                        return 0.738922969205305;
                        
            case 55:
            
                        randomGeneratorStep++;
                        return 0.2637645108625293;
                        
            case 56:
            
                        randomGeneratorStep++;
                        return 0.031719103222712874;
                        
            case 57:
            
                        randomGeneratorStep++;
                        return 0.13321958272717893;
                        
            case 58:
            
                        randomGeneratorStep++;
                        return 0.0877487005200237;
                        
            case 59:
            
                        randomGeneratorStep++;
                        return 0.5317933403421193;
                        
            case 60:
            
                        randomGeneratorStep++;
                        return 0.185268817236647;
                        
            case 61:
            
                        randomGeneratorStep++;
                        return 0.5766524092759937;
                        
            case 62:
            
                        randomGeneratorStep++;
                        return 0.9095888887532055;
                        
            case 63:
            
                        randomGeneratorStep++;
                        return 0.9953071048948914;
                        
            case 64:
            
                        randomGeneratorStep++;
                        return 0.44746189354918897;
                        
            case 65:
            
                        randomGeneratorStep++;
                        return 0.34549521189182997;
                        
            case 66:
            
                        randomGeneratorStep++;
                        return 0.35014102794229984;
                        
            case 67:
            
                        randomGeneratorStep++;
                        return 0.8648261432535946;
                        
            case 68:
            
                        randomGeneratorStep++;
                        return 0.4314642606768757;
                        
            case 69:
            
                        randomGeneratorStep++;
                        return 0.3525634896941483;
                        
            case 70:
            
                        randomGeneratorStep++;
                        return 0.2517491893377155;
                        
            case 71:
            
                        randomGeneratorStep++;
                        return 0.5581589939538389;
                        
            case 72:
            
                        randomGeneratorStep++;
                        return 0.0975850394461304;
                        
            case 73:
            
                        randomGeneratorStep++;
                        return 0.055244836024940014;
                        
            case 74:
            
                        randomGeneratorStep++;
                        return 0.48015377460978925;
                        
            case 75:
            
                        randomGeneratorStep++;
                        return 0.7972683906555176;
                        
            case 76:
            
                        randomGeneratorStep++;
                        return 0.3545727143064141;
                        
            case 77:
            
                        randomGeneratorStep++;
                        return 0.0518628868740052;
                        
            case 78:
            
                        randomGeneratorStep++;
                        return 0.589612327516079;
                        
            case 79:
            
                        randomGeneratorStep++;
                        return 0.7664345761295408;
                        
            case 80:
            
                        randomGeneratorStep++;
                        return 0.9902006443589926;
                        
            case 81:
            
                        randomGeneratorStep++;
                        return 0.543989529600367;
                        
            case 82:
            
                        randomGeneratorStep++;
                        return 0.12379047274589539;
                        
            case 83:
            
                        randomGeneratorStep++;
                        return 0.8246952146291733;
                        
            case 84:
            
                        randomGeneratorStep++;
                        return 0.07599966041743755;
                        
            case 85:
            
                        randomGeneratorStep++;
                        return 0.6107788095250726;
                        
            case 86:
            
                        randomGeneratorStep++;
                        return 0.3453009594231844;
                        
            case 87:
            
                        randomGeneratorStep++;
                        return 0.32120908983051777;
                        
            case 88:
            
                        randomGeneratorStep++;
                        return 0.452778561739251;
                        
            case 89:
            
                        randomGeneratorStep++;
                        return 0.86906599230133;
                        
            case 90:
            
                        randomGeneratorStep++;
                        return 0.7108426045160741;
                        
            case 91:
            
                        randomGeneratorStep++;
                        return 0.8828067379072309;
                        
            case 92:
            
                        randomGeneratorStep++;
                        return 0.023836074862629175;
                        
            case 93:
            
                        randomGeneratorStep++;
                        return 0.3026361570227891;
                        
            case 94:
            
                        randomGeneratorStep++;
                        return 0.7230957164429128;
                        
            case 95:
            
                        randomGeneratorStep++;
                        return 0.3513151458464563;
                        
            case 96:
            
                        randomGeneratorStep++;
                        return 0.4462321826722473;
                        
            case 97:
            
                        randomGeneratorStep++;
                        return 0.3066147693898529;
                        
            case 98:
            
                        randomGeneratorStep++;
                        return 0.40850027184933424;
                        
            case 99:
            
                        randomGeneratorStep++;
                        return 0.39707311405800283;
                        
            case 100:
            
                        randomGeneratorStep++;
                        return 0.36454224796034396;
                        
            case 101:
            
                        randomGeneratorStep++;
                        return 0.35624921252019703;
                        
            case 102:
            
                        randomGeneratorStep++;
                        return 0.4288641940802336;
                        
            case 103:
            
                        randomGeneratorStep++;
                        return 0.9442606940865517;
                        
            case 104:
            
                        randomGeneratorStep++;
                        return 0.16358737484551966;
                        
            case 105:
            
                        randomGeneratorStep++;
                        return 0.7367460338864475;
                        
            case 106:
            
                        randomGeneratorStep++;
                        return 0.773245791438967;
                        
            case 107:
            
                        randomGeneratorStep++;
                        return 0.5952977538108826;
                        
            case 108:
            
                        randomGeneratorStep++;
                        return 0.10383280250243843;
                        
            case 109:
            
                        randomGeneratorStep++;
                        return 0.6867392673157156;
                        
            case 110:
            
                        randomGeneratorStep++;
                        return 0.7388389408588409;
                        
            case 111:
            
                        randomGeneratorStep++;
                        return 0.49982834700495005;
                        
            case 112:
            
                        randomGeneratorStep++;
                        return 0.2302759294398129;
                        
            case 113:
            
                        randomGeneratorStep++;
                        return 0.5957202643621713;
                        
            case 114:
            
                        randomGeneratorStep++;
                        return 0.9935315423645079;
                        
            case 115:
            
                        randomGeneratorStep++;
                        return 0.3705493491142988;
                        
            case 116:
            
                        randomGeneratorStep++;
                        return 0.210315543692559;
                        
            case 117:
            
                        randomGeneratorStep++;
                        return 0.8383882762864232;
                        
            case 118:
            
                        randomGeneratorStep++;
                        return 0.22052986035123467;
                        
            case 119:
            
                        randomGeneratorStep++;
                        return 0.5606635047588497;
                        
            case 120:
            
                        randomGeneratorStep++;
                        return 0.20022560632787645;
                        
            case 121:
            
                        randomGeneratorStep++;
                        return 0.16617993148975074;
                        
            case 122:
            
                        randomGeneratorStep++;
                        return 0.07597943139262497;
                        
            case 123:
            
                        randomGeneratorStep++;
                        return 0.15798304043710232;
                        
            case 124:
            
                        randomGeneratorStep++;
                        return 0.022656590212136507;
                        
            case 125:
            
                        randomGeneratorStep++;
                        return 0.5539905002806336;
                        
            case 126:
            
                        randomGeneratorStep++;
                        return 0.10413617105223238;
                        
            case 127:
            
                        randomGeneratorStep++;
                        return 0.3999169117305428;
                        
            case 128:
            
                        randomGeneratorStep++;
                        return 0.5821798273827881;
                        
            case 129:
            
                        randomGeneratorStep++;
                        return 0.20220223511569202;
                        
            case 130:
            
                        randomGeneratorStep++;
                        return 0.5146899502724409;
                        
            case 131:
            
                        randomGeneratorStep++;
                        return 0.617593792732805;
                        
            case 132:
            
                        randomGeneratorStep++;
                        return 0.7801436933223158;
                        
            case 133:
            
                        randomGeneratorStep++;
                        return 0.8813018461223692;
                        
            case 134:
            
                        randomGeneratorStep++;
                        return 0.7035800882149488;
                        
            case 135:
            
                        randomGeneratorStep++;
                        return 0.5167752697598189;
                        
            case 136:
            
                        randomGeneratorStep++;
                        return 0.8324166641104966;
                        
            case 137:
            
                        randomGeneratorStep++;
                        return 0.9572748558130115;
                        
            case 138:
            
                        randomGeneratorStep++;
                        return 0.8951071293558925;
                        
            case 139:
            
                        randomGeneratorStep++;
                        return 0.12945866049267352;
                        
            case 140:
            
                        randomGeneratorStep++;
                        return 0.7553737743292004;
                        
            case 141:
            
                        randomGeneratorStep++;
                        return 0.35599406622350216;
                        
            case 142:
            
                        randomGeneratorStep++;
                        return 0.07154758716933429;
                        
            case 143:
            
                        randomGeneratorStep++;
                        return 0.887405316811055;
                        
            case 144:
            
                        randomGeneratorStep++;
                        return 0.04544661403633654;
                        
            case 145:
            
                        randomGeneratorStep++;
                        return 0.4875316403340548;
                        
            case 146:
            
                        randomGeneratorStep++;
                        return 0.49135961406864226;
                        
            case 147:
            
                        randomGeneratorStep++;
                        return 0.33828168688341975;
                        
            case 148:
            
                        randomGeneratorStep++;
                        return 0.31264478713274;
                        
            case 149:
            
                        randomGeneratorStep++;
                        return 0.09239979833364487;
                        
            case 150:
            
                        randomGeneratorStep++;
                        return 0.8909765074495226;
                        
            case 151:
            
                        randomGeneratorStep++;
                        return 0.5455355988815427;
                        
            case 152:
            
                        randomGeneratorStep++;
                        return 0.17347288154996932;
                        
            case 153:
            
                        randomGeneratorStep++;
                        return 0.4333991766907275;
                        
            case 154:
            
                        randomGeneratorStep++;
                        return 0.9685304693412036;
                        
            case 155:
            
                        randomGeneratorStep++;
                        return 0.7228536542970687;
                        
            case 156:
            
                        randomGeneratorStep++;
                        return 0.778567367233336;
                        
            case 157:
            
                        randomGeneratorStep++;
                        return 0.8834570595063269;
                        
            case 158:
            
                        randomGeneratorStep++;
                        return 0.06391688343137503;
                        
            case 159:
            
                        randomGeneratorStep++;
                        return 0.05110567854717374;
                        
            case 160:
            
                        randomGeneratorStep++;
                        return 0.6333027696236968;
                        
            case 161:
            
                        randomGeneratorStep++;
                        return 0.9285470908507705;
                        
            case 162:
            
                        randomGeneratorStep++;
                        return 0.08499061735346913;
                        
            case 163:
            
                        randomGeneratorStep++;
                        return 0.5399407790973783;
                        
            case 164:
            
                        randomGeneratorStep++;
                        return 0.44223065325058997;
                        
            case 165:
            
                        randomGeneratorStep++;
                        return 0.35495695611461997;
                        
            case 166:
            
                        randomGeneratorStep++;
                        return 0.8418117146939039;
                        
            case 167:
            
                        randomGeneratorStep++;
                        return 0.39604655909352005;
                        
            case 168:
            
                        randomGeneratorStep++;
                        return 0.4431605201680213;
                        
            case 169:
            
                        randomGeneratorStep++;
                        return 0.3763738505076617;
                        
            case 170:
            
                        randomGeneratorStep++;
                        return 0.30840995954349637;
                        
            case 171:
            
                        randomGeneratorStep++;
                        return 0.8626311826519668;
                        
            case 172:
            
                        randomGeneratorStep++;
                        return 0.5686890357173979;
                        
            case 173:
            
                        randomGeneratorStep++;
                        return 0.5249895511660725;
                        
            case 174:
            
                        randomGeneratorStep++;
                        return 0.25881025567650795;
                        
            case 175:
            
                        randomGeneratorStep++;
                        return 0.15098929568193853;
                        
            case 176:
            
                        randomGeneratorStep++;
                        return 0.20416238927282393;
                        
            case 177:
            
                        randomGeneratorStep++;
                        return 0.2540119159966707;
                        
            case 178:
            
                        randomGeneratorStep++;
                        return 0.7795677315443754;
                        
            case 179:
            
                        randomGeneratorStep++;
                        return 0.8804499716497958;
                        
            case 180:
            
                        randomGeneratorStep++;
                        return 0.9185504249762744;
                        
            case 181:
            
                        randomGeneratorStep++;
                        return 0.4115546520333737;
                        
            case 182:
            
                        randomGeneratorStep++;
                        return 0.557777484646067;
                        
            case 183:
            
                        randomGeneratorStep++;
                        return 0.3560305193532258;
                        
            case 184:
            
                        randomGeneratorStep++;
                        return 0.8566309052985162;
                        
            case 185:
            
                        randomGeneratorStep++;
                        return 0.019608120899647474;
                        
            case 186:
            
                        randomGeneratorStep++;
                        return 0.5654071404132992;
                        
            case 187:
            
                        randomGeneratorStep++;
                        return 0.21411636332049966;
                        
            case 188:
            
                        randomGeneratorStep++;
                        return 0.14633659832179546;
                        
            case 189:
            
                        randomGeneratorStep++;
                        return 0.9646288973744959;
                        
            case 190:
            
                        randomGeneratorStep++;
                        return 0.1692557893693447;
                        
            case 191:
            
                        randomGeneratorStep++;
                        return 0.4943911468144506;
                        
            case 192:
            
                        randomGeneratorStep++;
                        return 0.39308590278960764;
                        
            case 193:
            
                        randomGeneratorStep++;
                        return 0.46748790331184864;
                        
            case 194:
            
                        randomGeneratorStep++;
                        return 0.25662169652059674;
                        
            case 195:
            
                        randomGeneratorStep++;
                        return 0.8222606754861772;
                        
            case 196:
            
                        randomGeneratorStep++;
                        return 0.9697249724995345;
                        
            case 197:
            
                        randomGeneratorStep++;
                        return 0.8221155544742942;
                        
            case 198:
            
                        randomGeneratorStep++;
                        return 0.31404993520118296;
                        
            case 199:
            
                        randomGeneratorStep++;
                        return 0.6539449444971979;
                        
            case 200:
            
                        randomGeneratorStep++;
                        return 0.8741028103977442;
                        
            case 201:
            
                        randomGeneratorStep++;
                        return 0.5422369732987136;
                        
            case 202:
            
                        randomGeneratorStep++;
                        return 0.007785262539982796;
                        
            case 203:
            
                        randomGeneratorStep++;
                        return 0.11296386551111937;
                        
            case 204:
            
                        randomGeneratorStep++;
                        return 0.899652018211782;
                        
            case 205:
            
                        randomGeneratorStep++;
                        return 0.19240444991737604;
                        
            case 206:
            
                        randomGeneratorStep++;
                        return 0.30776843312196434;
                        
            case 207:
            
                        randomGeneratorStep++;
                        return 0.487333181547001;
                        
            case 208:
            
                        randomGeneratorStep++;
                        return 0.07335569965653121;
                        
            case 209:
            
                        randomGeneratorStep++;
                        return 0.3421332116704434;
                        
            case 210:
            
                        randomGeneratorStep++;
                        return 0.2299050153233111;
                        
            case 211:
            
                        randomGeneratorStep++;
                        return 0.46907016658224165;
                        
            case 212:
            
                        randomGeneratorStep++;
                        return 0.740027128951624;
                        
            case 213:
            
                        randomGeneratorStep++;
                        return 0.1267964036669582;
                        
            case 214:
            
                        randomGeneratorStep++;
                        return 0.8201813930645585;
                        
            case 215:
            
                        randomGeneratorStep++;
                        return 0.7855911608785391;
                        
            case 216:
            
                        randomGeneratorStep++;
                        return 0.07730146707035601;
                        
            case 217:
            
                        randomGeneratorStep++;
                        return 0.8275486321654171;
                        
            case 218:
            
                        randomGeneratorStep++;
                        return 0.19888336304575205;
                        
            case 219:
            
                        randomGeneratorStep++;
                        return 0.212941434700042;
                        
            case 220:
            
                        randomGeneratorStep++;
                        return 0.4669933598488569;
                        
            case 221:
            
                        randomGeneratorStep++;
                        return 0.033648677403107285;
                        
            case 222:
            
                        randomGeneratorStep++;
                        return 0.5303897343110293;
                        
            case 223:
            
                        randomGeneratorStep++;
                        return 0.187766409246251;
                        
            case 224:
            
                        randomGeneratorStep++;
                        return 0.8050800529308617;
                        
            case 225:
            
                        randomGeneratorStep++;
                        return 0.029807197395712137;
                        
            case 226:
            
                        randomGeneratorStep++;
                        return 0.7934727561660111;
                        
            case 227:
            
                        randomGeneratorStep++;
                        return 0.8716317496728152;
                        
            case 228:
            
                        randomGeneratorStep++;
                        return 0.10969003988429904;
                        
            case 229:
            
                        randomGeneratorStep++;
                        return 0.8264821944758296;
                        
            case 230:
            
                        randomGeneratorStep++;
                        return 0.22706620302051306;
                        
            case 231:
            
                        randomGeneratorStep++;
                        return 0.4843543318565935;
                        
            case 232:
            
                        randomGeneratorStep++;
                        return 0.09299440635368228;
                        
            case 233:
            
                        randomGeneratorStep++;
                        return 0.08967424905858934;
                        
            case 234:
            
                        randomGeneratorStep++;
                        return 0.2623679959215224;
                        
            case 235:
            
                        randomGeneratorStep++;
                        return 0.31373686832375824;
                        
            case 236:
            
                        randomGeneratorStep++;
                        return 0.0014014288317412138;
                        
            case 237:
            
                        randomGeneratorStep++;
                        return 0.5473007827531546;
                        
            case 238:
            
                        randomGeneratorStep++;
                        return 0.3691891061607748;
                        
            case 239:
            
                        randomGeneratorStep++;
                        return 0.295525498688221;
                        
            case 240:
            
                        randomGeneratorStep++;
                        return 0.035134064266458154;
                        
            case 241:
            
                        randomGeneratorStep++;
                        return 0.24158511660061777;
                        
            case 242:
            
                        randomGeneratorStep++;
                        return 0.7271989886648953;
                        
            case 243:
            
                        randomGeneratorStep++;
                        return 0.9595840382389724;
                        
            case 244:
            
                        randomGeneratorStep++;
                        return 0.3701284530106932;
                        
            case 245:
            
                        randomGeneratorStep++;
                        return 0.5165988900698721;
                        
            case 246:
            
                        randomGeneratorStep++;
                        return 0.039285222766920924;
                        
            case 247:
            
                        randomGeneratorStep++;
                        return 0.7740325315389782;
                        
            case 248:
            
                        randomGeneratorStep++;
                        return 0.12403000937774777;
                        
            case 249:
            
                        randomGeneratorStep++;
                        return 0.7970733849797398;
                        
            case 250:
            
                        randomGeneratorStep++;
                        return 0.870930377393961;
                        
            case 251:
            
                        randomGeneratorStep++;
                        return 0.7847235787194222;
                        
            case 252:
            
                        randomGeneratorStep++;
                        return 0.39572632499039173;
                        
            case 253:
            
                        randomGeneratorStep++;
                        return 0.0012101950123906136;
                        
            case 254:
            
                        randomGeneratorStep++;
                        return 0.440066882641986;
                        
            case 255:
            
                        randomGeneratorStep++;
                        return 0.3782995385117829;
                        
            case 256:
            
                        randomGeneratorStep++;
                        return 0.5703959472011775;
                        
            case 257:
            
                        randomGeneratorStep++;
                        return 0.9737876877188683;
                        
            case 258:
            
                        randomGeneratorStep++;
                        return 0.13522914820350707;
                        
            case 259:
            
                        randomGeneratorStep++;
                        return 0.6628845564555377;
                        
            case 260:
            
                        randomGeneratorStep++;
                        return 0.02212023315951228;
                        
            case 261:
            
                        randomGeneratorStep++;
                        return 0.228621494024992;
                        
            case 262:
            
                        randomGeneratorStep++;
                        return 0.7029064204543829;
                        
            case 263:
            
                        randomGeneratorStep++;
                        return 0.632216019788757;
                        
            case 264:
            
                        randomGeneratorStep++;
                        return 0.5721634507644922;
                        
            case 265:
            
                        randomGeneratorStep++;
                        return 0.4454456879757345;
                        
            case 266:
            
                        randomGeneratorStep++;
                        return 0.0662603466771543;
                        
            case 267:
            
                        randomGeneratorStep++;
                        return 0.3939839124213904;
                        
            case 268:
            
                        randomGeneratorStep++;
                        return 0.6863022225443274;
                        
            case 269:
            
                        randomGeneratorStep++;
                        return 0.1422252357006073;
                        
            case 270:
            
                        randomGeneratorStep++;
                        return 0.5793157543521374;
                        
            case 271:
            
                        randomGeneratorStep++;
                        return 0.8149099501315504;
                        
            case 272:
            
                        randomGeneratorStep++;
                        return 0.9540456833783537;
                        
            case 273:
            
                        randomGeneratorStep++;
                        return 0.4724104085471481;
                        
            case 274:
            
                        randomGeneratorStep++;
                        return 0.9883881357964128;
                        
            case 275:
            
                        randomGeneratorStep++;
                        return 0.8495415227953345;
                        
            case 276:
            
                        randomGeneratorStep++;
                        return 0.040597385028377175;
                        
            case 277:
            
                        randomGeneratorStep++;
                        return 0.7262341335881501;
                        
            case 278:
            
                        randomGeneratorStep++;
                        return 0.3572346249129623;
                        
            case 279:
            
                        randomGeneratorStep++;
                        return 0.3306739777326584;
                        
            case 280:
            
                        randomGeneratorStep++;
                        return 0.17429990624077618;
                        
            case 281:
            
                        randomGeneratorStep++;
                        return 0.33715036092326045;
                        
            case 282:
            
                        randomGeneratorStep++;
                        return 0.5051208226941526;
                        
            case 283:
            
                        randomGeneratorStep++;
                        return 0.8372393767349422;
                        
            case 284:
            
                        randomGeneratorStep++;
                        return 0.14611602551303804;
                        
            case 285:
            
                        randomGeneratorStep++;
                        return 0.734434403013438;
                        
            case 286:
            
                        randomGeneratorStep++;
                        return 0.25640566111542284;
                        
            case 287:
            
                        randomGeneratorStep++;
                        return 0.14952765335328877;
                        
            case 288:
            
                        randomGeneratorStep++;
                        return 0.6319508410524577;
                        
            case 289:
            
                        randomGeneratorStep++;
                        return 0.5760903267655522;
                        
            case 290:
            
                        randomGeneratorStep++;
                        return 0.45371836540289223;
                        
            case 291:
            
                        randomGeneratorStep++;
                        return 0.5378338845912367;
                        
            case 292:
            
                        randomGeneratorStep++;
                        return 0.6434202925302088;
                        
            case 293:
            
                        randomGeneratorStep++;
                        return 0.005174760473892093;
                        
            case 294:
            
                        randomGeneratorStep++;
                        return 0.30184298171661794;
                        
            case 295:
            
                        randomGeneratorStep++;
                        return 0.6084867054596543;
                        
            case 296:
            
                        randomGeneratorStep++;
                        return 0.4966124752536416;
                        
            case 297:
            
                        randomGeneratorStep++;
                        return 0.06932724011130631;
                        
            case 298:
            
                        randomGeneratorStep++;
                        return 0.7511753751896322;
                        
            case 299:
            
                        randomGeneratorStep++;
                        return 0.3012923081405461;
                        
            case 300:
            
                        randomGeneratorStep++;
                        return 0.7339845977257937;
                        
            case 301:
            
                        randomGeneratorStep++;
                        return 0.027230204083025455;
                        
            case 302:
            
                        randomGeneratorStep++;
                        return 0.6413384389597923;
                        
            case 303:
            
                        randomGeneratorStep++;
                        return 0.8705205474980175;
                        
            case 304:
            
                        randomGeneratorStep++;
                        return 0.09354591299779713;
                        
            case 305:
            
                        randomGeneratorStep++;
                        return 0.6787665234878659;
                        
            case 306:
            
                        randomGeneratorStep++;
                        return 0.4818870578892529;
                        
            case 307:
            
                        randomGeneratorStep++;
                        return 0.648128199391067;
                        
            case 308:
            
                        randomGeneratorStep++;
                        return 0.315497420495376;
                        
            case 309:
            
                        randomGeneratorStep++;
                        return 0.26482646889053285;
                        
            case 310:
            
                        randomGeneratorStep++;
                        return 0.6869575653690845;
                        
            case 311:
            
                        randomGeneratorStep++;
                        return 0.13267973391339183;
                        
            case 312:
            
                        randomGeneratorStep++;
                        return 0.07733117393217981;
                        
            case 313:
            
                        randomGeneratorStep++;
                        return 0.07943510706536472;
                        
            case 314:
            
                        randomGeneratorStep++;
                        return 0.5408657395746559;
                        
            case 315:
            
                        randomGeneratorStep++;
                        return 0.8025450443383306;
                        
            case 316:
            
                        randomGeneratorStep++;
                        return 0.5117214403580874;
                        
            case 317:
            
                        randomGeneratorStep++;
                        return 0.13585546473041177;
                        
            case 318:
            
                        randomGeneratorStep++;
                        return 0.7014528459403664;
                        
            case 319:
            
                        randomGeneratorStep++;
                        return 0.21563165169209242;
                        
            case 320:
            
                        randomGeneratorStep++;
                        return 0.9558232084382325;
                        
            case 321:
            
                        randomGeneratorStep++;
                        return 0.4865683300886303;
                        
            case 322:
            
                        randomGeneratorStep++;
                        return 0.13772320630960166;
                        
            case 323:
            
                        randomGeneratorStep++;
                        return 0.29195849574171007;
                        
            case 324:
            
                        randomGeneratorStep++;
                        return 0.8797606185544282;
                        
            case 325:
            
                        randomGeneratorStep++;
                        return 0.054417460691183805;
                        
            case 326:
            
                        randomGeneratorStep++;
                        return 0.9897998494561762;
                        
            case 327:
            
                        randomGeneratorStep++;
                        return 0.9974713136907667;
                        
            case 328:
            
                        randomGeneratorStep++;
                        return 0.8119431962259114;
                        
            case 329:
            
                        randomGeneratorStep++;
                        return 0.7391104970593005;
                        
            case 330:
            
                        randomGeneratorStep++;
                        return 0.5739406975917518;
                        
            case 331:
            
                        randomGeneratorStep++;
                        return 0.19223638670518994;
                        
            case 332:
            
                        randomGeneratorStep++;
                        return 0.6630880914162844;
                        
            case 333:
            
                        randomGeneratorStep++;
                        return 0.975436826236546;
                        
            case 334:
            
                        randomGeneratorStep++;
                        return 0.5375072937458754;
                        
            case 335:
            
                        randomGeneratorStep++;
                        return 0.5056667886674404;
                        
            case 336:
            
                        randomGeneratorStep++;
                        return 0.8219773410819471;
                        
            case 337:
            
                        randomGeneratorStep++;
                        return 0.1916103782132268;
                        
            case 338:
            
                        randomGeneratorStep++;
                        return 0.5294670055154711;
                        
            case 339:
            
                        randomGeneratorStep++;
                        return 0.1517792504746467;
                        
            case 340:
            
                        randomGeneratorStep++;
                        return 0.1747958636842668;
                        
            case 341:
            
                        randomGeneratorStep++;
                        return 0.11567659047432244;
                        
            case 342:
            
                        randomGeneratorStep++;
                        return 0.780227683018893;
                        
            case 343:
            
                        randomGeneratorStep++;
                        return 0.48673125612549484;
                        
            case 344:
            
                        randomGeneratorStep++;
                        return 0.8841015317011625;
                        
            case 345:
            
                        randomGeneratorStep++;
                        return 0.4241457798052579;
                        
            case 346:
            
                        randomGeneratorStep++;
                        return 0.2974169938825071;
                        
            case 347:
            
                        randomGeneratorStep++;
                        return 0.4872081021312624;
                        
            case 348:
            
                        randomGeneratorStep++;
                        return 0.753475065343082;
                        
            case 349:
            
                        randomGeneratorStep++;
                        return 0.9152390183880925;
                        
            case 350:
            
                        randomGeneratorStep++;
                        return 0.9458834321703762;
                        
            case 351:
            
                        randomGeneratorStep++;
                        return 0.7678157049231231;
                        
            case 352:
            
                        randomGeneratorStep++;
                        return 0.21045832661911845;
                        
            case 353:
            
                        randomGeneratorStep++;
                        return 0.005333621753379703;
                        
            case 354:
            
                        randomGeneratorStep++;
                        return 0.21477465610951185;
                        
            case 355:
            
                        randomGeneratorStep++;
                        return 0.9614682977553457;
                        
            case 356:
            
                        randomGeneratorStep++;
                        return 0.34804871608503163;
                        
            case 357:
            
                        randomGeneratorStep++;
                        return 0.6602296766359359;
                        
            case 358:
            
                        randomGeneratorStep++;
                        return 0.04691295837983489;
                        
            case 359:
            
                        randomGeneratorStep++;
                        return 0.15812673373147845;
                        
            case 360:
            
                        randomGeneratorStep++;
                        return 0.6997138082515448;
                        
            case 361:
            
                        randomGeneratorStep++;
                        return 0.2776756619568914;
                        
            case 362:
            
                        randomGeneratorStep++;
                        return 0.33639519684948027;
                        
            case 363:
            
                        randomGeneratorStep++;
                        return 0.07694127270951867;
                        
            case 364:
            
                        randomGeneratorStep++;
                        return 0.07612255937419832;
                        
            case 365:
            
                        randomGeneratorStep++;
                        return 0.6189598275814205;
                        
            case 366:
            
                        randomGeneratorStep++;
                        return 0.5610879603773355;
                        
            case 367:
            
                        randomGeneratorStep++;
                        return 0.0569514527451247;
                        
            case 368:
            
                        randomGeneratorStep++;
                        return 0.30668092565611005;
                        
            case 369:
            
                        randomGeneratorStep++;
                        return 0.8281646512914449;
                        
            case 370:
            
                        randomGeneratorStep++;
                        return 0.9403783294837922;
                        
            case 371:
            
                        randomGeneratorStep++;
                        return 0.3606760969851166;
                        
            case 372:
            
                        randomGeneratorStep++;
                        return 0.44881450454704463;
                        
            case 373:
            
                        randomGeneratorStep++;
                        return 0.9511789882089943;
                        
            case 374:
            
                        randomGeneratorStep++;
                        return 0.2003624381031841;
                        
            case 375:
            
                        randomGeneratorStep++;
                        return 0.35081956209614873;
                        
            case 376:
            
                        randomGeneratorStep++;
                        return 0.2564266005065292;
                        
            case 377:
            
                        randomGeneratorStep++;
                        return 0.25346846668981016;
                        
            case 378:
            
                        randomGeneratorStep++;
                        return 0.8448751221876591;
                        
            case 379:
            
                        randomGeneratorStep++;
                        return 0.21339221624657512;
                        
            case 380:
            
                        randomGeneratorStep++;
                        return 0.48063797457143664;
                        
            case 381:
            
                        randomGeneratorStep++;
                        return 0.6216251929290593;
                        
            case 382:
            
                        randomGeneratorStep++;
                        return 0.7151477825827897;
                        
            case 383:
            
                        randomGeneratorStep++;
                        return 0.9123257049359381;
                        
            case 384:
            
                        randomGeneratorStep++;
                        return 0.9338335287757218;
                        
            case 385:
            
                        randomGeneratorStep++;
                        return 0.916712608654052;
                        
            case 386:
            
                        randomGeneratorStep++;
                        return 0.13270255411043763;
                        
            case 387:
            
                        randomGeneratorStep++;
                        return 0.6663193546701223;
                        
            case 388:
            
                        randomGeneratorStep++;
                        return 0.07242902647703886;
                        
            case 389:
            
                        randomGeneratorStep++;
                        return 0.720559217967093;
                        
            case 390:
            
                        randomGeneratorStep++;
                        return 0.9950824112165719;
                        
            case 391:
            
                        randomGeneratorStep++;
                        return 0.41695688012987375;
                        
            case 392:
            
                        randomGeneratorStep++;
                        return 0.1996979764662683;
                        
            case 393:
            
                        randomGeneratorStep++;
                        return 0.9743222999386489;
                        
            case 394:
            
                        randomGeneratorStep++;
                        return 0.5331896203570068;
                        
            case 395:
            
                        randomGeneratorStep++;
                        return 0.0812100803013891;
                        
            case 396:
            
                        randomGeneratorStep++;
                        return 0.6602159417234361;
                        
            case 397:
            
                        randomGeneratorStep++;
                        return 0.07676785672083497;
                        
            case 398:
            
                        randomGeneratorStep++;
                        return 0.456547599285841;
                        
            case 399:
            
                        randomGeneratorStep++;
                        return 0.3679972642567009;
                        
            case 400:
            
                        randomGeneratorStep++;
                        return 0.849056062521413;
                        
            case 401:
            
                        randomGeneratorStep++;
                        return 0.9581597624346614;
                        
            case 402:
            
                        randomGeneratorStep++;
                        return 0.029879723908379674;
                        
            case 403:
            
                        randomGeneratorStep++;
                        return 0.5217258732300252;
                        
            case 404:
            
                        randomGeneratorStep++;
                        return 0.321049973834306;
                        
            case 405:
            
                        randomGeneratorStep++;
                        return 0.4524761673528701;
                        
            case 406:
            
                        randomGeneratorStep++;
                        return 0.9514292837120593;
                        
            case 407:
            
                        randomGeneratorStep++;
                        return 0.8785198577679694;
                        
            case 408:
            
                        randomGeneratorStep++;
                        return 0.6610568284522742;
                        
            case 409:
            
                        randomGeneratorStep++;
                        return 0.38559675007127225;
                        
            case 410:
            
                        randomGeneratorStep++;
                        return 0.053161982679739594;
                        
            case 411:
            
                        randomGeneratorStep++;
                        return 0.16628112085163593;
                        
            case 412:
            
                        randomGeneratorStep++;
                        return 0.6449148904066533;
                        
            case 413:
            
                        randomGeneratorStep++;
                        return 0.6258141139987856;
                        
            case 414:
            
                        randomGeneratorStep++;
                        return 0.8414460676722229;
                        
            case 415:
            
                        randomGeneratorStep++;
                        return 0.5260996953584254;
                        
            case 416:
            
                        randomGeneratorStep++;
                        return 0.6164254967588931;
                        
            case 417:
            
                        randomGeneratorStep++;
                        return 0.4887014082632959;
                        
            case 418:
            
                        randomGeneratorStep++;
                        return 0.43029069039039314;
                        
            case 419:
            
                        randomGeneratorStep++;
                        return 0.8792720444034785;
                        
            case 420:
            
                        randomGeneratorStep++;
                        return 0.24272991064935923;
                        
            case 421:
            
                        randomGeneratorStep++;
                        return 0.46140824095346034;
                        
            case 422:
            
                        randomGeneratorStep++;
                        return 0.11546426173299551;
                        
            case 423:
            
                        randomGeneratorStep++;
                        return 0.2563136233948171;
                        
            case 424:
            
                        randomGeneratorStep++;
                        return 0.9727196104358882;
                        
            case 425:
            
                        randomGeneratorStep++;
                        return 0.6961144639644772;
                        
            case 426:
            
                        randomGeneratorStep++;
                        return 0.9203578678425401;
                        
            case 427:
            
                        randomGeneratorStep++;
                        return 0.47072568093426526;
                        
            case 428:
            
                        randomGeneratorStep++;
                        return 0.19607671350240707;
                        
            case 429:
            
                        randomGeneratorStep++;
                        return 0.046890487195923924;
                        
            case 430:
            
                        randomGeneratorStep++;
                        return 0.9267483137082309;
                        
            case 431:
            
                        randomGeneratorStep++;
                        return 0.5757126112002879;
                        
            case 432:
            
                        randomGeneratorStep++;
                        return 0.9196418053470552;
                        
            case 433:
            
                        randomGeneratorStep++;
                        return 0.5037784038577229;
                        
            case 434:
            
                        randomGeneratorStep++;
                        return 0.5456481680739671;
                        
            case 435:
            
                        randomGeneratorStep++;
                        return 0.6200048385653645;
                        
            case 436:
            
                        randomGeneratorStep++;
                        return 0.4885108829475939;
                        
            case 437:
            
                        randomGeneratorStep++;
                        return 0.5997451718430966;
                        
            case 438:
            
                        randomGeneratorStep++;
                        return 0.7782054648268968;
                        
            case 439:
            
                        randomGeneratorStep++;
                        return 0.15742351999506354;
                        
            case 440:
            
                        randomGeneratorStep++;
                        return 0.1643676459789276;
                        
            case 441:
            
                        randomGeneratorStep++;
                        return 0.026053597684949636;
                        
            case 442:
            
                        randomGeneratorStep++;
                        return 0.586235111579299;
                        
            case 443:
            
                        randomGeneratorStep++;
                        return 0.022999464767053723;
                        
            case 444:
            
                        randomGeneratorStep++;
                        return 0.47380910930223763;
                        
            case 445:
            
                        randomGeneratorStep++;
                        return 0.47218543966300786;
                        
            case 446:
            
                        randomGeneratorStep++;
                        return 0.8795243916101754;
                        
            case 447:
            
                        randomGeneratorStep++;
                        return 0.6802268070168793;
                        
            case 448:
            
                        randomGeneratorStep++;
                        return 0.6976630960125476;
                        
            case 449:
            
                        randomGeneratorStep++;
                        return 0.1496070846915245;
                        
            case 450:
            
                        randomGeneratorStep++;
                        return 0.853497599484399;
                        
            case 451:
            
                        randomGeneratorStep++;
                        return 0.8122469189111143;
                        
            case 452:
            
                        randomGeneratorStep++;
                        return 0.7301543238572776;
                        
            case 453:
            
                        randomGeneratorStep++;
                        return 0.977082796394825;
                        
            case 454:
            
                        randomGeneratorStep++;
                        return 0.12208804441615939;
                        
            case 455:
            
                        randomGeneratorStep++;
                        return 0.538442213088274;
                        
            case 456:
            
                        randomGeneratorStep++;
                        return 0.5730660299304873;
                        
            case 457:
            
                        randomGeneratorStep++;
                        return 0.5124306271318346;
                        
            case 458:
            
                        randomGeneratorStep++;
                        return 0.5754612288437784;
                        
            case 459:
            
                        randomGeneratorStep++;
                        return 0.6748983657453209;
                        
            case 460:
            
                        randomGeneratorStep++;
                        return 0.2465214729309082;
                        
            case 461:
            
                        randomGeneratorStep++;
                        return 0.06755835469812155;
                        
            case 462:
            
                        randomGeneratorStep++;
                        return 0.9763323392253369;
                        
            case 463:
            
                        randomGeneratorStep++;
                        return 0.4917074160184711;
                        
            case 464:
            
                        randomGeneratorStep++;
                        return 0.11267109657637775;
                        
            case 465:
            
                        randomGeneratorStep++;
                        return 0.49459184263832867;
                        
            case 466:
            
                        randomGeneratorStep++;
                        return 0.4434452732093632;
                        
            case 467:
            
                        randomGeneratorStep++;
                        return 0.16163950483314693;
                        
            case 468:
            
                        randomGeneratorStep++;
                        return 0.7063433558214456;
                        
            case 469:
            
                        randomGeneratorStep++;
                        return 0.26891220384277403;
                        
            case 470:
            
                        randomGeneratorStep++;
                        return 0.6788830691948533;
                        
            case 471:
            
                        randomGeneratorStep++;
                        return 0.08760738256387413;
                        
            case 472:
            
                        randomGeneratorStep++;
                        return 0.8257034830749035;
                        
            case 473:
            
                        randomGeneratorStep++;
                        return 0.5754942747298628;
                        
            case 474:
            
                        randomGeneratorStep++;
                        return 0.1617620203178376;
                        
            case 475:
            
                        randomGeneratorStep++;
                        return 0.2082981071434915;
                        
            case 476:
            
                        randomGeneratorStep++;
                        return 0.8703633297700435;
                        
            case 477:
            
                        randomGeneratorStep++;
                        return 0.5852734826039523;
                        
            case 478:
            
                        randomGeneratorStep++;
                        return 0.613434380851686;
                        
            case 479:
            
                        randomGeneratorStep++;
                        return 0.1407954953610897;
                        
            case 480:
            
                        randomGeneratorStep++;
                        return 0.7105053320992738;
                        
            case 481:
            
                        randomGeneratorStep++;
                        return 0.18245211732573807;
                        
            case 482:
            
                        randomGeneratorStep++;
                        return 0.08909227629192173;
                        
            case 483:
            
                        randomGeneratorStep++;
                        return 0.4213767040055245;
                        
            case 484:
            
                        randomGeneratorStep++;
                        return 0.010276143671944737;
                        
            case 485:
            
                        randomGeneratorStep++;
                        return 0.4118095710873604;
                        
            case 486:
            
                        randomGeneratorStep++;
                        return 0.7018424205016345;
                        
            case 487:
            
                        randomGeneratorStep++;
                        return 0.5076655321754515;
                        
            case 488:
            
                        randomGeneratorStep++;
                        return 0.1498330533504486;
                        
            case 489:
            
                        randomGeneratorStep++;
                        return 0.3257991694845259;
                        
            case 490:
            
                        randomGeneratorStep++;
                        return 0.17783201858401299;
                        
            case 491:
            
                        randomGeneratorStep++;
                        return 0.12865787371993065;
                        
            case 492:
            
                        randomGeneratorStep++;
                        return 0.8189458921551704;
                        
            case 493:
            
                        randomGeneratorStep++;
                        return 0.6614217800088227;
                        
            case 494:
            
                        randomGeneratorStep++;
                        return 0.32764812419191003;
                        
            case 495:
            
                        randomGeneratorStep++;
                        return 0.21851262357085943;
                        
            case 496:
            
                        randomGeneratorStep++;
                        return 0.8560558941680938;
                        
            case 497:
            
                        randomGeneratorStep++;
                        return 0.25927250436507165;
                        
            case 498:
            
                        randomGeneratorStep++;
                        return 0.8546498671639711;
                        
            case 499:
            
                        randomGeneratorStep++;
                        return 0.3577134332153946;
                        
            case 500:
            
                        randomGeneratorStep++;
                        return 0.42881354526616633;
                        
            case 501:
            
                        randomGeneratorStep++;
                        return 0.5261590832378715;
                        
            case 502:
            
                        randomGeneratorStep++;
                        return 0.0345688215456903;
                        
            case 503:
            
                        randomGeneratorStep++;
                        return 0.782860190840438;
                        
            case 504:
            
                        randomGeneratorStep++;
                        return 0.6374840710777789;
                        
            case 505:
            
                        randomGeneratorStep++;
                        return 0.5271384571678936;
                        
            case 506:
            
                        randomGeneratorStep++;
                        return 0.0883216445799917;
                        
            case 507:
            
                        randomGeneratorStep++;
                        return 0.12694303411990404;
                        
            case 508:
            
                        randomGeneratorStep++;
                        return 0.07274610223248601;
                        
            case 509:
            
                        randomGeneratorStep++;
                        return 0.3480266898404807;
                        
            case 510:
            
                        randomGeneratorStep++;
                        return 0.6720236516557634;
                        
            case 511:
            
                        randomGeneratorStep++;
                        return 0.6961823420133442;
                        
            case 512:
            
                        randomGeneratorStep++;
                        return 0.9264160245656967;
                        
            case 513:
            
                        randomGeneratorStep++;
                        return 0.7038860339671373;
                        
            case 514:
            
                        randomGeneratorStep++;
                        return 0.6661308701150119;
                        
            case 515:
            
                        randomGeneratorStep++;
                        return 0.6986781267914921;
                        
            case 516:
            
                        randomGeneratorStep++;
                        return 0.5530601483769715;
                        
            case 517:
            
                        randomGeneratorStep++;
                        return 0.14309504395350814;
                        
            case 518:
            
                        randomGeneratorStep++;
                        return 0.39100196841172874;
                        
            case 519:
            
                        randomGeneratorStep++;
                        return 0.40200574696063995;
                        
            case 520:
            
                        randomGeneratorStep++;
                        return 0.8122972510755062;
                        
            case 521:
            
                        randomGeneratorStep++;
                        return 0.8647135063074529;
                        
            case 522:
            
                        randomGeneratorStep++;
                        return 0.6016062125563622;
                        
            case 523:
            
                        randomGeneratorStep++;
                        return 0.18327016266994178;
                        
            case 524:
            
                        randomGeneratorStep++;
                        return 0.2475850477349013;
                        
            case 525:
            
                        randomGeneratorStep++;
                        return 0.0781679735518992;
                        
            case 526:
            
                        randomGeneratorStep++;
                        return 0.5802494569215924;
                        
            case 527:
            
                        randomGeneratorStep++;
                        return 0.23179457942023873;
                        
            case 528:
            
                        randomGeneratorStep++;
                        return 0.9946887497790158;
                        
            case 529:
            
                        randomGeneratorStep++;
                        return 0.5465022462885827;
                        
            case 530:
            
                        randomGeneratorStep++;
                        return 0.8463878086768091;
                        
            case 531:
            
                        randomGeneratorStep++;
                        return 0.19201362528838217;
                        
            case 532:
            
                        randomGeneratorStep++;
                        return 0.28292590589262545;
                        
            case 533:
            
                        randomGeneratorStep++;
                        return 0.7060320130549371;
                        
            case 534:
            
                        randomGeneratorStep++;
                        return 0.20122449845075607;
                        
            case 535:
            
                        randomGeneratorStep++;
                        return 0.03013389720581472;
                        
            case 536:
            
                        randomGeneratorStep++;
                        return 0.0538446418941021;
                        
            case 537:
            
                        randomGeneratorStep++;
                        return 0.7456284542568028;
                        
            case 538:
            
                        randomGeneratorStep++;
                        return 0.524057880975306;
                        
            case 539:
            
                        randomGeneratorStep++;
                        return 0.22744674561545253;
                        
            case 540:
            
                        randomGeneratorStep++;
                        return 0.46206078864634037;
                        
            case 541:
            
                        randomGeneratorStep++;
                        return 0.683205490000546;
                        
            case 542:
            
                        randomGeneratorStep++;
                        return 0.5041481631342322;
                        
            case 543:
            
                        randomGeneratorStep++;
                        return 0.5731978646945208;
                        
            case 544:
            
                        randomGeneratorStep++;
                        return 0.2316133314743638;
                        
            case 545:
            
                        randomGeneratorStep++;
                        return 0.7998398265335709;
                        
            case 546:
            
                        randomGeneratorStep++;
                        return 0.5976433849427849;
                        
            case 547:
            
                        randomGeneratorStep++;
                        return 0.7308010449633002;
                        
            case 548:
            
                        randomGeneratorStep++;
                        return 0.24965980905108154;
                        
            case 549:
            
                        randomGeneratorStep++;
                        return 0.969565745908767;
                        
            case 550:
            
                        randomGeneratorStep++;
                        return 0.9788279191125184;
                        
            case 551:
            
                        randomGeneratorStep++;
                        return 0.3634117436595261;
                        
            case 552:
            
                        randomGeneratorStep++;
                        return 0.7902731208596379;
                        
            case 553:
            
                        randomGeneratorStep++;
                        return 0.7244742636103183;
                        
            case 554:
            
                        randomGeneratorStep++;
                        return 0.5938964625820518;
                        
            case 555:
            
                        randomGeneratorStep++;
                        return 0.09274576045572758;
                        
            case 556:
            
                        randomGeneratorStep++;
                        return 0.5704237113241106;
                        
            case 557:
            
                        randomGeneratorStep++;
                        return 0.5234887001570314;
                        
            case 558:
            
                        randomGeneratorStep++;
                        return 0.1257292793598026;
                        
            case 559:
            
                        randomGeneratorStep++;
                        return 0.2236615507863462;
                        
            case 560:
            
                        randomGeneratorStep++;
                        return 0.005425414303317666;
                        
            case 561:
            
                        randomGeneratorStep++;
                        return 0.7480599710252136;
                        
            case 562:
            
                        randomGeneratorStep++;
                        return 0.9830812073778361;
                        
            case 563:
            
                        randomGeneratorStep++;
                        return 0.8334841437172145;
                        
            case 564:
            
                        randomGeneratorStep++;
                        return 0.36991526815108955;
                        
            case 565:
            
                        randomGeneratorStep++;
                        return 0.7367172557860613;
                        
            case 566:
            
                        randomGeneratorStep++;
                        return 0.7992830569855869;
                        
            case 567:
            
                        randomGeneratorStep++;
                        return 0.5303262784145772;
                        
            case 568:
            
                        randomGeneratorStep++;
                        return 0.1386588546447456;
                        
            case 569:
            
                        randomGeneratorStep++;
                        return 0.30365279712714255;
                        
            case 570:
            
                        randomGeneratorStep++;
                        return 0.640154909575358;
                        
            case 571:
            
                        randomGeneratorStep++;
                        return 0.4520641646813601;
                        
            case 572:
            
                        randomGeneratorStep++;
                        return 0.676625945372507;
                        
            case 573:
            
                        randomGeneratorStep++;
                        return 0.9886482425499707;
                        
            case 574:
            
                        randomGeneratorStep++;
                        return 0.25971768284216523;
                        
            case 575:
            
                        randomGeneratorStep++;
                        return 0.9853694760240614;
                        
            case 576:
            
                        randomGeneratorStep++;
                        return 0.17878008028492332;
                        
            case 577:
            
                        randomGeneratorStep++;
                        return 0.8202853160910308;
                        
            case 578:
            
                        randomGeneratorStep++;
                        return 0.9904614745173603;
                        
            case 579:
            
                        randomGeneratorStep++;
                        return 0.4529569784644991;
                        
            case 580:
            
                        randomGeneratorStep++;
                        return 0.21111707505770028;
                        
            case 581:
            
                        randomGeneratorStep++;
                        return 0.3120710286311805;
                        
            case 582:
            
                        randomGeneratorStep++;
                        return 0.10776520194485784;
                        
            case 583:
            
                        randomGeneratorStep++;
                        return 0.8744833918754011;
                        
            case 584:
            
                        randomGeneratorStep++;
                        return 0.6287351795472205;
                        
            case 585:
            
                        randomGeneratorStep++;
                        return 0.4506177846342325;
                        
            case 586:
            
                        randomGeneratorStep++;
                        return 0.31833004485815763;
                        
            case 587:
            
                        randomGeneratorStep++;
                        return 0.9954600888304412;
                        
            case 588:
            
                        randomGeneratorStep++;
                        return 0.17845642706379294;
                        
            case 589:
            
                        randomGeneratorStep++;
                        return 0.7287286026403308;
                        
            case 590:
            
                        randomGeneratorStep++;
                        return 0.021077351178973913;
                        
            case 591:
            
                        randomGeneratorStep++;
                        return 0.028544592671096325;
                        
            case 592:
            
                        randomGeneratorStep++;
                        return 0.7284954595379531;
                        
            case 593:
            
                        randomGeneratorStep++;
                        return 0.9361765298526734;
                        
            case 594:
            
                        randomGeneratorStep++;
                        return 0.7001616859342903;
                        
            case 595:
            
                        randomGeneratorStep++;
                        return 0.9059467925690114;
                        
            case 596:
            
                        randomGeneratorStep++;
                        return 0.16915063303895295;
                        
            case 597:
            
                        randomGeneratorStep++;
                        return 0.04990956373512745;
                        
            case 598:
            
                        randomGeneratorStep++;
                        return 0.9705149757210165;
                        
            case 599:
            
                        randomGeneratorStep++;
                        return 0.3413387527689338;
                        
            case 600:
            
                        randomGeneratorStep++;
                        return 0.9785468757618219;
                        
            case 601:
            
                        randomGeneratorStep++;
                        return 0.8401089755352587;
                        
            case 602:
            
                        randomGeneratorStep++;
                        return 0.9403619992081076;
                        
            case 603:
            
                        randomGeneratorStep++;
                        return 0.4251764244399965;
                        
            case 604:
            
                        randomGeneratorStep++;
                        return 0.1498574777506292;
                        
            case 605:
            
                        randomGeneratorStep++;
                        return 0.0761293692048639;
                        
            case 606:
            
                        randomGeneratorStep++;
                        return 0.07337948447093368;
                        
            case 607:
            
                        randomGeneratorStep++;
                        return 0.9091193960048258;
                        
            case 608:
            
                        randomGeneratorStep++;
                        return 0.1538368253968656;
                        
            case 609:
            
                        randomGeneratorStep++;
                        return 0.9709178265184164;
                        
            case 610:
            
                        randomGeneratorStep++;
                        return 0.6299905504565686;
                        
            case 611:
            
                        randomGeneratorStep++;
                        return 0.6970637815538794;
                        
            case 612:
            
                        randomGeneratorStep++;
                        return 0.4650146416388452;
                        
            case 613:
            
                        randomGeneratorStep++;
                        return 0.7227086762432009;
                        
            case 614:
            
                        randomGeneratorStep++;
                        return 0.7014969435986131;
                        
            case 615:
            
                        randomGeneratorStep++;
                        return 0.982923508156091;
                        
            case 616:
            
                        randomGeneratorStep++;
                        return 0.80910584772937;
                        
            case 617:
            
                        randomGeneratorStep++;
                        return 0.3838635717984289;
                        
            case 618:
            
                        randomGeneratorStep++;
                        return 0.2933608144521713;
                        
            case 619:
            
                        randomGeneratorStep++;
                        return 0.4981005236040801;
                        
            case 620:
            
                        randomGeneratorStep++;
                        return 0.23460171627812088;
                        
            case 621:
            
                        randomGeneratorStep++;
                        return 0.10034336592070758;
                        
            case 622:
            
                        randomGeneratorStep++;
                        return 0.8012404013425112;
                        
            case 623:
            
                        randomGeneratorStep++;
                        return 0.7483605183660984;
                        
            case 624:
            
                        randomGeneratorStep++;
                        return 0.4894740041345358;
                        
            case 625:
            
                        randomGeneratorStep++;
                        return 0.5134372122120112;
                        
            case 626:
            
                        randomGeneratorStep++;
                        return 0.6130100197624415;
                        
            case 627:
            
                        randomGeneratorStep++;
                        return 0.3906609620898962;
                        
            case 628:
            
                        randomGeneratorStep++;
                        return 0.34295686800032854;
                        
            case 629:
            
                        randomGeneratorStep++;
                        return 0.6540920049883425;
                        
            case 630:
            
                        randomGeneratorStep++;
                        return 0.018570268992334604;
                        
            case 631:
            
                        randomGeneratorStep++;
                        return 0.6475951683241874;
                        
            case 632:
            
                        randomGeneratorStep++;
                        return 0.1601675853598863;
                        
            case 633:
            
                        randomGeneratorStep++;
                        return 0.44179109181277454;
                        
            case 634:
            
                        randomGeneratorStep++;
                        return 0.38001590711064637;
                        
            case 635:
            
                        randomGeneratorStep++;
                        return 0.5801931221503764;
                        
            case 636:
            
                        randomGeneratorStep++;
                        return 0.14236600580625236;
                        
            case 637:
            
                        randomGeneratorStep++;
                        return 0.5262118510436267;
                        
            case 638:
            
                        randomGeneratorStep++;
                        return 0.07007789658382535;
                        
            case 639:
            
                        randomGeneratorStep++;
                        return 0.5465128500945866;
                        
            case 640:
            
                        randomGeneratorStep++;
                        return 0.1650803480297327;
                        
            case 641:
            
                        randomGeneratorStep++;
                        return 0.7571100506465882;
                        
            case 642:
            
                        randomGeneratorStep++;
                        return 0.6007212756667286;
                        
            case 643:
            
                        randomGeneratorStep++;
                        return 0.3058604209218174;
                        
            case 644:
            
                        randomGeneratorStep++;
                        return 0.033992580603808165;
                        
            case 645:
            
                        randomGeneratorStep++;
                        return 0.6385215020272881;
                        
            case 646:
            
                        randomGeneratorStep++;
                        return 0.1675845687277615;
                        
            case 647:
            
                        randomGeneratorStep++;
                        return 0.03172124666161835;
                        
            case 648:
            
                        randomGeneratorStep++;
                        return 0.4096087059006095;
                        
            case 649:
            
                        randomGeneratorStep++;
                        return 0.9360578283667564;
                        
            case 650:
            
                        randomGeneratorStep++;
                        return 0.33909597410820425;
                        
            case 651:
            
                        randomGeneratorStep++;
                        return 0.494781669229269;
                        
            case 652:
            
                        randomGeneratorStep++;
                        return 0.00012129126116633415;
                        
            case 653:
            
                        randomGeneratorStep++;
                        return 0.8257952106650919;
                        
            case 654:
            
                        randomGeneratorStep++;
                        return 0.08631017967127264;
                        
            case 655:
            
                        randomGeneratorStep++;
                        return 0.46818044874817133;
                        
            case 656:
            
                        randomGeneratorStep++;
                        return 0.28983599739149213;
                        
            case 657:
            
                        randomGeneratorStep++;
                        return 0.10031885770149529;
                        
            case 658:
            
                        randomGeneratorStep++;
                        return 0.4906650858465582;
                        
            case 659:
            
                        randomGeneratorStep++;
                        return 0.26204171567223966;
                        
            case 660:
            
                        randomGeneratorStep++;
                        return 0.8146888564806432;
                        
            case 661:
            
                        randomGeneratorStep++;
                        return 0.3421877780929208;
                        
            case 662:
            
                        randomGeneratorStep++;
                        return 0.38073728582821786;
                        
            case 663:
            
                        randomGeneratorStep++;
                        return 0.24845936917699873;
                        
            case 664:
            
                        randomGeneratorStep++;
                        return 0.2481896656099707;
                        
            case 665:
            
                        randomGeneratorStep++;
                        return 0.45695916563272476;
                        
            case 666:
            
                        randomGeneratorStep++;
                        return 0.6012461422942579;
                        
            case 667:
            
                        randomGeneratorStep++;
                        return 0.9581744908355176;
                        
            case 668:
            
                        randomGeneratorStep++;
                        return 0.8212526913266629;
                        
            case 669:
            
                        randomGeneratorStep++;
                        return 0.22921115043573081;
                        
            case 670:
            
                        randomGeneratorStep++;
                        return 0.018146823858842254;
                        
            case 671:
            
                        randomGeneratorStep++;
                        return 0.5765384661499411;
                        
            case 672:
            
                        randomGeneratorStep++;
                        return 0.12271446199156344;
                        
            case 673:
            
                        randomGeneratorStep++;
                        return 0.67863440932706;
                        
            case 674:
            
                        randomGeneratorStep++;
                        return 0.7592403651215136;
                        
            case 675:
            
                        randomGeneratorStep++;
                        return 0.9266719587612897;
                        
            case 676:
            
                        randomGeneratorStep++;
                        return 0.7812107093632221;
                        
            case 677:
            
                        randomGeneratorStep++;
                        return 0.22621505870483816;
                        
            case 678:
            
                        randomGeneratorStep++;
                        return 0.7096322362776846;
                        
            case 679:
            
                        randomGeneratorStep++;
                        return 0.8420721201691777;
                        
            case 680:
            
                        randomGeneratorStep++;
                        return 0.10058132978156209;
                        
            case 681:
            
                        randomGeneratorStep++;
                        return 0.4582547426689416;
                        
            case 682:
            
                        randomGeneratorStep++;
                        return 0.2716129997279495;
                        
            case 683:
            
                        randomGeneratorStep++;
                        return 0.3262749332934618;
                        
            case 684:
            
                        randomGeneratorStep++;
                        return 0.48116746288724244;
                        
            case 685:
            
                        randomGeneratorStep++;
                        return 0.3950675141531974;
                        
            case 686:
            
                        randomGeneratorStep++;
                        return 0.5821194285526872;
                        
            case 687:
            
                        randomGeneratorStep++;
                        return 0.09897630917839706;
                        
            case 688:
            
                        randomGeneratorStep++;
                        return 0.8898062654770911;
                        
            case 689:
            
                        randomGeneratorStep++;
                        return 0.5423413584940135;
                        
            case 690:
            
                        randomGeneratorStep++;
                        return 0.144532228121534;
                        
            case 691:
            
                        randomGeneratorStep++;
                        return 0.7537633569445461;
                        
            case 692:
            
                        randomGeneratorStep++;
                        return 0.5474976843688637;
                        
            case 693:
            
                        randomGeneratorStep++;
                        return 0.9488542079925537;
                        
            case 694:
            
                        randomGeneratorStep++;
                        return 0.8201551910024136;
                        
            case 695:
            
                        randomGeneratorStep++;
                        return 0.5361223323270679;
                        
            case 696:
            
                        randomGeneratorStep++;
                        return 0.5431442153640091;
                        
            case 697:
            
                        randomGeneratorStep++;
                        return 0.27785701723769307;
                        
            case 698:
            
                        randomGeneratorStep++;
                        return 0.9045588988810778;
                        
            case 699:
            
                        randomGeneratorStep++;
                        return 0.2985084082465619;
                        
            case 700:
            
                        randomGeneratorStep++;
                        return 0.26677032210864127;
                        
            case 701:
            
                        randomGeneratorStep++;
                        return 0.9860986098647118;
                        
            case 702:
            
                        randomGeneratorStep++;
                        return 0.1035692582372576;
                        
            case 703:
            
                        randomGeneratorStep++;
                        return 0.6566393573302776;
                        
            case 704:
            
                        randomGeneratorStep++;
                        return 0.9058098702225834;
                        
            case 705:
            
                        randomGeneratorStep++;
                        return 0.7093400543089956;
                        
            case 706:
            
                        randomGeneratorStep++;
                        return 0.6552898536901921;
                        
            case 707:
            
                        randomGeneratorStep++;
                        return 0.6801135705318302;
                        
            case 708:
            
                        randomGeneratorStep++;
                        return 0.5377543808426708;
                        
            case 709:
            
                        randomGeneratorStep++;
                        return 0.5693092634901404;
                        
            case 710:
            
                        randomGeneratorStep++;
                        return 0.009240854997187853;
                        
            case 711:
            
                        randomGeneratorStep++;
                        return 0.27323274756781757;
                        
            case 712:
            
                        randomGeneratorStep++;
                        return 0.02632701746188104;
                        
            case 713:
            
                        randomGeneratorStep++;
                        return 0.6197178328875452;
                        
            case 714:
            
                        randomGeneratorStep++;
                        return 0.26730433059856296;
                        
            case 715:
            
                        randomGeneratorStep++;
                        return 0.6334241756703705;
                        
            case 716:
            
                        randomGeneratorStep++;
                        return 0.5039916874375194;
                        
            case 717:
            
                        randomGeneratorStep++;
                        return 0.6879443682264537;
                        
            case 718:
            
                        randomGeneratorStep++;
                        return 0.7788905249908566;
                        
            case 719:
            
                        randomGeneratorStep++;
                        return 0.21117151714861393;
                        
            case 720:
            
                        randomGeneratorStep++;
                        return 0.8228352118749171;
                        
            case 721:
            
                        randomGeneratorStep++;
                        return 0.9979528016410768;
                        
            case 722:
            
                        randomGeneratorStep++;
                        return 0.31054697604849935;
                        
            case 723:
            
                        randomGeneratorStep++;
                        return 0.26463100919499993;
                        
            case 724:
            
                        randomGeneratorStep++;
                        return 0.826274367980659;
                        
            case 725:
            
                        randomGeneratorStep++;
                        return 0.18056162167340517;
                        
            case 726:
            
                        randomGeneratorStep++;
                        return 0.0332524199038744;
                        
            case 727:
            
                        randomGeneratorStep++;
                        return 0.05774113116785884;
                        
            case 728:
            
                        randomGeneratorStep++;
                        return 0.25347281456924975;
                        
            case 729:
            
                        randomGeneratorStep++;
                        return 0.7032989559229463;
                        
            case 730:
            
                        randomGeneratorStep++;
                        return 0.8280266062356532;
                        
            case 731:
            
                        randomGeneratorStep++;
                        return 0.7654288567136973;
                        
            case 732:
            
                        randomGeneratorStep++;
                        return 0.2830500362906605;
                        
            case 733:
            
                        randomGeneratorStep++;
                        return 0.7975386425387114;
                        
            case 734:
            
                        randomGeneratorStep++;
                        return 0.5563897441606969;
                        
            case 735:
            
                        randomGeneratorStep++;
                        return 0.05420112097635865;
                        
            case 736:
            
                        randomGeneratorStep++;
                        return 0.6301213873084635;
                        
            case 737:
            
                        randomGeneratorStep++;
                        return 0.6214350750669837;
                        
            case 738:
            
                        randomGeneratorStep++;
                        return 0.48877955111674964;
                        
            case 739:
            
                        randomGeneratorStep++;
                        return 0.3270387996453792;
                        
            case 740:
            
                        randomGeneratorStep++;
                        return 0.11016073869541287;
                        
            case 741:
            
                        randomGeneratorStep++;
                        return 0.721992748323828;
                        
            case 742:
            
                        randomGeneratorStep++;
                        return 0.7125915065407753;
                        
            case 743:
            
                        randomGeneratorStep++;
                        return 0.6389816382434219;
                        
            case 744:
            
                        randomGeneratorStep++;
                        return 0.07302144262939692;
                        
            case 745:
            
                        randomGeneratorStep++;
                        return 0.11712582176551223;
                        
            case 746:
            
                        randomGeneratorStep++;
                        return 0.42186585906893015;
                        
            case 747:
            
                        randomGeneratorStep++;
                        return 0.13082509022206068;
                        
            case 748:
            
                        randomGeneratorStep++;
                        return 0.7841983137186617;
                        
            case 749:
            
                        randomGeneratorStep++;
                        return 0.6934291252400726;
                        
            case 750:
            
                        randomGeneratorStep++;
                        return 0.15624994924291968;
                        
            case 751:
            
                        randomGeneratorStep++;
                        return 0.5786404081154615;
                        
            case 752:
            
                        randomGeneratorStep++;
                        return 0.8962817799765617;
                        
            case 753:
            
                        randomGeneratorStep++;
                        return 0.666559724137187;
                        
            case 754:
            
                        randomGeneratorStep++;
                        return 0.8231574548408389;
                        
            case 755:
            
                        randomGeneratorStep++;
                        return 0.40868543926626444;
                        
            case 756:
            
                        randomGeneratorStep++;
                        return 0.9408214949071407;
                        
            case 757:
            
                        randomGeneratorStep++;
                        return 0.18727752636186779;
                        
            case 758:
            
                        randomGeneratorStep++;
                        return 0.5541877401992679;
                        
            case 759:
            
                        randomGeneratorStep++;
                        return 0.8183834527153522;
                        
            case 760:
            
                        randomGeneratorStep++;
                        return 0.9936666714493185;
                        
            case 761:
            
                        randomGeneratorStep++;
                        return 0.10911546438001096;
                        
            case 762:
            
                        randomGeneratorStep++;
                        return 0.7019840779248625;
                        
            case 763:
            
                        randomGeneratorStep++;
                        return 0.9816494346596301;
                        
            case 764:
            
                        randomGeneratorStep++;
                        return 0.2151464947964996;
                        
            case 765:
            
                        randomGeneratorStep++;
                        return 0.49746919074095786;
                        
            case 766:
            
                        randomGeneratorStep++;
                        return 0.22028222610242665;
                        
            case 767:
            
                        randomGeneratorStep++;
                        return 0.6946004030760378;
                        
            case 768:
            
                        randomGeneratorStep++;
                        return 0.4509867934975773;
                        
            case 769:
            
                        randomGeneratorStep++;
                        return 0.07729194709099829;
                        
            case 770:
            
                        randomGeneratorStep++;
                        return 0.48069052351638675;
                        
            case 771:
            
                        randomGeneratorStep++;
                        return 0.7337314926553518;
                        
            case 772:
            
                        randomGeneratorStep++;
                        return 0.7229611361399293;
                        
            case 773:
            
                        randomGeneratorStep++;
                        return 0.9512285888195038;
                        
            case 774:
            
                        randomGeneratorStep++;
                        return 0.9166760691441596;
                        
            case 775:
            
                        randomGeneratorStep++;
                        return 0.9650190123356879;
                        
            case 776:
            
                        randomGeneratorStep++;
                        return 0.7661529253236949;
                        
            case 777:
            
                        randomGeneratorStep++;
                        return 0.06688943901099265;
                        
            case 778:
            
                        randomGeneratorStep++;
                        return 0.44833796937018633;
                        
            case 779:
            
                        randomGeneratorStep++;
                        return 0.8120381224434823;
                        
            case 780:
            
                        randomGeneratorStep++;
                        return 0.283737471094355;
                        
            case 781:
            
                        randomGeneratorStep++;
                        return 0.7813255349174142;
                        
            case 782:
            
                        randomGeneratorStep++;
                        return 0.5031262894626707;
                        
            case 783:
            
                        randomGeneratorStep++;
                        return 0.11462906328961253;
                        
            case 784:
            
                        randomGeneratorStep++;
                        return 0.3016780798789114;
                        
            case 785:
            
                        randomGeneratorStep++;
                        return 0.05540094361640513;
                        
            case 786:
            
                        randomGeneratorStep++;
                        return 0.4378088938537985;
                        
            case 787:
            
                        randomGeneratorStep++;
                        return 0.3540312871336937;
                        
            case 788:
            
                        randomGeneratorStep++;
                        return 0.7213965293485671;
                        
            case 789:
            
                        randomGeneratorStep++;
                        return 0.2977543557062745;
                        
            case 790:
            
                        randomGeneratorStep++;
                        return 0.22078538429923356;
                        
            case 791:
            
                        randomGeneratorStep++;
                        return 0.5588587338570505;
                        
            case 792:
            
                        randomGeneratorStep++;
                        return 0.17756839515641332;
                        
            case 793:
            
                        randomGeneratorStep++;
                        return 0.9442434723023325;
                        
            case 794:
            
                        randomGeneratorStep++;
                        return 0.2618422566447407;
                        
            case 795:
            
                        randomGeneratorStep++;
                        return 0.3724029455333948;
                        
            case 796:
            
                        randomGeneratorStep++;
                        return 0.07093205582350492;
                        
            case 797:
            
                        randomGeneratorStep++;
                        return 0.7895572469569743;
                        
            case 798:
            
                        randomGeneratorStep++;
                        return 0.5791507514659315;
                        
            case 799:
            
                        randomGeneratorStep++;
                        return 0.8658134683500975;
                        
            case 800:
            
                        randomGeneratorStep++;
                        return 0.17372938967309892;
                        
            case 801:
            
                        randomGeneratorStep++;
                        return 0.3416196710895747;
                        
            case 802:
            
                        randomGeneratorStep++;
                        return 0.40363531513139606;
                        
            case 803:
            
                        randomGeneratorStep++;
                        return 0.5758265892509371;
                        
            case 804:
            
                        randomGeneratorStep++;
                        return 0.05867949267849326;
                        
            case 805:
            
                        randomGeneratorStep++;
                        return 0.6542826748918742;
                        
            case 806:
            
                        randomGeneratorStep++;
                        return 0.16445449367165565;
                        
            case 807:
            
                        randomGeneratorStep++;
                        return 0.9927499371115118;
                        
            case 808:
            
                        randomGeneratorStep++;
                        return 0.5955666310619563;
                        
            case 809:
            
                        randomGeneratorStep++;
                        return 0.6351994825527072;
                        
            case 810:
            
                        randomGeneratorStep++;
                        return 0.967126706847921;
                        
            case 811:
            
                        randomGeneratorStep++;
                        return 0.8519648434594274;
                        
            case 812:
            
                        randomGeneratorStep++;
                        return 0.7234397868160158;
                        
            case 813:
            
                        randomGeneratorStep++;
                        return 0.01634858106262982;
                        
            case 814:
            
                        randomGeneratorStep++;
                        return 0.9298991090618074;
                        
            case 815:
            
                        randomGeneratorStep++;
                        return 0.343395777978003;
                        
            case 816:
            
                        randomGeneratorStep++;
                        return 0.9581021280027926;
                        
            case 817:
            
                        randomGeneratorStep++;
                        return 0.2493088603951037;
                        
            case 818:
            
                        randomGeneratorStep++;
                        return 0.9940043305978179;
                        
            case 819:
            
                        randomGeneratorStep++;
                        return 0.4318309526424855;
                        
            case 820:
            
                        randomGeneratorStep++;
                        return 0.9628787520341575;
                        
            case 821:
            
                        randomGeneratorStep++;
                        return 0.8099324207287282;
                        
            case 822:
            
                        randomGeneratorStep++;
                        return 0.35121432575397193;
                        
            case 823:
            
                        randomGeneratorStep++;
                        return 0.4434755714610219;
                        
            case 824:
            
                        randomGeneratorStep++;
                        return 0.33473162073642015;
                        
            case 825:
            
                        randomGeneratorStep++;
                        return 0.6665095852222294;
                        
            case 826:
            
                        randomGeneratorStep++;
                        return 0.36179666803218424;
                        
            case 827:
            
                        randomGeneratorStep++;
                        return 0.39207254839129746;
                        
            case 828:
            
                        randomGeneratorStep++;
                        return 0.3871508901938796;
                        
            case 829:
            
                        randomGeneratorStep++;
                        return 0.20562531030736864;
                        
            case 830:
            
                        randomGeneratorStep++;
                        return 0.5693099114578217;
                        
            case 831:
            
                        randomGeneratorStep++;
                        return 0.29958345694467425;
                        
            case 832:
            
                        randomGeneratorStep++;
                        return 0.7900372606236488;
                        
            case 833:
            
                        randomGeneratorStep++;
                        return 0.5520629605744034;
                        
            case 834:
            
                        randomGeneratorStep++;
                        return 0.02180816908366978;
                        
            case 835:
            
                        randomGeneratorStep++;
                        return 0.48447018838487566;
                        
            case 836:
            
                        randomGeneratorStep++;
                        return 0.10246483492664993;
                        
            case 837:
            
                        randomGeneratorStep++;
                        return 0.5017602858133614;
                        
            case 838:
            
                        randomGeneratorStep++;
                        return 0.03360534040257335;
                        
            case 839:
            
                        randomGeneratorStep++;
                        return 0.023343718610703945;
                        
            case 840:
            
                        randomGeneratorStep++;
                        return 0.44331529876217246;
                        
            case 841:
            
                        randomGeneratorStep++;
                        return 0.0027167568914592266;
                        
            case 842:
            
                        randomGeneratorStep++;
                        return 0.19588554254733026;
                        
            case 843:
            
                        randomGeneratorStep++;
                        return 0.40502624749206007;
                        
            case 844:
            
                        randomGeneratorStep++;
                        return 0.27073548058979213;
                        
            case 845:
            
                        randomGeneratorStep++;
                        return 0.47844297997653484;
                        
            case 846:
            
                        randomGeneratorStep++;
                        return 0.9051932231523097;
                        
            case 847:
            
                        randomGeneratorStep++;
                        return 0.19881045073270798;
                        
            case 848:
            
                        randomGeneratorStep++;
                        return 0.8746859552338719;
                        
            case 849:
            
                        randomGeneratorStep++;
                        return 0.958070904482156;
                        
            case 850:
            
                        randomGeneratorStep++;
                        return 0.2654263156000525;
                        
            case 851:
            
                        randomGeneratorStep++;
                        return 0.5237864232622087;
                        
            case 852:
            
                        randomGeneratorStep++;
                        return 0.31134706432931125;
                        
            case 853:
            
                        randomGeneratorStep++;
                        return 0.32998760091140866;
                        
            case 854:
            
                        randomGeneratorStep++;
                        return 0.582255887798965;
                        
            case 855:
            
                        randomGeneratorStep++;
                        return 0.19971976010128856;
                        
            case 856:
            
                        randomGeneratorStep++;
                        return 0.24047823599539697;
                        
            case 857:
            
                        randomGeneratorStep++;
                        return 0.5693679004907608;
                        
            case 858:
            
                        randomGeneratorStep++;
                        return 0.8703465331345797;
                        
            case 859:
            
                        randomGeneratorStep++;
                        return 0.13741203118115664;
                        
            case 860:
            
                        randomGeneratorStep++;
                        return 0.9838808218482882;
                        
            case 861:
            
                        randomGeneratorStep++;
                        return 0.8548279455862939;
                        
            case 862:
            
                        randomGeneratorStep++;
                        return 0.5418002314399928;
                        
            case 863:
            
                        randomGeneratorStep++;
                        return 0.08461065916344523;
                        
            case 864:
            
                        randomGeneratorStep++;
                        return 0.9227566870395094;
                        
            case 865:
            
                        randomGeneratorStep++;
                        return 0.48927351785823703;
                        
            case 866:
            
                        randomGeneratorStep++;
                        return 0.7832448082044721;
                        
            case 867:
            
                        randomGeneratorStep++;
                        return 0.5453532559331506;
                        
            case 868:
            
                        randomGeneratorStep++;
                        return 0.2188392907846719;
                        
            case 869:
            
                        randomGeneratorStep++;
                        return 0.1961841331794858;
                        
            case 870:
            
                        randomGeneratorStep++;
                        return 0.6408297787420452;
                        
            case 871:
            
                        randomGeneratorStep++;
                        return 0.06447827466763556;
                        
            case 872:
            
                        randomGeneratorStep++;
                        return 0.9428865984082222;
                        
            case 873:
            
                        randomGeneratorStep++;
                        return 0.4309395768214017;
                        
            case 874:
            
                        randomGeneratorStep++;
                        return 0.9850215397309512;
                        
            case 875:
            
                        randomGeneratorStep++;
                        return 0.6515499243978411;
                        
            case 876:
            
                        randomGeneratorStep++;
                        return 0.5304333332460374;
                        
            case 877:
            
                        randomGeneratorStep++;
                        return 0.4217778006568551;
                        
            case 878:
            
                        randomGeneratorStep++;
                        return 0.9957130111288279;
                        
            case 879:
            
                        randomGeneratorStep++;
                        return 0.7734118020161986;
                        
            case 880:
            
                        randomGeneratorStep++;
                        return 0.5293497282546014;
                        
            case 881:
            
                        randomGeneratorStep++;
                        return 0.92812131321989;
                        
            case 882:
            
                        randomGeneratorStep++;
                        return 0.16323115210980177;
                        
            case 883:
            
                        randomGeneratorStep++;
                        return 0.6182718533091247;
                        
            case 884:
            
                        randomGeneratorStep++;
                        return 0.8505842869635671;
                        
            case 885:
            
                        randomGeneratorStep++;
                        return 0.6575971569400281;
                        
            case 886:
            
                        randomGeneratorStep++;
                        return 0.15657024271786213;
                        
            case 887:
            
                        randomGeneratorStep++;
                        return 0.05963782174512744;
                        
            case 888:
            
                        randomGeneratorStep++;
                        return 0.7722618370316923;
                        
            case 889:
            
                        randomGeneratorStep++;
                        return 0.20057699154131114;
                        
            case 890:
            
                        randomGeneratorStep++;
                        return 0.8076617827173322;
                        
            case 891:
            
                        randomGeneratorStep++;
                        return 0.31808055471628904;
                        
            case 892:
            
                        randomGeneratorStep++;
                        return 0.7714549666270614;
                        
            case 893:
            
                        randomGeneratorStep++;
                        return 0.8106780950911343;
                        
            case 894:
            
                        randomGeneratorStep++;
                        return 0.10248909378424287;
                        
            case 895:
            
                        randomGeneratorStep++;
                        return 0.44779950310476124;
                        
            case 896:
            
                        randomGeneratorStep++;
                        return 0.9087680177763104;
                        
            case 897:
            
                        randomGeneratorStep++;
                        return 0.008795462548732758;
                        
            case 898:
            
                        randomGeneratorStep++;
                        return 0.012616922380402684;
                        
            case 899:
            
                        randomGeneratorStep++;
                        return 0.15496130078099668;
                        
            case 900:
            
                        randomGeneratorStep++;
                        return 0.8869291951414198;
                        
            case 901:
            
                        randomGeneratorStep++;
                        return 0.31445727148093283;
                        
            case 902:
            
                        randomGeneratorStep++;
                        return 0.34748575021512806;
                        
            case 903:
            
                        randomGeneratorStep++;
                        return 0.6901580004487187;
                        
            case 904:
            
                        randomGeneratorStep++;
                        return 0.825750368880108;
                        
            case 905:
            
                        randomGeneratorStep++;
                        return 0.6149292066693306;
                        
            case 906:
            
                        randomGeneratorStep++;
                        return 0.9137409199029207;
                        
            case 907:
            
                        randomGeneratorStep++;
                        return 0.6623647955711931;
                        
            case 908:
            
                        randomGeneratorStep++;
                        return 0.7024488421157002;
                        
            case 909:
            
                        randomGeneratorStep++;
                        return 0.23102062940597534;
                        
            case 910:
            
                        randomGeneratorStep++;
                        return 0.07921436661854386;
                        
            case 911:
            
                        randomGeneratorStep++;
                        return 0.4989845994859934;
                        
            case 912:
            
                        randomGeneratorStep++;
                        return 0.37476449692621827;
                        
            case 913:
            
                        randomGeneratorStep++;
                        return 0.3682353908661753;
                        
            case 914:
            
                        randomGeneratorStep++;
                        return 0.9914690393488854;
                        
            case 915:
            
                        randomGeneratorStep++;
                        return 0.349599196575582;
                        
            case 916:
            
                        randomGeneratorStep++;
                        return 0.4587412909604609;
                        
            case 917:
            
                        randomGeneratorStep++;
                        return 0.49527633539400995;
                        
            case 918:
            
                        randomGeneratorStep++;
                        return 0.9421395945828408;
                        
            case 919:
            
                        randomGeneratorStep++;
                        return 0.1841766918078065;
                        
            case 920:
            
                        randomGeneratorStep++;
                        return 0.5717735993675888;
                        
            case 921:
            
                        randomGeneratorStep++;
                        return 0.19999407068826258;
                        
            case 922:
            
                        randomGeneratorStep++;
                        return 0.13075331505388021;
                        
            case 923:
            
                        randomGeneratorStep++;
                        return 0.675126641523093;
                        
            case 924:
            
                        randomGeneratorStep++;
                        return 0.7870952538214624;
                        
            case 925:
            
                        randomGeneratorStep++;
                        return 0.5944844835903496;
                        
            case 926:
            
                        randomGeneratorStep++;
                        return 0.04004107229411602;
                        
            case 927:
            
                        randomGeneratorStep++;
                        return 0.4995118884835392;
                        
            case 928:
            
                        randomGeneratorStep++;
                        return 0.6898223098833114;
                        
            case 929:
            
                        randomGeneratorStep++;
                        return 0.24823492369614542;
                        
            case 930:
            
                        randomGeneratorStep++;
                        return 0.2507127746939659;
                        
            case 931:
            
                        randomGeneratorStep++;
                        return 0.10800702590495348;
                        
            case 932:
            
                        randomGeneratorStep++;
                        return 0.6345280567184091;
                        
            case 933:
            
                        randomGeneratorStep++;
                        return 0.020293005276471376;
                        
            case 934:
            
                        randomGeneratorStep++;
                        return 0.6738721483852714;
                        
            case 935:
            
                        randomGeneratorStep++;
                        return 0.31247864477336407;
                        
            case 936:
            
                        randomGeneratorStep++;
                        return 0.4924848508089781;
                        
            case 937:
            
                        randomGeneratorStep++;
                        return 0.8347513149492443;
                        
            case 938:
            
                        randomGeneratorStep++;
                        return 0.435922222211957;
                        
            case 939:
            
                        randomGeneratorStep++;
                        return 0.7165842724498361;
                        
            case 940:
            
                        randomGeneratorStep++;
                        return 0.001860790653154254;
                        
            case 941:
            
                        randomGeneratorStep++;
                        return 0.8085676564369351;
                        
            case 942:
            
                        randomGeneratorStep++;
                        return 0.30510238627903163;
                        
            case 943:
            
                        randomGeneratorStep++;
                        return 0.06429454870522022;
                        
            case 944:
            
                        randomGeneratorStep++;
                        return 0.04348710714839399;
                        
            case 945:
            
                        randomGeneratorStep++;
                        return 0.8363228377420455;
                        
            case 946:
            
                        randomGeneratorStep++;
                        return 0.1959924113471061;
                        
            case 947:
            
                        randomGeneratorStep++;
                        return 0.11450542067177594;
                        
            case 948:
            
                        randomGeneratorStep++;
                        return 0.30571608571335673;
                        
            case 949:
            
                        randomGeneratorStep++;
                        return 0.6649046833626926;
                        
            case 950:
            
                        randomGeneratorStep++;
                        return 0.18581357295624912;
                        
            case 951:
            
                        randomGeneratorStep++;
                        return 0.9838699968531728;
                        
            case 952:
            
                        randomGeneratorStep++;
                        return 0.540036209160462;
                        
            case 953:
            
                        randomGeneratorStep++;
                        return 0.5224107017274946;
                        
            case 954:
            
                        randomGeneratorStep++;
                        return 0.9874230034183711;
                        
            case 955:
            
                        randomGeneratorStep++;
                        return 0.9842438420746475;
                        
            case 956:
            
                        randomGeneratorStep++;
                        return 0.36708731041289866;
                        
            case 957:
            
                        randomGeneratorStep++;
                        return 0.3747565494850278;
                        
            case 958:
            
                        randomGeneratorStep++;
                        return 0.7825445630587637;
                        
            case 959:
            
                        randomGeneratorStep++;
                        return 0.893770431401208;
                        
            case 960:
            
                        randomGeneratorStep++;
                        return 0.3321892770472914;
                        
            case 961:
            
                        randomGeneratorStep++;
                        return 0.024738028878346086;
                        
            case 962:
            
                        randomGeneratorStep++;
                        return 0.5393839471507818;
                        
            case 963:
            
                        randomGeneratorStep++;
                        return 0.27021085121668875;
                        
            case 964:
            
                        randomGeneratorStep++;
                        return 0.6680135643109679;
                        
            case 965:
            
                        randomGeneratorStep++;
                        return 0.42551949992775917;
                        
            case 966:
            
                        randomGeneratorStep++;
                        return 0.9188531273975968;
                        
            case 967:
            
                        randomGeneratorStep++;
                        return 0.15259068529121578;
                        
            case 968:
            
                        randomGeneratorStep++;
                        return 0.288390452042222;
                        
            case 969:
            
                        randomGeneratorStep++;
                        return 0.272413081722334;
                        
            case 970:
            
                        randomGeneratorStep++;
                        return 0.3069404475390911;
                        
            case 971:
            
                        randomGeneratorStep++;
                        return 0.7680301214568317;
                        
            case 972:
            
                        randomGeneratorStep++;
                        return 0.06522355671040714;
                        
            case 973:
            
                        randomGeneratorStep++;
                        return 0.36906488868407905;
                        
            case 974:
            
                        randomGeneratorStep++;
                        return 0.5834670804906636;
                        
            case 975:
            
                        randomGeneratorStep++;
                        return 0.16849906439892948;
                        
            case 976:
            
                        randomGeneratorStep++;
                        return 0.2782029209192842;
                        
            case 977:
            
                        randomGeneratorStep++;
                        return 0.3694224755745381;
                        
            case 978:
            
                        randomGeneratorStep++;
                        return 0.09006552724167705;
                        
            case 979:
            
                        randomGeneratorStep++;
                        return 0.29565111570991576;
                        
            case 980:
            
                        randomGeneratorStep++;
                        return 0.4330635902006179;
                        
            case 981:
            
                        randomGeneratorStep++;
                        return 0.40071627707220614;
                        
            case 982:
            
                        randomGeneratorStep++;
                        return 0.7282371947076172;
                        
            case 983:
            
                        randomGeneratorStep++;
                        return 0.34720833878964186;
                        
            case 984:
            
                        randomGeneratorStep++;
                        return 0.6139138641301543;
                        
            case 985:
            
                        randomGeneratorStep++;
                        return 0.15505756856873631;
                        
            case 986:
            
                        randomGeneratorStep++;
                        return 0.6688474109396338;
                        
            case 987:
            
                        randomGeneratorStep++;
                        return 0.016413724748417735;
                        
            case 988:
            
                        randomGeneratorStep++;
                        return 0.1548802200704813;
                        
            case 989:
            
                        randomGeneratorStep++;
                        return 0.7032427093945444;
                        
            case 990:
            
                        randomGeneratorStep++;
                        return 0.03975674160756171;
                        
            case 991:
            
                        randomGeneratorStep++;
                        return 0.44285824336111546;
                        
            case 992:
            
                        randomGeneratorStep++;
                        return 0.4040711782872677;
                        
            case 993:
            
                        randomGeneratorStep++;
                        return 0.3645318765193224;
                        
            case 994:
            
                        randomGeneratorStep++;
                        return 0.5004373653791845;
                        
            case 995:
            
                        randomGeneratorStep++;
                        return 0.3376766329165548;
                        
            case 996:
            
                        randomGeneratorStep++;
                        return 0.4086138769052923;
                        
            case 997:
            
                        randomGeneratorStep++;
                        return 0.817066818010062;
                        
            case 998:
            
                        randomGeneratorStep++;
                        return 0.2813735504169017;
                        
            case 999:
            
                        randomGeneratorStep++;
                        return 0.6702947830781341;
                        
            case 1000:
            
                        randomGeneratorStep++;
                        return 0.6704400682356209;
                        
            case 1001:
            
                        randomGeneratorStep++;
                        return 0.3273452543653548;
                        
            case 1002:
            
                        randomGeneratorStep++;
                        return 0.7452469964046031;
                        
            case 1003:
            
                        randomGeneratorStep++;
                        return 0.7650384460575879;
                        
            case 1004:
            
                        randomGeneratorStep++;
                        return 0.8775487102102488;
                        
            case 1005:
            
                        randomGeneratorStep++;
                        return 0.46439522528089583;
                        
            case 1006:
            
                        randomGeneratorStep++;
                        return 0.17859637388028204;
                        
            case 1007:
            
                        randomGeneratorStep++;
                        return 0.15165174915455282;
                        
            case 1008:
            
                        randomGeneratorStep++;
                        return 0.17861194373108447;
                        
            case 1009:
            
                        randomGeneratorStep++;
                        return 0.30241161142475903;
                        
            case 1010:
            
                        randomGeneratorStep++;
                        return 0.8220146542880684;
                        
            case 1011:
            
                        randomGeneratorStep++;
                        return 0.7218518480658531;
                        
            case 1012:
            
                        randomGeneratorStep++;
                        return 0.36841875594109297;
                        
            case 1013:
            
                        randomGeneratorStep++;
                        return 0.11621058685705066;
                        
            case 1014:
            
                        randomGeneratorStep++;
                        return 0.42519664391875267;
                        
            case 1015:
            
                        randomGeneratorStep++;
                        return 0.950400416739285;
                        
            case 1016:
            
                        randomGeneratorStep++;
                        return 0.6763102223630995;
                        
            case 1017:
            
                        randomGeneratorStep++;
                        return 0.8747413109522313;
                        
            case 1018:
            
                        randomGeneratorStep++;
                        return 0.1171417054720223;
                        
            case 1019:
            
                        randomGeneratorStep++;
                        return 0.06615979969501495;
                        
            case 1020:
            
                        randomGeneratorStep++;
                        return 0.30800765682943165;
                        
            case 1021:
            
                        randomGeneratorStep++;
                        return 0.4780245325528085;
                        
            case 1022:
            
                        randomGeneratorStep++;
                        return 0.35968677536584437;
                        
            case 1023:
            
                        randomGeneratorStep++;
                        return 0.8668919417541474;
                        
            case 1024:
            
                        randomGeneratorStep++;
                        return 0.7582837578374892;
                        
            case 1025:
            
                        randomGeneratorStep++;
                        return 0.07236883440054953;
                        
            case 1026:
            
                        randomGeneratorStep++;
                        return 0.13763219001702964;
                        
            case 1027:
            
                        randomGeneratorStep++;
                        return 0.7698053845670074;
                        
            case 1028:
            
                        randomGeneratorStep++;
                        return 0.8746335317846388;
                        
            case 1029:
            
                        randomGeneratorStep++;
                        return 0.5552155789919198;
                        
            case 1030:
            
                        randomGeneratorStep++;
                        return 0.8999153305776417;
                        
            case 1031:
            
                        randomGeneratorStep++;
                        return 0.8945222261827439;
                        
            case 1032:
            
                        randomGeneratorStep++;
                        return 0.6221397055778652;
                        
            case 1033:
            
                        randomGeneratorStep++;
                        return 0.6332505736500025;
                        
            case 1034:
            
                        randomGeneratorStep++;
                        return 0.43201639619655907;
                        
            case 1035:
            
                        randomGeneratorStep++;
                        return 0.4401049178559333;
                        
            case 1036:
            
                        randomGeneratorStep++;
                        return 0.9529913882724941;
                        
            case 1037:
            
                        randomGeneratorStep++;
                        return 0.7045741609763354;
                        
            case 1038:
            
                        randomGeneratorStep++;
                        return 0.43906425568275154;
                        
            case 1039:
            
                        randomGeneratorStep++;
                        return 0.003261344274505973;
                        
            case 1040:
            
                        randomGeneratorStep++;
                        return 0.31187356705777347;
                        
            case 1041:
            
                        randomGeneratorStep++;
                        return 0.7956799822859466;
                        
            case 1042:
            
                        randomGeneratorStep++;
                        return 0.26014554128050804;
                        
            case 1043:
            
                        randomGeneratorStep++;
                        return 0.2918551485054195;
                        
            case 1044:
            
                        randomGeneratorStep++;
                        return 0.6012098779901862;
                        
            case 1045:
            
                        randomGeneratorStep++;
                        return 0.9216284668073058;
                        
            case 1046:
            
                        randomGeneratorStep++;
                        return 0.7043876748066396;
                        
            case 1047:
            
                        randomGeneratorStep++;
                        return 0.07092473818920553;
                        
            case 1048:
            
                        randomGeneratorStep++;
                        return 0.7713015833869576;
                        
            case 1049:
            
                        randomGeneratorStep++;
                        return 0.49461344443261623;
                        
            case 1050:
            
                        randomGeneratorStep++;
                        return 0.0797327624168247;
                        
            case 1051:
            
                        randomGeneratorStep++;
                        return 0.16091083479113877;
                        
            case 1052:
            
                        randomGeneratorStep++;
                        return 0.3743494513910264;
                        
            case 1053:
            
                        randomGeneratorStep++;
                        return 0.09946819627657533;
                        
            case 1054:
            
                        randomGeneratorStep++;
                        return 0.22922732145525515;
                        
            case 1055:
            
                        randomGeneratorStep++;
                        return 0.09245487442240119;
                        
            case 1056:
            
                        randomGeneratorStep++;
                        return 0.9452950234990567;
                        
            case 1057:
            
                        randomGeneratorStep++;
                        return 0.01656457455828786;
                        
            case 1058:
            
                        randomGeneratorStep++;
                        return 0.3800378735177219;
                        
            case 1059:
            
                        randomGeneratorStep++;
                        return 0.19161779899150133;
                        
            case 1060:
            
                        randomGeneratorStep++;
                        return 0.6136095835827291;
                        
            case 1061:
            
                        randomGeneratorStep++;
                        return 0.48371597030200064;
                        
            case 1062:
            
                        randomGeneratorStep++;
                        return 0.2543117336463183;
                        
            case 1063:
            
                        randomGeneratorStep++;
                        return 0.8160160020925105;
                        
            case 1064:
            
                        randomGeneratorStep++;
                        return 0.9847791485954076;
                        
            case 1065:
            
                        randomGeneratorStep++;
                        return 0.8936171848326921;
                        
            case 1066:
            
                        randomGeneratorStep++;
                        return 0.6199507901910692;
                        
            case 1067:
            
                        randomGeneratorStep++;
                        return 0.15979004697874188;
                        
            case 1068:
            
                        randomGeneratorStep++;
                        return 0.3773669118527323;
                        
            case 1069:
            
                        randomGeneratorStep++;
                        return 0.32014984684064984;
                        
            case 1070:
            
                        randomGeneratorStep++;
                        return 0.5684402489569038;
                        
            case 1071:
            
                        randomGeneratorStep++;
                        return 0.7432103275787085;
                        
            case 1072:
            
                        randomGeneratorStep++;
                        return 0.8356220873538405;
                        
            case 1073:
            
                        randomGeneratorStep++;
                        return 0.4579132911749184;
                        
            case 1074:
            
                        randomGeneratorStep++;
                        return 0.6315276671666652;
                        
            case 1075:
            
                        randomGeneratorStep++;
                        return 0.8227493572048843;
                        
            case 1076:
            
                        randomGeneratorStep++;
                        return 0.9154047686606646;
                        
            case 1077:
            
                        randomGeneratorStep++;
                        return 0.38524096459150314;
                        
            case 1078:
            
                        randomGeneratorStep++;
                        return 0.775535854510963;
                        
            case 1079:
            
                        randomGeneratorStep++;
                        return 0.9959340512286872;
                        
            case 1080:
            
                        randomGeneratorStep++;
                        return 0.1326695701573044;
                        
            case 1081:
            
                        randomGeneratorStep++;
                        return 0.6005209651775658;
                        
            case 1082:
            
                        randomGeneratorStep++;
                        return 0.029142806073650718;
                        
            case 1083:
            
                        randomGeneratorStep++;
                        return 0.47738388110883534;
                        
            case 1084:
            
                        randomGeneratorStep++;
                        return 0.01288671838119626;
                        
            case 1085:
            
                        randomGeneratorStep++;
                        return 0.7861244103405625;
                        
            case 1086:
            
                        randomGeneratorStep++;
                        return 0.876731057651341;
                        
            case 1087:
            
                        randomGeneratorStep++;
                        return 0.28112876042723656;
                        
            case 1088:
            
                        randomGeneratorStep++;
                        return 0.25832886644639075;
                        
            case 1089:
            
                        randomGeneratorStep++;
                        return 0.009957738919183612;
                        
            case 1090:
            
                        randomGeneratorStep++;
                        return 0.834792579524219;
                        
            case 1091:
            
                        randomGeneratorStep++;
                        return 0.6288765543140471;
                        
            case 1092:
            
                        randomGeneratorStep++;
                        return 0.5011963497381657;
                        
            case 1093:
            
                        randomGeneratorStep++;
                        return 0.3596216756850481;
                        
            case 1094:
            
                        randomGeneratorStep++;
                        return 0.13701922073960304;
                        
            case 1095:
            
                        randomGeneratorStep++;
                        return 0.27427035639993846;
                        
            case 1096:
            
                        randomGeneratorStep++;
                        return 0.34231035341508687;
                        
            case 1097:
            
                        randomGeneratorStep++;
                        return 0.9825812205672264;
                        
            case 1098:
            
                        randomGeneratorStep++;
                        return 0.2545077183749527;
                        
            case 1099:
            
                        randomGeneratorStep++;
                        return 0.9652318484149873;
                        
            case 1100:
            
                        randomGeneratorStep++;
                        return 0.36908916756510735;
                        
            case 1101:
            
                        randomGeneratorStep++;
                        return 0.995823364937678;
                        
            case 1102:
            
                        randomGeneratorStep++;
                        return 0.1593623743392527;
                        
            case 1103:
            
                        randomGeneratorStep++;
                        return 0.9584182281978428;
                        
            case 1104:
            
                        randomGeneratorStep++;
                        return 0.6422002026811242;
                        
            case 1105:
            
                        randomGeneratorStep++;
                        return 0.9568492255639285;
                        
            case 1106:
            
                        randomGeneratorStep++;
                        return 0.5593021095264703;
                        
            case 1107:
            
                        randomGeneratorStep++;
                        return 0.4511674481909722;
                        
            case 1108:
            
                        randomGeneratorStep++;
                        return 0.8527207714505494;
                        
            case 1109:
            
                        randomGeneratorStep++;
                        return 0.6185035742819309;
                        
            case 1110:
            
                        randomGeneratorStep++;
                        return 0.5079494894016534;
                        
            case 1111:
            
                        randomGeneratorStep++;
                        return 0.2596522415988147;
                        
            case 1112:
            
                        randomGeneratorStep++;
                        return 0.35734502715058625;
                        
            case 1113:
            
                        randomGeneratorStep++;
                        return 0.42037183651700616;
                        
            case 1114:
            
                        randomGeneratorStep++;
                        return 0.8101149362046272;
                        
            case 1115:
            
                        randomGeneratorStep++;
                        return 0.23484107269905508;
                        
            case 1116:
            
                        randomGeneratorStep++;
                        return 0.32603420480154455;
                        
            case 1117:
            
                        randomGeneratorStep++;
                        return 0.2905608413275331;
                        
            case 1118:
            
                        randomGeneratorStep++;
                        return 0.7262188734021038;
                        
            case 1119:
            
                        randomGeneratorStep++;
                        return 0.7188288082834333;
                        
            case 1120:
            
                        randomGeneratorStep++;
                        return 0.48543457267805934;
                        
            case 1121:
            
                        randomGeneratorStep++;
                        return 0.1744295982643962;
                        
            case 1122:
            
                        randomGeneratorStep++;
                        return 0.34418061189353466;
                        
            case 1123:
            
                        randomGeneratorStep++;
                        return 0.22333311778493226;
                        
            case 1124:
            
                        randomGeneratorStep++;
                        return 0.504614100093022;
                        
            case 1125:
            
                        randomGeneratorStep++;
                        return 0.8659611789043993;
                        
            case 1126:
            
                        randomGeneratorStep++;
                        return 0.4707879484631121;
                        
            case 1127:
            
                        randomGeneratorStep++;
                        return 0.6148517054971308;
                        
            case 1128:
            
                        randomGeneratorStep++;
                        return 0.5744902021251619;
                        
            case 1129:
            
                        randomGeneratorStep++;
                        return 0.2547918122727424;
                        
            case 1130:
            
                        randomGeneratorStep++;
                        return 0.7975232163444161;
                        
            case 1131:
            
                        randomGeneratorStep++;
                        return 0.19588858517818153;
                        
            case 1132:
            
                        randomGeneratorStep++;
                        return 0.5164306154474616;
                        
            case 1133:
            
                        randomGeneratorStep++;
                        return 0.5360147233586758;
                        
            case 1134:
            
                        randomGeneratorStep++;
                        return 0.5388243938796222;
                        
            case 1135:
            
                        randomGeneratorStep++;
                        return 0.07308179954998195;
                        
            case 1136:
            
                        randomGeneratorStep++;
                        return 0.31953670852817595;
                        
            case 1137:
            
                        randomGeneratorStep++;
                        return 0.06640875339508057;
                        
            case 1138:
            
                        randomGeneratorStep++;
                        return 0.7380699620116502;
                        
            case 1139:
            
                        randomGeneratorStep++;
                        return 0.04455121932551265;
                        
            case 1140:
            
                        randomGeneratorStep++;
                        return 0.16079678502865136;
                        
            case 1141:
            
                        randomGeneratorStep++;
                        return 0.06134566059336066;
                        
            case 1142:
            
                        randomGeneratorStep++;
                        return 0.7281092291232198;
                        
            case 1143:
            
                        randomGeneratorStep++;
                        return 0.29885769356042147;
                        
            case 1144:
            
                        randomGeneratorStep++;
                        return 0.0015594593714922667;
                        
            case 1145:
            
                        randomGeneratorStep++;
                        return 0.23886139132082462;
                        
            case 1146:
            
                        randomGeneratorStep++;
                        return 0.30883125262334943;
                        
            case 1147:
            
                        randomGeneratorStep++;
                        return 0.7177769884001464;
                        
            case 1148:
            
                        randomGeneratorStep++;
                        return 0.8840053624007851;
                        
            case 1149:
            
                        randomGeneratorStep++;
                        return 0.8044949111063033;
                        
            case 1150:
            
                        randomGeneratorStep++;
                        return 0.45347124338150024;
                        
            case 1151:
            
                        randomGeneratorStep++;
                        return 0.8333175447769463;
                        
            case 1152:
            
                        randomGeneratorStep++;
                        return 0.49534397618845105;
                        
            case 1153:
            
                        randomGeneratorStep++;
                        return 0.9005099451169372;
                        
            case 1154:
            
                        randomGeneratorStep++;
                        return 0.06098841968923807;
                        
            case 1155:
            
                        randomGeneratorStep++;
                        return 0.5982183094602078;
                        
            case 1156:
            
                        randomGeneratorStep++;
                        return 0.49849277012981474;
                        
            case 1157:
            
                        randomGeneratorStep++;
                        return 0.6480471375398338;
                        
            case 1158:
            
                        randomGeneratorStep++;
                        return 0.4864511282648891;
                        
            case 1159:
            
                        randomGeneratorStep++;
                        return 0.5852731331251562;
                        
            case 1160:
            
                        randomGeneratorStep++;
                        return 0.22048818157054484;
                        
            case 1161:
            
                        randomGeneratorStep++;
                        return 0.2601841420400888;
                        
            case 1162:
            
                        randomGeneratorStep++;
                        return 0.5251857861876488;
                        
            case 1163:
            
                        randomGeneratorStep++;
                        return 0.02138846553862095;
                        
            case 1164:
            
                        randomGeneratorStep++;
                        return 0.849331556353718;
                        
            case 1165:
            
                        randomGeneratorStep++;
                        return 0.4341107562649995;
                        
            case 1166:
            
                        randomGeneratorStep++;
                        return 0.708669705549255;
                        
            case 1167:
            
                        randomGeneratorStep++;
                        return 0.9245677599683404;
                        
            case 1168:
            
                        randomGeneratorStep++;
                        return 0.6807958567515016;
                        
            case 1169:
            
                        randomGeneratorStep++;
                        return 0.5345544710289687;
                        
            case 1170:
            
                        randomGeneratorStep++;
                        return 0.8066285736858845;
                        
            case 1171:
            
                        randomGeneratorStep++;
                        return 0.3502460424788296;
                        
            case 1172:
            
                        randomGeneratorStep++;
                        return 0.8938298728317022;
                        
            case 1173:
            
                        randomGeneratorStep++;
                        return 0.433265927946195;
                        
            case 1174:
            
                        randomGeneratorStep++;
                        return 0.260459007229656;
                        
            case 1175:
            
                        randomGeneratorStep++;
                        return 0.6626635266002268;
                        
            case 1176:
            
                        randomGeneratorStep++;
                        return 0.8153889272361994;
                        
            case 1177:
            
                        randomGeneratorStep++;
                        return 0.6613966482691467;
                        
            case 1178:
            
                        randomGeneratorStep++;
                        return 0.623394220136106;
                        
            case 1179:
            
                        randomGeneratorStep++;
                        return 0.7577273598872125;
                        
            case 1180:
            
                        randomGeneratorStep++;
                        return 0.8722764132544398;
                        
            case 1181:
            
                        randomGeneratorStep++;
                        return 0.23129457607865334;
                        
            case 1182:
            
                        randomGeneratorStep++;
                        return 0.37581403623335063;
                        
            case 1183:
            
                        randomGeneratorStep++;
                        return 0.564317719778046;
                        
            case 1184:
            
                        randomGeneratorStep++;
                        return 0.6254399071913213;
                        
            case 1185:
            
                        randomGeneratorStep++;
                        return 0.21667197835631669;
                        
            case 1186:
            
                        randomGeneratorStep++;
                        return 0.78839794639498;
                        
            case 1187:
            
                        randomGeneratorStep++;
                        return 0.15512764523737133;
                        
            case 1188:
            
                        randomGeneratorStep++;
                        return 0.41582663147710264;
                        
            case 1189:
            
                        randomGeneratorStep++;
                        return 0.40185554325580597;
                        
            case 1190:
            
                        randomGeneratorStep++;
                        return 0.225551683222875;
                        
            case 1191:
            
                        randomGeneratorStep++;
                        return 0.18140262295491993;
                        
            case 1192:
            
                        randomGeneratorStep++;
                        return 0.706611554371193;
                        
            case 1193:
            
                        randomGeneratorStep++;
                        return 0.06967795710079372;
                        
            case 1194:
            
                        randomGeneratorStep++;
                        return 0.10560316778719425;
                        
            case 1195:
            
                        randomGeneratorStep++;
                        return 0.13323008734732866;
                        
            case 1196:
            
                        randomGeneratorStep++;
                        return 0.48833993449807167;
                        
            case 1197:
            
                        randomGeneratorStep++;
                        return 0.9722495994064957;
                        
            case 1198:
            
                        randomGeneratorStep++;
                        return 0.7190546214114875;
                        
            case 1199:
            
                        randomGeneratorStep++;
                        return 0.42421900969929993;
                        
            case 1200:
            
                        randomGeneratorStep++;
                        return 0.1505170064046979;
                        
            case 1201:
            
                        randomGeneratorStep++;
                        return 0.5363827333785594;
                        
            case 1202:
            
                        randomGeneratorStep++;
                        return 0.18623938271775842;
                        
            case 1203:
            
                        randomGeneratorStep++;
                        return 0.2607413756195456;
                        
            case 1204:
            
                        randomGeneratorStep++;
                        return 0.0042205501813441515;
                        
            case 1205:
            
                        randomGeneratorStep++;
                        return 0.4777746263425797;
                        
            case 1206:
            
                        randomGeneratorStep++;
                        return 0.6242981506511569;
                        
            case 1207:
            
                        randomGeneratorStep++;
                        return 0.6590329275932163;
                        
            case 1208:
            
                        randomGeneratorStep++;
                        return 0.5430799869354814;
                        
            case 1209:
            
                        randomGeneratorStep++;
                        return 0.01456127199344337;
                        
            case 1210:
            
                        randomGeneratorStep++;
                        return 0.22520713205449283;
                        
            case 1211:
            
                        randomGeneratorStep++;
                        return 0.4802855225279927;
                        
            case 1212:
            
                        randomGeneratorStep++;
                        return 0.96620043204166;
                        
            case 1213:
            
                        randomGeneratorStep++;
                        return 0.1973047824576497;
                        
            case 1214:
            
                        randomGeneratorStep++;
                        return 0.5668347661849111;
                        
            case 1215:
            
                        randomGeneratorStep++;
                        return 0.5248343059793115;
                        
            case 1216:
            
                        randomGeneratorStep++;
                        return 0.5211013960652053;
                        
            case 1217:
            
                        randomGeneratorStep++;
                        return 0.2304398361593485;
                        
            case 1218:
            
                        randomGeneratorStep++;
                        return 0.057822569739073515;
                        
            case 1219:
            
                        randomGeneratorStep++;
                        return 0.40197694418020546;
                        
            case 1220:
            
                        randomGeneratorStep++;
                        return 0.44183426699601114;
                        
            case 1221:
            
                        randomGeneratorStep++;
                        return 0.29923996748402715;
                        
            case 1222:
            
                        randomGeneratorStep++;
                        return 0.6000076695345342;
                        
            case 1223:
            
                        randomGeneratorStep++;
                        return 0.19473538547754288;
                        
            case 1224:
            
                        randomGeneratorStep++;
                        return 0.5272781162057072;
                        
            case 1225:
            
                        randomGeneratorStep++;
                        return 0.0949443499557674;
                        
            case 1226:
            
                        randomGeneratorStep++;
                        return 0.19619382242672145;
                        
            case 1227:
            
                        randomGeneratorStep++;
                        return 0.045999545603990555;
                        
            case 1228:
            
                        randomGeneratorStep++;
                        return 0.41903681796975434;
                        
            case 1229:
            
                        randomGeneratorStep++;
                        return 0.3352621435187757;
                        
            case 1230:
            
                        randomGeneratorStep++;
                        return 0.46815837756730616;
                        
            case 1231:
            
                        randomGeneratorStep++;
                        return 0.9901268675457686;
                        
            case 1232:
            
                        randomGeneratorStep++;
                        return 0.49357212567701936;
                        
            case 1233:
            
                        randomGeneratorStep++;
                        return 0.8409034016076475;
                        
            case 1234:
            
                        randomGeneratorStep++;
                        return 0.8255736017599702;
                        
            case 1235:
            
                        randomGeneratorStep++;
                        return 0.01754424418322742;
                        
            case 1236:
            
                        randomGeneratorStep++;
                        return 0.9985820695292205;
                        
            case 1237:
            
                        randomGeneratorStep++;
                        return 0.800284139579162;
                        
            case 1238:
            
                        randomGeneratorStep++;
                        return 0.13957635802216828;
                        
            case 1239:
            
                        randomGeneratorStep++;
                        return 0.5445649353787303;
                        
            case 1240:
            
                        randomGeneratorStep++;
                        return 0.8744810209609568;
                        
            case 1241:
            
                        randomGeneratorStep++;
                        return 0.8336817994713783;
                        
            case 1242:
            
                        randomGeneratorStep++;
                        return 0.35037393821403384;
                        
            case 1243:
            
                        randomGeneratorStep++;
                        return 0.8175173276104033;
                        
            case 1244:
            
                        randomGeneratorStep++;
                        return 0.015260823303833604;
                        
            case 1245:
            
                        randomGeneratorStep++;
                        return 0.21859089261852205;
                        
            case 1246:
            
                        randomGeneratorStep++;
                        return 0.7570966819766909;
                        
            case 1247:
            
                        randomGeneratorStep++;
                        return 0.14800722198560834;
                        
            case 1248:
            
                        randomGeneratorStep++;
                        return 0.7090060899499804;
                        
            case 1249:
            
                        randomGeneratorStep++;
                        return 0.04120690398849547;
                        
            case 1250:
            
                        randomGeneratorStep++;
                        return 0.4779852230567485;
                        
            case 1251:
            
                        randomGeneratorStep++;
                        return 0.9105171074625105;
                        
            case 1252:
            
                        randomGeneratorStep++;
                        return 0.004575184313580394;
                        
            case 1253:
            
                        randomGeneratorStep++;
                        return 0.7287374057341367;
                        
            case 1254:
            
                        randomGeneratorStep++;
                        return 0.572941406397149;
                        
            case 1255:
            
                        randomGeneratorStep++;
                        return 0.21387825370766222;
                        
            case 1256:
            
                        randomGeneratorStep++;
                        return 0.010368228890001774;
                        
            case 1257:
            
                        randomGeneratorStep++;
                        return 0.8894817407708615;
                        
            case 1258:
            
                        randomGeneratorStep++;
                        return 0.7803162047639489;
                        
            case 1259:
            
                        randomGeneratorStep++;
                        return 0.8241290689911693;
                        
            case 1260:
            
                        randomGeneratorStep++;
                        return 0.28120820433832705;
                        
            case 1261:
            
                        randomGeneratorStep++;
                        return 0.7825107774697244;
                        
            case 1262:
            
                        randomGeneratorStep++;
                        return 0.2856109223794192;
                        
            case 1263:
            
                        randomGeneratorStep++;
                        return 0.6465800430160016;
                        
            case 1264:
            
                        randomGeneratorStep++;
                        return 0.8656251993961632;
                        
            case 1265:
            
                        randomGeneratorStep++;
                        return 0.8971363112796098;
                        
            case 1266:
            
                        randomGeneratorStep++;
                        return 0.6612756184767932;
                        
            case 1267:
            
                        randomGeneratorStep++;
                        return 0.5721876798197627;
                        
            case 1268:
            
                        randomGeneratorStep++;
                        return 0.48899325891397893;
                        
            case 1269:
            
                        randomGeneratorStep++;
                        return 0.9538854609709233;
                        
            case 1270:
            
                        randomGeneratorStep++;
                        return 0.4585908136796206;
                        
            case 1271:
            
                        randomGeneratorStep++;
                        return 0.5093814039137214;
                        
            case 1272:
            
                        randomGeneratorStep++;
                        return 0.6607315293513238;
                        
            case 1273:
            
                        randomGeneratorStep++;
                        return 0.6959158191457391;
                        
            case 1274:
            
                        randomGeneratorStep++;
                        return 0.573606152785942;
                        
            case 1275:
            
                        randomGeneratorStep++;
                        return 0.37583385361358523;
                        
            case 1276:
            
                        randomGeneratorStep++;
                        return 0.817361842142418;
                        
            case 1277:
            
                        randomGeneratorStep++;
                        return 0.6634873999282718;
                        
            case 1278:
            
                        randomGeneratorStep++;
                        return 0.05130362627096474;
                        
            case 1279:
            
                        randomGeneratorStep++;
                        return 0.6338995087426156;
                        
            case 1280:
            
                        randomGeneratorStep++;
                        return 0.11113083153031766;
                        
            case 1281:
            
                        randomGeneratorStep++;
                        return 0.46790577261708677;
                        
            case 1282:
            
                        randomGeneratorStep++;
                        return 0.4134303447790444;
                        
            case 1283:
            
                        randomGeneratorStep++;
                        return 0.15473658172413707;
                        
            case 1284:
            
                        randomGeneratorStep++;
                        return 0.675328160636127;
                        
            case 1285:
            
                        randomGeneratorStep++;
                        return 0.8986984628718346;
                        
            case 1286:
            
                        randomGeneratorStep++;
                        return 0.20167064270935953;
                        
            case 1287:
            
                        randomGeneratorStep++;
                        return 0.7868499963078648;
                        
            case 1288:
            
                        randomGeneratorStep++;
                        return 0.035396338906139135;
                        
            case 1289:
            
                        randomGeneratorStep++;
                        return 0.6870364034548402;
                        
            case 1290:
            
                        randomGeneratorStep++;
                        return 0.39726800797507167;
                        
            case 1291:
            
                        randomGeneratorStep++;
                        return 0.11628127517178655;
                        
            case 1292:
            
                        randomGeneratorStep++;
                        return 0.7373348406981677;
                        
            case 1293:
            
                        randomGeneratorStep++;
                        return 0.7914930193219334;
                        
            case 1294:
            
                        randomGeneratorStep++;
                        return 0.540086287073791;
                        
            case 1295:
            
                        randomGeneratorStep++;
                        return 0.9023083283100277;
                        
            case 1296:
            
                        randomGeneratorStep++;
                        return 0.3549774130806327;
                        
            case 1297:
            
                        randomGeneratorStep++;
                        return 0.02858260995708406;
                        
            case 1298:
            
                        randomGeneratorStep++;
                        return 0.34149949927814305;
                        
            case 1299:
            
                        randomGeneratorStep++;
                        return 0.5850407036487013;
                        
            case 1300:
            
                        randomGeneratorStep++;
                        return 0.13228695071302354;
                        
            case 1301:
            
                        randomGeneratorStep++;
                        return 0.498359301360324;
                        
            case 1302:
            
                        randomGeneratorStep++;
                        return 0.955253345426172;
                        
            case 1303:
            
                        randomGeneratorStep++;
                        return 0.24337887484580278;
                        
            case 1304:
            
                        randomGeneratorStep++;
                        return 0.7375389391090721;
                        
            case 1305:
            
                        randomGeneratorStep++;
                        return 0.73523885384202;
                        
            case 1306:
            
                        randomGeneratorStep++;
                        return 0.6429312047548592;
                        
            case 1307:
            
                        randomGeneratorStep++;
                        return 0.5450762787368149;
                        
            case 1308:
            
                        randomGeneratorStep++;
                        return 0.6348387666512281;
                        
            case 1309:
            
                        randomGeneratorStep++;
                        return 0.9354498726315796;
                        
            case 1310:
            
                        randomGeneratorStep++;
                        return 0.6920328906271607;
                        
            case 1311:
            
                        randomGeneratorStep++;
                        return 0.6370157483033836;
                        
            case 1312:
            
                        randomGeneratorStep++;
                        return 0.32746466831304133;
                        
            case 1313:
            
                        randomGeneratorStep++;
                        return 0.022339073475450277;
                        
            case 1314:
            
                        randomGeneratorStep++;
                        return 0.18608598690479994;
                        
            case 1315:
            
                        randomGeneratorStep++;
                        return 0.9859889612998813;
                        
            case 1316:
            
                        randomGeneratorStep++;
                        return 0.7566241440363228;
                        
            case 1317:
            
                        randomGeneratorStep++;
                        return 0.07963632792234421;
                        
            case 1318:
            
                        randomGeneratorStep++;
                        return 0.0049925248604267836;
                        
            case 1319:
            
                        randomGeneratorStep++;
                        return 0.9002221315167844;
                        
            case 1320:
            
                        randomGeneratorStep++;
                        return 0.6626073969528079;
                        
            case 1321:
            
                        randomGeneratorStep++;
                        return 0.6179826515726745;
                        
            case 1322:
            
                        randomGeneratorStep++;
                        return 0.01481922366656363;
                        
            case 1323:
            
                        randomGeneratorStep++;
                        return 0.033153164898976684;
                        
            case 1324:
            
                        randomGeneratorStep++;
                        return 0.5193842218723148;
                        
            case 1325:
            
                        randomGeneratorStep++;
                        return 0.5243777080904692;
                        
            case 1326:
            
                        randomGeneratorStep++;
                        return 0.21950958855450153;
                        
            case 1327:
            
                        randomGeneratorStep++;
                        return 0.6567747129593045;
                        
            case 1328:
            
                        randomGeneratorStep++;
                        return 0.9382962249219418;
                        
            case 1329:
            
                        randomGeneratorStep++;
                        return 0.06911160936579108;
                        
            case 1330:
            
                        randomGeneratorStep++;
                        return 0.15483309468254447;
                        
            case 1331:
            
                        randomGeneratorStep++;
                        return 0.2644666940905154;
                        
            case 1332:
            
                        randomGeneratorStep++;
                        return 0.9092987710610032;
                        
            case 1333:
            
                        randomGeneratorStep++;
                        return 0.9876393498852849;
                        
            case 1334:
            
                        randomGeneratorStep++;
                        return 0.1502359181176871;
                        
            case 1335:
            
                        randomGeneratorStep++;
                        return 0.6711848562117666;
                        
            case 1336:
            
                        randomGeneratorStep++;
                        return 0.7487358201760799;
                        
            case 1337:
            
                        randomGeneratorStep++;
                        return 0.3773944640997797;
                        
            case 1338:
            
                        randomGeneratorStep++;
                        return 0.08525929157622159;
                        
            case 1339:
            
                        randomGeneratorStep++;
                        return 0.9058420094661415;
                        
            case 1340:
            
                        randomGeneratorStep++;
                        return 0.5659810374490917;
                        
            case 1341:
            
                        randomGeneratorStep++;
                        return 0.010437149088829756;
                        
            case 1342:
            
                        randomGeneratorStep++;
                        return 0.7643960316199809;
                        
            case 1343:
            
                        randomGeneratorStep++;
                        return 0.29006295884028077;
                        
            case 1344:
            
                        randomGeneratorStep++;
                        return 0.2445884549524635;
                        
            case 1345:
            
                        randomGeneratorStep++;
                        return 0.5348544670268893;
                        
            case 1346:
            
                        randomGeneratorStep++;
                        return 0.011129020946100354;
                        
            case 1347:
            
                        randomGeneratorStep++;
                        return 0.11716731707565486;
                        
            case 1348:
            
                        randomGeneratorStep++;
                        return 0.05582925793714821;
                        
            case 1349:
            
                        randomGeneratorStep++;
                        return 0.08626474277116358;
                        
            case 1350:
            
                        randomGeneratorStep++;
                        return 0.3960364265367389;
                        
            case 1351:
            
                        randomGeneratorStep++;
                        return 0.8227374642156065;
                        
            case 1352:
            
                        randomGeneratorStep++;
                        return 0.8794565356802195;
                        
            case 1353:
            
                        randomGeneratorStep++;
                        return 0.2898474568501115;
                        
            case 1354:
            
                        randomGeneratorStep++;
                        return 0.08962729922495782;
                        
            case 1355:
            
                        randomGeneratorStep++;
                        return 0.9914536599535495;
                        
            case 1356:
            
                        randomGeneratorStep++;
                        return 0.21107289590872824;
                        
            case 1357:
            
                        randomGeneratorStep++;
                        return 0.17149090417660773;
                        
            case 1358:
            
                        randomGeneratorStep++;
                        return 0.9575863522477448;
                        
            case 1359:
            
                        randomGeneratorStep++;
                        return 0.024520736187696457;
                        
            case 1360:
            
                        randomGeneratorStep++;
                        return 0.4049987255129963;
                        
            case 1361:
            
                        randomGeneratorStep++;
                        return 0.36155015765689313;
                        
            case 1362:
            
                        randomGeneratorStep++;
                        return 0.16376133426092565;
                        
            case 1363:
            
                        randomGeneratorStep++;
                        return 0.1428479312453419;
                        
            case 1364:
            
                        randomGeneratorStep++;
                        return 0.010503411293029785;
                        
            case 1365:
            
                        randomGeneratorStep++;
                        return 0.9956660526804626;
                        
            case 1366:
            
                        randomGeneratorStep++;
                        return 0.8389202877879143;
                        
            case 1367:
            
                        randomGeneratorStep++;
                        return 0.1348639775533229;
                        
            case 1368:
            
                        randomGeneratorStep++;
                        return 0.5890911452006549;
                        
            case 1369:
            
                        randomGeneratorStep++;
                        return 0.02007821178995073;
                        
            case 1370:
            
                        randomGeneratorStep++;
                        return 0.5261814054101706;
                        
            case 1371:
            
                        randomGeneratorStep++;
                        return 0.6023656108882278;
                        
            case 1372:
            
                        randomGeneratorStep++;
                        return 0.8520703378599137;
                        
            case 1373:
            
                        randomGeneratorStep++;
                        return 0.16282166843302548;
                        
            case 1374:
            
                        randomGeneratorStep++;
                        return 0.9815968605689704;
                        
            case 1375:
            
                        randomGeneratorStep++;
                        return 0.34521060599945486;
                        
            case 1376:
            
                        randomGeneratorStep++;
                        return 0.4389382228255272;
                        
            case 1377:
            
                        randomGeneratorStep++;
                        return 0.2157132253050804;
                        
            case 1378:
            
                        randomGeneratorStep++;
                        return 0.3247144117485732;
                        
            case 1379:
            
                        randomGeneratorStep++;
                        return 0.7136344548780471;
                        
            case 1380:
            
                        randomGeneratorStep++;
                        return 0.9677039512898773;
                        
            case 1381:
            
                        randomGeneratorStep++;
                        return 0.468367314664647;
                        
            case 1382:
            
                        randomGeneratorStep++;
                        return 0.2406335116829723;
                        
            case 1383:
            
                        randomGeneratorStep++;
                        return 0.4995586955919862;
                        
            case 1384:
            
                        randomGeneratorStep++;
                        return 0.28740800148807466;
                        
            case 1385:
            
                        randomGeneratorStep++;
                        return 0.5722206383943558;
                        
            case 1386:
            
                        randomGeneratorStep++;
                        return 0.8107240805402398;
                        
            case 1387:
            
                        randomGeneratorStep++;
                        return 0.36205980367958546;
                        
            case 1388:
            
                        randomGeneratorStep++;
                        return 0.43926415243186057;
                        
            case 1389:
            
                        randomGeneratorStep++;
                        return 0.949056904297322;
                        
            case 1390:
            
                        randomGeneratorStep++;
                        return 0.8551955728325993;
                        
            case 1391:
            
                        randomGeneratorStep++;
                        return 0.4888835388701409;
                        
            case 1392:
            
                        randomGeneratorStep++;
                        return 0.9450370850972831;
                        
            case 1393:
            
                        randomGeneratorStep++;
                        return 0.08829516638070345;
                        
            case 1394:
            
                        randomGeneratorStep++;
                        return 0.927629575598985;
                        
            case 1395:
            
                        randomGeneratorStep++;
                        return 0.7089500811416656;
                        
            case 1396:
            
                        randomGeneratorStep++;
                        return 0.13756396644748747;
                        
            case 1397:
            
                        randomGeneratorStep++;
                        return 0.5847045013215393;
                        
            case 1398:
            
                        randomGeneratorStep++;
                        return 0.6834167737979442;
                        
            case 1399:
            
                        randomGeneratorStep++;
                        return 0.5842735329642892;
                        
            case 1400:
            
                        randomGeneratorStep++;
                        return 0.44969773036427796;
                        
            case 1401:
            
                        randomGeneratorStep++;
                        return 0.804871465312317;
                        
            case 1402:
            
                        randomGeneratorStep++;
                        return 0.8765373369678855;
                        
            case 1403:
            
                        randomGeneratorStep++;
                        return 0.35126348002813756;
                        
            case 1404:
            
                        randomGeneratorStep++;
                        return 0.8740879746619612;
                        
            case 1405:
            
                        randomGeneratorStep++;
                        return 0.7736524764914066;
                        
            case 1406:
            
                        randomGeneratorStep++;
                        return 0.9586559939198196;
                        
            case 1407:
            
                        randomGeneratorStep++;
                        return 0.5728049140889198;
                        
            case 1408:
            
                        randomGeneratorStep++;
                        return 0.7701346760150045;
                        
            case 1409:
            
                        randomGeneratorStep++;
                        return 0.656808870844543;
                        
            case 1410:
            
                        randomGeneratorStep++;
                        return 0.3364704551640898;
                        
            case 1411:
            
                        randomGeneratorStep++;
                        return 0.09552934323437512;
                        
            case 1412:
            
                        randomGeneratorStep++;
                        return 0.17544616316445172;
                        
            case 1413:
            
                        randomGeneratorStep++;
                        return 0.605284518096596;
                        
            case 1414:
            
                        randomGeneratorStep++;
                        return 0.26072121993638575;
                        
            case 1415:
            
                        randomGeneratorStep++;
                        return 0.731120947515592;
                        
            case 1416:
            
                        randomGeneratorStep++;
                        return 0.25154087878763676;
                        
            case 1417:
            
                        randomGeneratorStep++;
                        return 0.5824181856587529;
                        
            case 1418:
            
                        randomGeneratorStep++;
                        return 0.38462951104156673;
                        
            case 1419:
            
                        randomGeneratorStep++;
                        return 0.8992482314351946;
                        
            case 1420:
            
                        randomGeneratorStep++;
                        return 0.950005552964285;
                        
            case 1421:
            
                        randomGeneratorStep++;
                        return 0.4936685294378549;
                        
            case 1422:
            
                        randomGeneratorStep++;
                        return 0.5144522732589394;
                        
            case 1423:
            
                        randomGeneratorStep++;
                        return 0.11713435151614249;
                        
            case 1424:
            
                        randomGeneratorStep++;
                        return 0.08523223386146128;
                        
            case 1425:
            
                        randomGeneratorStep++;
                        return 0.812576558208093;
                        
            case 1426:
            
                        randomGeneratorStep++;
                        return 0.18100491678342223;
                        
            case 1427:
            
                        randomGeneratorStep++;
                        return 0.34090287145227194;
                        
            case 1428:
            
                        randomGeneratorStep++;
                        return 0.13644733210094273;
                        
            case 1429:
            
                        randomGeneratorStep++;
                        return 0.603278570342809;
                        
            case 1430:
            
                        randomGeneratorStep++;
                        return 0.7492085758130997;
                        
            case 1431:
            
                        randomGeneratorStep++;
                        return 0.9520119547378272;
                        
            case 1432:
            
                        randomGeneratorStep++;
                        return 0.917582118185237;
                        
            case 1433:
            
                        randomGeneratorStep++;
                        return 0.42333486466668546;
                        
            case 1434:
            
                        randomGeneratorStep++;
                        return 0.12526997574605048;
                        
            case 1435:
            
                        randomGeneratorStep++;
                        return 0.3799653253518045;
                        
            case 1436:
            
                        randomGeneratorStep++;
                        return 0.8676654940936714;
                        
            case 1437:
            
                        randomGeneratorStep++;
                        return 0.4594684629701078;
                        
            case 1438:
            
                        randomGeneratorStep++;
                        return 0.601877196226269;
                        
            case 1439:
            
                        randomGeneratorStep++;
                        return 0.5348084785509855;
                        
            case 1440:
            
                        randomGeneratorStep++;
                        return 0.30133152729831636;
                        
            case 1441:
            
                        randomGeneratorStep++;
                        return 0.10301283886656165;
                        
            case 1442:
            
                        randomGeneratorStep++;
                        return 0.011079490883275867;
                        
            case 1443:
            
                        randomGeneratorStep++;
                        return 0.5243555977940559;
                        
            case 1444:
            
                        randomGeneratorStep++;
                        return 0.8970845006406307;
                        
            case 1445:
            
                        randomGeneratorStep++;
                        return 0.6176472443621606;
                        
            case 1446:
            
                        randomGeneratorStep++;
                        return 0.9143852642737329;
                        
            case 1447:
            
                        randomGeneratorStep++;
                        return 0.9399778326041996;
                        
            case 1448:
            
                        randomGeneratorStep++;
                        return 0.12970445677638054;
                        
            case 1449:
            
                        randomGeneratorStep++;
                        return 0.7726155435666442;
                        
            case 1450:
            
                        randomGeneratorStep++;
                        return 0.22490175487473607;
                        
            case 1451:
            
                        randomGeneratorStep++;
                        return 0.010873159393668175;
                        
            case 1452:
            
                        randomGeneratorStep++;
                        return 0.134206062881276;
                        
            case 1453:
            
                        randomGeneratorStep++;
                        return 0.7003205069340765;
                        
            case 1454:
            
                        randomGeneratorStep++;
                        return 0.5905518068466336;
                        
            case 1455:
            
                        randomGeneratorStep++;
                        return 0.33085648948326707;
                        
            case 1456:
            
                        randomGeneratorStep++;
                        return 0.899537697667256;
                        
            case 1457:
            
                        randomGeneratorStep++;
                        return 0.6548536610789597;
                        
            case 1458:
            
                        randomGeneratorStep++;
                        return 0.6437668749131262;
                        
            case 1459:
            
                        randomGeneratorStep++;
                        return 0.7124090276192874;
                        
            case 1460:
            
                        randomGeneratorStep++;
                        return 0.2633358323946595;
                        
            case 1461:
            
                        randomGeneratorStep++;
                        return 0.7642313230317086;
                        
            case 1462:
            
                        randomGeneratorStep++;
                        return 0.49699230771511793;
                        
            case 1463:
            
                        randomGeneratorStep++;
                        return 0.9514995443169028;
                        
            case 1464:
            
                        randomGeneratorStep++;
                        return 0.6820087977685034;
                        
            case 1465:
            
                        randomGeneratorStep++;
                        return 0.40408604638651013;
                        
            case 1466:
            
                        randomGeneratorStep++;
                        return 0.5390603847336024;
                        
            case 1467:
            
                        randomGeneratorStep++;
                        return 0.5077059236355126;
                        
            case 1468:
            
                        randomGeneratorStep++;
                        return 0.1539600845426321;
                        
            case 1469:
            
                        randomGeneratorStep++;
                        return 0.5732873673550785;
                        
            case 1470:
            
                        randomGeneratorStep++;
                        return 0.8658534241840243;
                        
            case 1471:
            
                        randomGeneratorStep++;
                        return 0.7314657953102142;
                        
            case 1472:
            
                        randomGeneratorStep++;
                        return 0.6684457771480083;
                        
            case 1473:
            
                        randomGeneratorStep++;
                        return 0.5433370193932205;
                        
            case 1474:
            
                        randomGeneratorStep++;
                        return 0.16231372789479792;
                        
            case 1475:
            
                        randomGeneratorStep++;
                        return 0.21477053849957883;
                        
            case 1476:
            
                        randomGeneratorStep++;
                        return 0.34585807798430324;
                        
            case 1477:
            
                        randomGeneratorStep++;
                        return 0.21305900602601469;
                        
            case 1478:
            
                        randomGeneratorStep++;
                        return 0.038522496819496155;
                        
            case 1479:
            
                        randomGeneratorStep++;
                        return 0.028124535456299782;
                        
            case 1480:
            
                        randomGeneratorStep++;
                        return 0.5510805773083121;
                        
            case 1481:
            
                        randomGeneratorStep++;
                        return 0.6703793897759169;
                        
            case 1482:
            
                        randomGeneratorStep++;
                        return 0.45087558939121664;
                        
            case 1483:
            
                        randomGeneratorStep++;
                        return 0.28246423369273543;
                        
            case 1484:
            
                        randomGeneratorStep++;
                        return 0.8721484148409218;
                        
            case 1485:
            
                        randomGeneratorStep++;
                        return 0.6879820553585887;
                        
            case 1486:
            
                        randomGeneratorStep++;
                        return 0.42653981130570173;
                        
            case 1487:
            
                        randomGeneratorStep++;
                        return 0.5980982934124768;
                        
            case 1488:
            
                        randomGeneratorStep++;
                        return 0.27658787020482123;
                        
            case 1489:
            
                        randomGeneratorStep++;
                        return 0.45452587911859155;
                        
            case 1490:
            
                        randomGeneratorStep++;
                        return 0.24399460456334054;
                        
            case 1491:
            
                        randomGeneratorStep++;
                        return 0.7643587575294077;
                        
            case 1492:
            
                        randomGeneratorStep++;
                        return 0.27039844007231295;
                        
            case 1493:
            
                        randomGeneratorStep++;
                        return 0.38748997263610363;
                        
            case 1494:
            
                        randomGeneratorStep++;
                        return 0.9038295629434288;
                        
            case 1495:
            
                        randomGeneratorStep++;
                        return 0.10346891661174595;
                        
            case 1496:
            
                        randomGeneratorStep++;
                        return 0.35603050189092755;
                        
            case 1497:
            
                        randomGeneratorStep++;
                        return 0.6761077593546361;
                        
            case 1498:
            
                        randomGeneratorStep++;
                        return 0.5233308728784323;
                        
            case 1499:
            
                        randomGeneratorStep++;
                        return 0.8809488217812032;
                        
            case 1500:
            
                        randomGeneratorStep++;
                        return 0.16886661783792078;
                        
            case 1501:
            
                        randomGeneratorStep++;
                        return 0.6429489399306476;
                        
            case 1502:
            
                        randomGeneratorStep++;
                        return 0.974563171621412;
                        
            case 1503:
            
                        randomGeneratorStep++;
                        return 0.7388343033380806;
                        
            case 1504:
            
                        randomGeneratorStep++;
                        return 0.8936611495446414;
                        
            case 1505:
            
                        randomGeneratorStep++;
                        return 0.8618358569219708;
                        
            case 1506:
            
                        randomGeneratorStep++;
                        return 0.5078282069880515;
                        
            case 1507:
            
                        randomGeneratorStep++;
                        return 0.057473227847367525;
                        
            case 1508:
            
                        randomGeneratorStep++;
                        return 0.7751435139216483;
                        
            case 1509:
            
                        randomGeneratorStep++;
                        return 0.770374983549118;
                        
            case 1510:
            
                        randomGeneratorStep++;
                        return 0.12291962886229157;
                        
            case 1511:
            
                        randomGeneratorStep++;
                        return 0.6538307960145175;
                        
            case 1512:
            
                        randomGeneratorStep++;
                        return 0.7609449012670666;
                        
            case 1513:
            
                        randomGeneratorStep++;
                        return 0.2917583812959492;
                        
            case 1514:
            
                        randomGeneratorStep++;
                        return 0.20399647974409163;
                        
            case 1515:
            
                        randomGeneratorStep++;
                        return 0.7701122043654323;
                        
            case 1516:
            
                        randomGeneratorStep++;
                        return 0.1972340801730752;
                        
            case 1517:
            
                        randomGeneratorStep++;
                        return 0.2941038003191352;
                        
            case 1518:
            
                        randomGeneratorStep++;
                        return 0.2228281411807984;
                        
            case 1519:
            
                        randomGeneratorStep++;
                        return 0.2743054444435984;
                        
            case 1520:
            
                        randomGeneratorStep++;
                        return 0.4205093872733414;
                        
            case 1521:
            
                        randomGeneratorStep++;
                        return 0.6297912201844156;
                        
            case 1522:
            
                        randomGeneratorStep++;
                        return 0.5987680142279714;
                        
            case 1523:
            
                        randomGeneratorStep++;
                        return 0.270492592593655;
                        
            case 1524:
            
                        randomGeneratorStep++;
                        return 0.27031024312600493;
                        
            case 1525:
            
                        randomGeneratorStep++;
                        return 0.5705066951923072;
                        
            case 1526:
            
                        randomGeneratorStep++;
                        return 0.3845125313382596;
                        
            case 1527:
            
                        randomGeneratorStep++;
                        return 0.6249396961648017;
                        
            case 1528:
            
                        randomGeneratorStep++;
                        return 0.0028446796350181103;
                        
            case 1529:
            
                        randomGeneratorStep++;
                        return 0.1707420947495848;
                        
            case 1530:
            
                        randomGeneratorStep++;
                        return 0.04222392104566097;
                        
            case 1531:
            
                        randomGeneratorStep++;
                        return 0.7932712468318641;
                        
            case 1532:
            
                        randomGeneratorStep++;
                        return 0.3867261465638876;
                        
            case 1533:
            
                        randomGeneratorStep++;
                        return 0.016401983564719558;
                        
            case 1534:
            
                        randomGeneratorStep++;
                        return 0.4708892225753516;
                        
            case 1535:
            
                        randomGeneratorStep++;
                        return 0.9182265039999038;
                        
            case 1536:
            
                        randomGeneratorStep++;
                        return 0.7373627999331802;
                        
            case 1537:
            
                        randomGeneratorStep++;
                        return 0.022545962361618876;
                        
            case 1538:
            
                        randomGeneratorStep++;
                        return 0.23934792075306177;
                        
            case 1539:
            
                        randomGeneratorStep++;
                        return 0.1289527523331344;
                        
            case 1540:
            
                        randomGeneratorStep++;
                        return 0.8648161767050624;
                        
            case 1541:
            
                        randomGeneratorStep++;
                        return 0.4575677753891796;
                        
            case 1542:
            
                        randomGeneratorStep++;
                        return 0.49080957658588886;
                        
            case 1543:
            
                        randomGeneratorStep++;
                        return 0.9662605065386742;
                        
            case 1544:
            
                        randomGeneratorStep++;
                        return 0.7363852125126868;
                        
            case 1545:
            
                        randomGeneratorStep++;
                        return 0.5276800899300724;
                        
            case 1546:
            
                        randomGeneratorStep++;
                        return 0.5769996338058263;
                        
            case 1547:
            
                        randomGeneratorStep++;
                        return 0.9555236180312932;
                        
            case 1548:
            
                        randomGeneratorStep++;
                        return 0.9533998428378254;
                        
            case 1549:
            
                        randomGeneratorStep++;
                        return 0.422776797786355;
                        
            case 1550:
            
                        randomGeneratorStep++;
                        return 0.995366821764037;
                        
            case 1551:
            
                        randomGeneratorStep++;
                        return 0.6661779603455216;
                        
            case 1552:
            
                        randomGeneratorStep++;
                        return 0.087075334507972;
                        
            case 1553:
            
                        randomGeneratorStep++;
                        return 0.4459751942194998;
                        
            case 1554:
            
                        randomGeneratorStep++;
                        return 0.9364954081829637;
                        
            case 1555:
            
                        randomGeneratorStep++;
                        return 0.0006442680023610592;
                        
            case 1556:
            
                        randomGeneratorStep++;
                        return 0.19489767379127443;
                        
            case 1557:
            
                        randomGeneratorStep++;
                        return 0.9956661940086633;
                        
            case 1558:
            
                        randomGeneratorStep++;
                        return 0.5422255294397473;
                        
            case 1559:
            
                        randomGeneratorStep++;
                        return 0.13477491377852857;
                        
            case 1560:
            
                        randomGeneratorStep++;
                        return 0.4182143188081682;
                        
            case 1561:
            
                        randomGeneratorStep++;
                        return 0.06925518508069217;
                        
            case 1562:
            
                        randomGeneratorStep++;
                        return 0.5139634830411524;
                        
            case 1563:
            
                        randomGeneratorStep++;
                        return 0.703274680301547;
                        
            case 1564:
            
                        randomGeneratorStep++;
                        return 0.17260903189890087;
                        
            case 1565:
            
                        randomGeneratorStep++;
                        return 0.9706418793648481;
                        
            case 1566:
            
                        randomGeneratorStep++;
                        return 0.4607494401279837;
                        
            case 1567:
            
                        randomGeneratorStep++;
                        return 0.745930511271581;
                        
            case 1568:
            
                        randomGeneratorStep++;
                        return 0.28682623943313956;
                        
            case 1569:
            
                        randomGeneratorStep++;
                        return 0.8780924170278013;
                        
            case 1570:
            
                        randomGeneratorStep++;
                        return 0.18311460758559406;
                        
            case 1571:
            
                        randomGeneratorStep++;
                        return 0.30532665946520865;
                        
            case 1572:
            
                        randomGeneratorStep++;
                        return 0.24890899378806353;
                        
            case 1573:
            
                        randomGeneratorStep++;
                        return 0.5875243151094764;
                        
            case 1574:
            
                        randomGeneratorStep++;
                        return 0.8410963853821158;
                        
            case 1575:
            
                        randomGeneratorStep++;
                        return 0.7279666811227798;
                        
            case 1576:
            
                        randomGeneratorStep++;
                        return 0.16842588526196778;
                        
            case 1577:
            
                        randomGeneratorStep++;
                        return 0.4113013413734734;
                        
            case 1578:
            
                        randomGeneratorStep++;
                        return 0.732507660984993;
                        
            case 1579:
            
                        randomGeneratorStep++;
                        return 0.43464975943788886;
                        
            case 1580:
            
                        randomGeneratorStep++;
                        return 0.13020132412202656;
                        
            case 1581:
            
                        randomGeneratorStep++;
                        return 0.6517654221970588;
                        
            case 1582:
            
                        randomGeneratorStep++;
                        return 0.33490633871406317;
                        
            case 1583:
            
                        randomGeneratorStep++;
                        return 0.28835468157194555;
                        
            case 1584:
            
                        randomGeneratorStep++;
                        return 0.5975027785170823;
                        
            case 1585:
            
                        randomGeneratorStep++;
                        return 0.0198175476398319;
                        
            case 1586:
            
                        randomGeneratorStep++;
                        return 0.04976097773760557;
                        
            case 1587:
            
                        randomGeneratorStep++;
                        return 0.3260479948949069;
                        
            case 1588:
            
                        randomGeneratorStep++;
                        return 0.24776512337848544;
                        
            case 1589:
            
                        randomGeneratorStep++;
                        return 0.6379885112401098;
                        
            case 1590:
            
                        randomGeneratorStep++;
                        return 0.8577084715943784;
                        
            case 1591:
            
                        randomGeneratorStep++;
                        return 0.2146818817127496;
                        
            case 1592:
            
                        randomGeneratorStep++;
                        return 0.2935050434898585;
                        
            case 1593:
            
                        randomGeneratorStep++;
                        return 0.4136350129265338;
                        
            case 1594:
            
                        randomGeneratorStep++;
                        return 0.9218491809442639;
                        
            case 1595:
            
                        randomGeneratorStep++;
                        return 0.1703436600510031;
                        
            case 1596:
            
                        randomGeneratorStep++;
                        return 0.23952667484991252;
                        
            case 1597:
            
                        randomGeneratorStep++;
                        return 0.007822330808266997;
                        
            case 1598:
            
                        randomGeneratorStep++;
                        return 0.43961661495268345;
                        
            case 1599:
            
                        randomGeneratorStep++;
                        return 0.5484888199716806;
                        
            case 1600:
            
                        randomGeneratorStep++;
                        return 0.2579396949149668;
                        
            case 1601:
            
                        randomGeneratorStep++;
                        return 0.6326438796240836;
                        
            case 1602:
            
                        randomGeneratorStep++;
                        return 0.8660732468124479;
                        
            case 1603:
            
                        randomGeneratorStep++;
                        return 0.7323305893223733;
                        
            case 1604:
            
                        randomGeneratorStep++;
                        return 0.24933228339068592;
                        
            case 1605:
            
                        randomGeneratorStep++;
                        return 0.825237930752337;
                        
            case 1606:
            
                        randomGeneratorStep++;
                        return 0.010923992842435837;
                        
            case 1607:
            
                        randomGeneratorStep++;
                        return 0.5386917078867555;
                        
            case 1608:
            
                        randomGeneratorStep++;
                        return 0.8641838531475514;
                        
            case 1609:
            
                        randomGeneratorStep++;
                        return 0.2556606759317219;
                        
            case 1610:
            
                        randomGeneratorStep++;
                        return 0.6793175011407584;
                        
            case 1611:
            
                        randomGeneratorStep++;
                        return 0.3875855423975736;
                        
            case 1612:
            
                        randomGeneratorStep++;
                        return 0.8804788831621408;
                        
            case 1613:
            
                        randomGeneratorStep++;
                        return 0.03600247669965029;
                        
            case 1614:
            
                        randomGeneratorStep++;
                        return 0.9737374889664352;
                        
            case 1615:
            
                        randomGeneratorStep++;
                        return 0.8930299733765423;
                        
            case 1616:
            
                        randomGeneratorStep++;
                        return 0.7054960373789072;
                        
            case 1617:
            
                        randomGeneratorStep++;
                        return 0.825971144484356;
                        
            case 1618:
            
                        randomGeneratorStep++;
                        return 0.5669296307023615;
                        
            case 1619:
            
                        randomGeneratorStep++;
                        return 0.8896837674546987;
                        
            case 1620:
            
                        randomGeneratorStep++;
                        return 0.7869933629408479;
                        
            case 1621:
            
                        randomGeneratorStep++;
                        return 0.8531448082067072;
                        
            case 1622:
            
                        randomGeneratorStep++;
                        return 0.5558889117091894;
                        
            case 1623:
            
                        randomGeneratorStep++;
                        return 0.30344110750593245;
                        
            case 1624:
            
                        randomGeneratorStep++;
                        return 0.13747126096859574;
                        
            case 1625:
            
                        randomGeneratorStep++;
                        return 0.6530538022052497;
                        
            case 1626:
            
                        randomGeneratorStep++;
                        return 0.8182959773112088;
                        
            case 1627:
            
                        randomGeneratorStep++;
                        return 0.011002427199855447;
                        
            case 1628:
            
                        randomGeneratorStep++;
                        return 0.14413319993764162;
                        
            case 1629:
            
                        randomGeneratorStep++;
                        return 0.9548812864813954;
                        
            case 1630:
            
                        randomGeneratorStep++;
                        return 0.706661838805303;
                        
            case 1631:
            
                        randomGeneratorStep++;
                        return 0.2245235804002732;
                        
            case 1632:
            
                        randomGeneratorStep++;
                        return 0.7536875428631902;
                        
            case 1633:
            
                        randomGeneratorStep++;
                        return 0.5789404886309057;
                        
            case 1634:
            
                        randomGeneratorStep++;
                        return 0.719075363362208;
                        
            case 1635:
            
                        randomGeneratorStep++;
                        return 0.6274465783499181;
                        
            case 1636:
            
                        randomGeneratorStep++;
                        return 0.19812858779914677;
                        
            case 1637:
            
                        randomGeneratorStep++;
                        return 0.14395898208022118;
                        
            case 1638:
            
                        randomGeneratorStep++;
                        return 0.027204030426219106;
                        
            case 1639:
            
                        randomGeneratorStep++;
                        return 0.6711972339544445;
                        
            case 1640:
            
                        randomGeneratorStep++;
                        return 0.5870238679926842;
                        
            case 1641:
            
                        randomGeneratorStep++;
                        return 0.3569861657451838;
                        
            case 1642:
            
                        randomGeneratorStep++;
                        return 0.22375151398591697;
                        
            case 1643:
            
                        randomGeneratorStep++;
                        return 0.11308422847650945;
                        
            case 1644:
            
                        randomGeneratorStep++;
                        return 0.2375867587979883;
                        
            case 1645:
            
                        randomGeneratorStep++;
                        return 0.16135327448137105;
                        
            case 1646:
            
                        randomGeneratorStep++;
                        return 0.5208936866838485;
                        
            case 1647:
            
                        randomGeneratorStep++;
                        return 0.4290441900957376;
                        
            case 1648:
            
                        randomGeneratorStep++;
                        return 0.6876786688808352;
                        
            case 1649:
            
                        randomGeneratorStep++;
                        return 0.14267795765772462;
                        
            case 1650:
            
                        randomGeneratorStep++;
                        return 0.23345329938456416;
                        
            case 1651:
            
                        randomGeneratorStep++;
                        return 0.37463814415968955;
                        
            case 1652:
            
                        randomGeneratorStep++;
                        return 0.5873462879098952;
                        
            case 1653:
            
                        randomGeneratorStep++;
                        return 0.44588593137450516;
                        
            case 1654:
            
                        randomGeneratorStep++;
                        return 0.38917682645842433;
                        
            case 1655:
            
                        randomGeneratorStep++;
                        return 0.4257101353723556;
                        
            case 1656:
            
                        randomGeneratorStep++;
                        return 0.3185340801719576;
                        
            case 1657:
            
                        randomGeneratorStep++;
                        return 0.2971900221891701;
                        
            case 1658:
            
                        randomGeneratorStep++;
                        return 0.35883265919983387;
                        
            case 1659:
            
                        randomGeneratorStep++;
                        return 0.7016521354671568;
                        
            case 1660:
            
                        randomGeneratorStep++;
                        return 0.25788767635822296;
                        
            case 1661:
            
                        randomGeneratorStep++;
                        return 0.013604056788608432;
                        
            case 1662:
            
                        randomGeneratorStep++;
                        return 0.34112917073071003;
                        
            case 1663:
            
                        randomGeneratorStep++;
                        return 0.8934823595918715;
                        
            case 1664:
            
                        randomGeneratorStep++;
                        return 0.05648514349013567;
                        
            case 1665:
            
                        randomGeneratorStep++;
                        return 0.9734646051656455;
                        
            case 1666:
            
                        randomGeneratorStep++;
                        return 0.35477443714626133;
                        
            case 1667:
            
                        randomGeneratorStep++;
                        return 0.8722507653292269;
                        
            case 1668:
            
                        randomGeneratorStep++;
                        return 0.05885303416289389;
                        
            case 1669:
            
                        randomGeneratorStep++;
                        return 0.3893198864534497;
                        
            case 1670:
            
                        randomGeneratorStep++;
                        return 0.07304592290893197;
                        
            case 1671:
            
                        randomGeneratorStep++;
                        return 0.10870416439138353;
                        
            case 1672:
            
                        randomGeneratorStep++;
                        return 0.7861062232404947;
                        
            case 1673:
            
                        randomGeneratorStep++;
                        return 0.06760048726573586;
                        
            case 1674:
            
                        randomGeneratorStep++;
                        return 0.26070725731551647;
                        
            case 1675:
            
                        randomGeneratorStep++;
                        return 0.47718518204055727;
                        
            case 1676:
            
                        randomGeneratorStep++;
                        return 0.8727270476520061;
                        
            case 1677:
            
                        randomGeneratorStep++;
                        return 0.5410689851269126;
                        
            case 1678:
            
                        randomGeneratorStep++;
                        return 0.9429480733815581;
                        
            case 1679:
            
                        randomGeneratorStep++;
                        return 0.9508409865666181;
                        
            case 1680:
            
                        randomGeneratorStep++;
                        return 0.9435201974119991;
                        
            case 1681:
            
                        randomGeneratorStep++;
                        return 0.7219236691016704;
                        
            case 1682:
            
                        randomGeneratorStep++;
                        return 0.005246415035799146;
                        
            case 1683:
            
                        randomGeneratorStep++;
                        return 0.2890435648150742;
                        
            case 1684:
            
                        randomGeneratorStep++;
                        return 0.24150942056439817;
                        
            case 1685:
            
                        randomGeneratorStep++;
                        return 0.8826436707749963;
                        
            case 1686:
            
                        randomGeneratorStep++;
                        return 0.555783576099202;
                        
            case 1687:
            
                        randomGeneratorStep++;
                        return 0.07455260143615305;
                        
            case 1688:
            
                        randomGeneratorStep++;
                        return 0.940212125191465;
                        
            case 1689:
            
                        randomGeneratorStep++;
                        return 0.15557997743599117;
                        
            case 1690:
            
                        randomGeneratorStep++;
                        return 0.7122969818301499;
                        
            case 1691:
            
                        randomGeneratorStep++;
                        return 0.946725269779563;
                        
            case 1692:
            
                        randomGeneratorStep++;
                        return 0.8983040021266788;
                        
            case 1693:
            
                        randomGeneratorStep++;
                        return 0.9902152244467288;
                        
            case 1694:
            
                        randomGeneratorStep++;
                        return 0.7534466327633709;
                        
            case 1695:
            
                        randomGeneratorStep++;
                        return 0.6992373764514923;
                        
            case 1696:
            
                        randomGeneratorStep++;
                        return 0.8307312619872391;
                        
            case 1697:
            
                        randomGeneratorStep++;
                        return 0.7326789496000856;
                        
            case 1698:
            
                        randomGeneratorStep++;
                        return 0.17061873828060925;
                        
            case 1699:
            
                        randomGeneratorStep++;
                        return 0.2819306736346334;
                        
            case 1700:
            
                        randomGeneratorStep++;
                        return 0.9958745269104838;
                        
            case 1701:
            
                        randomGeneratorStep++;
                        return 0.05658060731366277;
                        
            case 1702:
            
                        randomGeneratorStep++;
                        return 0.41720144590362906;
                        
            case 1703:
            
                        randomGeneratorStep++;
                        return 0.28766202623955905;
                        
            case 1704:
            
                        randomGeneratorStep++;
                        return 0.5468953961972147;
                        
            case 1705:
            
                        randomGeneratorStep++;
                        return 0.14327656477689743;
                        
            case 1706:
            
                        randomGeneratorStep++;
                        return 0.00833619455806911;
                        
            case 1707:
            
                        randomGeneratorStep++;
                        return 0.24730552500113845;
                        
            case 1708:
            
                        randomGeneratorStep++;
                        return 0.06511231791228056;
                        
            case 1709:
            
                        randomGeneratorStep++;
                        return 0.6378627971280366;
                        
            case 1710:
            
                        randomGeneratorStep++;
                        return 0.12821241607889533;
                        
            case 1711:
            
                        randomGeneratorStep++;
                        return 0.3524669024627656;
                        
            case 1712:
            
                        randomGeneratorStep++;
                        return 0.22545148758217692;
                        
            case 1713:
            
                        randomGeneratorStep++;
                        return 0.9778049867600203;
                        
            case 1714:
            
                        randomGeneratorStep++;
                        return 0.24544099252671003;
                        
            case 1715:
            
                        randomGeneratorStep++;
                        return 0.6634442456997931;
                        
            case 1716:
            
                        randomGeneratorStep++;
                        return 0.17850194009952247;
                        
            case 1717:
            
                        randomGeneratorStep++;
                        return 0.5073930595535785;
                        
            case 1718:
            
                        randomGeneratorStep++;
                        return 0.2975189082790166;
                        
            case 1719:
            
                        randomGeneratorStep++;
                        return 0.3412192608229816;
                        
            case 1720:
            
                        randomGeneratorStep++;
                        return 0.11610204703174531;
                        
            case 1721:
            
                        randomGeneratorStep++;
                        return 0.48440255504101515;
                        
            case 1722:
            
                        randomGeneratorStep++;
                        return 0.6479770664591342;
                        
            case 1723:
            
                        randomGeneratorStep++;
                        return 0.31512506678700447;
                        
            case 1724:
            
                        randomGeneratorStep++;
                        return 0.9699222310446203;
                        
            case 1725:
            
                        randomGeneratorStep++;
                        return 0.14539291011169553;
                        
            case 1726:
            
                        randomGeneratorStep++;
                        return 0.724782592849806;
                        
            case 1727:
            
                        randomGeneratorStep++;
                        return 0.9544889181852341;
                        
            case 1728:
            
                        randomGeneratorStep++;
                        return 0.5536531829275191;
                        
            case 1729:
            
                        randomGeneratorStep++;
                        return 0.29543012427166104;
                        
            case 1730:
            
                        randomGeneratorStep++;
                        return 0.24803578457795084;
                        
            case 1731:
            
                        randomGeneratorStep++;
                        return 0.5000692186877131;
                        
            case 1732:
            
                        randomGeneratorStep++;
                        return 0.48484280914999545;
                        
            case 1733:
            
                        randomGeneratorStep++;
                        return 0.6810852601192892;
                        
            case 1734:
            
                        randomGeneratorStep++;
                        return 0.839388195425272;
                        
            case 1735:
            
                        randomGeneratorStep++;
                        return 0.7275406876578927;
                        
            case 1736:
            
                        randomGeneratorStep++;
                        return 0.7437343790661544;
                        
            case 1737:
            
                        randomGeneratorStep++;
                        return 0.26140202209353447;
                        
            case 1738:
            
                        randomGeneratorStep++;
                        return 0.3168029368389398;
                        
            case 1739:
            
                        randomGeneratorStep++;
                        return 0.2788190364371985;
                        
            case 1740:
            
                        randomGeneratorStep++;
                        return 0.7165225772187114;
                        
            case 1741:
            
                        randomGeneratorStep++;
                        return 0.6826650477014482;
                        
            case 1742:
            
                        randomGeneratorStep++;
                        return 0.31608143798075616;
                        
            case 1743:
            
                        randomGeneratorStep++;
                        return 0.5803206181153655;
                        
            case 1744:
            
                        randomGeneratorStep++;
                        return 0.919072779128328;
                        
            case 1745:
            
                        randomGeneratorStep++;
                        return 0.39072098792530596;
                        
            case 1746:
            
                        randomGeneratorStep++;
                        return 0.49217802891507745;
                        
            case 1747:
            
                        randomGeneratorStep++;
                        return 0.1270875995978713;
                        
            case 1748:
            
                        randomGeneratorStep++;
                        return 0.20696024596691132;
                        
            case 1749:
            
                        randomGeneratorStep++;
                        return 0.385775062488392;
                        
            case 1750:
            
                        randomGeneratorStep++;
                        return 0.9930216029752046;
                        
            case 1751:
            
                        randomGeneratorStep++;
                        return 0.09136039670556784;
                        
            case 1752:
            
                        randomGeneratorStep++;
                        return 0.3377130653243512;
                        
            case 1753:
            
                        randomGeneratorStep++;
                        return 0.3667014630045742;
                        
            case 1754:
            
                        randomGeneratorStep++;
                        return 0.7056162026710808;
                        
            case 1755:
            
                        randomGeneratorStep++;
                        return 0.12529343459755182;
                        
            case 1756:
            
                        randomGeneratorStep++;
                        return 0.1649003333877772;
                        
            case 1757:
            
                        randomGeneratorStep++;
                        return 0.5682404404506087;
                        
            case 1758:
            
                        randomGeneratorStep++;
                        return 0.5924162911251187;
                        
            case 1759:
            
                        randomGeneratorStep++;
                        return 0.09577465080656111;
                        
            case 1760:
            
                        randomGeneratorStep++;
                        return 0.3901608034502715;
                        
            case 1761:
            
                        randomGeneratorStep++;
                        return 0.8254757025279105;
                        
            case 1762:
            
                        randomGeneratorStep++;
                        return 0.16853414452634752;
                        
            case 1763:
            
                        randomGeneratorStep++;
                        return 0.9668033311609179;
                        
            case 1764:
            
                        randomGeneratorStep++;
                        return 0.457114826887846;
                        
            case 1765:
            
                        randomGeneratorStep++;
                        return 0.27435591584071517;
                        
            case 1766:
            
                        randomGeneratorStep++;
                        return 0.7012038500979543;
                        
            case 1767:
            
                        randomGeneratorStep++;
                        return 0.7610085161868483;
                        
            case 1768:
            
                        randomGeneratorStep++;
                        return 0.13134642480872571;
                        
            case 1769:
            
                        randomGeneratorStep++;
                        return 0.15769247943535447;
                        
            case 1770:
            
                        randomGeneratorStep++;
                        return 0.482844150159508;
                        
            case 1771:
            
                        randomGeneratorStep++;
                        return 0.16561910160817206;
                        
            case 1772:
            
                        randomGeneratorStep++;
                        return 0.9898620911408216;
                        
            case 1773:
            
                        randomGeneratorStep++;
                        return 0.8897592308931053;
                        
            case 1774:
            
                        randomGeneratorStep++;
                        return 0.407112923450768;
                        
            case 1775:
            
                        randomGeneratorStep++;
                        return 0.4169445913285017;
                        
            case 1776:
            
                        randomGeneratorStep++;
                        return 0.07788785453885794;
                        
            case 1777:
            
                        randomGeneratorStep++;
                        return 0.19398343609645963;
                        
            case 1778:
            
                        randomGeneratorStep++;
                        return 0.33663492393679917;
                        
            case 1779:
            
                        randomGeneratorStep++;
                        return 0.6933168338146061;
                        
            case 1780:
            
                        randomGeneratorStep++;
                        return 0.17739728838205338;
                        
            case 1781:
            
                        randomGeneratorStep++;
                        return 0.17120958538725972;
                        
            case 1782:
            
                        randomGeneratorStep++;
                        return 0.3292708480730653;
                        
            case 1783:
            
                        randomGeneratorStep++;
                        return 0.8198666959069669;
                        
            case 1784:
            
                        randomGeneratorStep++;
                        return 0.10693469038233161;
                        
            case 1785:
            
                        randomGeneratorStep++;
                        return 0.031154615804553032;
                        
            case 1786:
            
                        randomGeneratorStep++;
                        return 0.4247757624834776;
                        
            case 1787:
            
                        randomGeneratorStep++;
                        return 0.8103047881741077;
                        
            case 1788:
            
                        randomGeneratorStep++;
                        return 0.11306143621914089;
                        
            case 1789:
            
                        randomGeneratorStep++;
                        return 0.748922829516232;
                        
            case 1790:
            
                        randomGeneratorStep++;
                        return 0.38493020995520055;
                        
            case 1791:
            
                        randomGeneratorStep++;
                        return 0.3325244439765811;
                        
            case 1792:
            
                        randomGeneratorStep++;
                        return 0.8802068198565394;
                        
            case 1793:
            
                        randomGeneratorStep++;
                        return 0.2351636823732406;
                        
            case 1794:
            
                        randomGeneratorStep++;
                        return 0.9150813489686698;
                        
            case 1795:
            
                        randomGeneratorStep++;
                        return 0.19749646307900548;
                        
            case 1796:
            
                        randomGeneratorStep++;
                        return 0.5081056174822152;
                        
            case 1797:
            
                        randomGeneratorStep++;
                        return 0.5860698530450463;
                        
            case 1798:
            
                        randomGeneratorStep++;
                        return 0.32095298636704683;
                        
            case 1799:
            
                        randomGeneratorStep++;
                        return 0.7540503581985831;
                        
            case 1800:
            
                        randomGeneratorStep++;
                        return 0.3676856174133718;
                        
            case 1801:
            
                        randomGeneratorStep++;
                        return 0.9971463927067816;
                        
            case 1802:
            
                        randomGeneratorStep++;
                        return 0.16926301922649145;
                        
            case 1803:
            
                        randomGeneratorStep++;
                        return 0.3637010082602501;
                        
            case 1804:
            
                        randomGeneratorStep++;
                        return 0.4800991176161915;
                        
            case 1805:
            
                        randomGeneratorStep++;
                        return 0.8859952911734581;
                        
            case 1806:
            
                        randomGeneratorStep++;
                        return 0.154917519306764;
                        
            case 1807:
            
                        randomGeneratorStep++;
                        return 0.26924014603719115;
                        
            case 1808:
            
                        randomGeneratorStep++;
                        return 0.2986413666512817;
                        
            case 1809:
            
                        randomGeneratorStep++;
                        return 0.3271350373979658;
                        
            case 1810:
            
                        randomGeneratorStep++;
                        return 0.5463809196371585;
                        
            case 1811:
            
                        randomGeneratorStep++;
                        return 0.8629334138240665;
                        
            case 1812:
            
                        randomGeneratorStep++;
                        return 0.6014724958222359;
                        
            case 1813:
            
                        randomGeneratorStep++;
                        return 0.756041377549991;
                        
            case 1814:
            
                        randomGeneratorStep++;
                        return 0.1517731249332428;
                        
            case 1815:
            
                        randomGeneratorStep++;
                        return 0.5675804449710995;
                        
            case 1816:
            
                        randomGeneratorStep++;
                        return 0.6318221816327423;
                        
            case 1817:
            
                        randomGeneratorStep++;
                        return 0.12405972508713603;
                        
            case 1818:
            
                        randomGeneratorStep++;
                        return 0.6444432029966265;
                        
            case 1819:
            
                        randomGeneratorStep++;
                        return 0.809118612902239;
                        
            case 1820:
            
                        randomGeneratorStep++;
                        return 0.07173512154258788;
                        
            case 1821:
            
                        randomGeneratorStep++;
                        return 0.26218139939010143;
                        
            case 1822:
            
                        randomGeneratorStep++;
                        return 0.3747721412219107;
                        
            case 1823:
            
                        randomGeneratorStep++;
                        return 0.4500801411923021;
                        
            case 1824:
            
                        randomGeneratorStep++;
                        return 0.7036962923593819;
                        
            case 1825:
            
                        randomGeneratorStep++;
                        return 0.6003902293741703;
                        
            case 1826:
            
                        randomGeneratorStep++;
                        return 0.9721336979418993;
                        
            case 1827:
            
                        randomGeneratorStep++;
                        return 0.3004229851067066;
                        
            case 1828:
            
                        randomGeneratorStep++;
                        return 0.08792348951101303;
                        
            case 1829:
            
                        randomGeneratorStep++;
                        return 0.48782902187667787;
                        
            case 1830:
            
                        randomGeneratorStep++;
                        return 0.28028337471187115;
                        
            case 1831:
            
                        randomGeneratorStep++;
                        return 0.5316948399413377;
                        
            case 1832:
            
                        randomGeneratorStep++;
                        return 0.5484468007925898;
                        
            case 1833:
            
                        randomGeneratorStep++;
                        return 0.18486211984418333;
                        
            case 1834:
            
                        randomGeneratorStep++;
                        return 0.3789748200215399;
                        
            case 1835:
            
                        randomGeneratorStep++;
                        return 0.3047694186680019;
                        
            case 1836:
            
                        randomGeneratorStep++;
                        return 0.5921266048680991;
                        
            case 1837:
            
                        randomGeneratorStep++;
                        return 0.0998696202877909;
                        
            case 1838:
            
                        randomGeneratorStep++;
                        return 0.3344112322665751;
                        
            case 1839:
            
                        randomGeneratorStep++;
                        return 0.8145703391637653;
                        
            case 1840:
            
                        randomGeneratorStep++;
                        return 0.385806025005877;
                        
            case 1841:
            
                        randomGeneratorStep++;
                        return 0.30483131343498826;
                        
            case 1842:
            
                        randomGeneratorStep++;
                        return 0.9254938994999975;
                        
            case 1843:
            
                        randomGeneratorStep++;
                        return 0.6468954454176128;
                        
            case 1844:
            
                        randomGeneratorStep++;
                        return 0.7415132881142199;
                        
            case 1845:
            
                        randomGeneratorStep++;
                        return 0.14269642531871796;
                        
            case 1846:
            
                        randomGeneratorStep++;
                        return 0.32119506783783436;
                        
            case 1847:
            
                        randomGeneratorStep++;
                        return 0.14230948500335217;
                        
            case 1848:
            
                        randomGeneratorStep++;
                        return 0.34402100346051157;
                        
            case 1849:
            
                        randomGeneratorStep++;
                        return 0.49037585547193885;
                        
            case 1850:
            
                        randomGeneratorStep++;
                        return 0.5614247694611549;
                        
            case 1851:
            
                        randomGeneratorStep++;
                        return 0.6139609792735428;
                        
            case 1852:
            
                        randomGeneratorStep++;
                        return 0.025001361034810543;
                        
            case 1853:
            
                        randomGeneratorStep++;
                        return 0.7282482264563441;
                        
            case 1854:
            
                        randomGeneratorStep++;
                        return 0.7759724520146847;
                        
            case 1855:
            
                        randomGeneratorStep++;
                        return 0.25479183020070195;
                        
            case 1856:
            
                        randomGeneratorStep++;
                        return 0.12213135440833867;
                        
            case 1857:
            
                        randomGeneratorStep++;
                        return 0.5184500757604837;
                        
            case 1858:
            
                        randomGeneratorStep++;
                        return 0.662366624455899;
                        
            case 1859:
            
                        randomGeneratorStep++;
                        return 0.608099450590089;
                        
            case 1860:
            
                        randomGeneratorStep++;
                        return 0.18011630792170763;
                        
            case 1861:
            
                        randomGeneratorStep++;
                        return 0.7312035332433879;
                        
            case 1862:
            
                        randomGeneratorStep++;
                        return 0.9913797732442617;
                        
            case 1863:
            
                        randomGeneratorStep++;
                        return 0.03705024626106024;
                        
            case 1864:
            
                        randomGeneratorStep++;
                        return 0.37499933247454464;
                        
            case 1865:
            
                        randomGeneratorStep++;
                        return 0.17480044555850327;
                        
            case 1866:
            
                        randomGeneratorStep++;
                        return 0.08692945539951324;
                        
            case 1867:
            
                        randomGeneratorStep++;
                        return 0.10769768920727074;
                        
            case 1868:
            
                        randomGeneratorStep++;
                        return 0.3643139626365155;
                        
            case 1869:
            
                        randomGeneratorStep++;
                        return 0.8581766178831458;
                        
            case 1870:
            
                        randomGeneratorStep++;
                        return 0.24266711389645934;
                        
            case 1871:
            
                        randomGeneratorStep++;
                        return 0.42102249315939844;
                        
            case 1872:
            
                        randomGeneratorStep++;
                        return 0.7052655047737062;
                        
            case 1873:
            
                        randomGeneratorStep++;
                        return 0.3341521732509136;
                        
            case 1874:
            
                        randomGeneratorStep++;
                        return 0.38512677419930696;
                        
            case 1875:
            
                        randomGeneratorStep++;
                        return 0.8672279564198107;
                        
            case 1876:
            
                        randomGeneratorStep++;
                        return 0.19763222942128778;
                        
            case 1877:
            
                        randomGeneratorStep++;
                        return 0.024694423656910658;
                        
            case 1878:
            
                        randomGeneratorStep++;
                        return 0.627996219554916;
                        
            case 1879:
            
                        randomGeneratorStep++;
                        return 0.307569089345634;
                        
            case 1880:
            
                        randomGeneratorStep++;
                        return 0.8274451163597405;
                        
            case 1881:
            
                        randomGeneratorStep++;
                        return 0.12407225021161139;
                        
            case 1882:
            
                        randomGeneratorStep++;
                        return 0.37473470298573375;
                        
            case 1883:
            
                        randomGeneratorStep++;
                        return 0.30945647321641445;
                        
            case 1884:
            
                        randomGeneratorStep++;
                        return 0.42636335478164256;
                        
            case 1885:
            
                        randomGeneratorStep++;
                        return 0.554779598955065;
                        
            case 1886:
            
                        randomGeneratorStep++;
                        return 0.1983890263363719;
                        
            case 1887:
            
                        randomGeneratorStep++;
                        return 0.759621953824535;
                        
            case 1888:
            
                        randomGeneratorStep++;
                        return 0.7846779820974916;
                        
            case 1889:
            
                        randomGeneratorStep++;
                        return 0.6480430474039167;
                        
            case 1890:
            
                        randomGeneratorStep++;
                        return 0.814406776567921;
                        
            case 1891:
            
                        randomGeneratorStep++;
                        return 0.4378335673827678;
                        
            case 1892:
            
                        randomGeneratorStep++;
                        return 0.9645501847844571;
                        
            case 1893:
            
                        randomGeneratorStep++;
                        return 0.6359408223070204;
                        
            case 1894:
            
                        randomGeneratorStep++;
                        return 0.1100184042006731;
                        
            case 1895:
            
                        randomGeneratorStep++;
                        return 0.5310169560834765;
                        
            case 1896:
            
                        randomGeneratorStep++;
                        return 0.4002233794890344;
                        
            case 1897:
            
                        randomGeneratorStep++;
                        return 0.38751364313066006;
                        
            case 1898:
            
                        randomGeneratorStep++;
                        return 0.21794797386974096;
                        
            case 1899:
            
                        randomGeneratorStep++;
                        return 0.9951114233117551;
                        
            case 1900:
            
                        randomGeneratorStep++;
                        return 0.12732807779684663;
                        
            case 1901:
            
                        randomGeneratorStep++;
                        return 0.6631997942458838;
                        
            case 1902:
            
                        randomGeneratorStep++;
                        return 0.11053703515790403;
                        
            case 1903:
            
                        randomGeneratorStep++;
                        return 0.31220396352000535;
                        
            case 1904:
            
                        randomGeneratorStep++;
                        return 0.6200174004770815;
                        
            case 1905:
            
                        randomGeneratorStep++;
                        return 0.18636057688854635;
                        
            case 1906:
            
                        randomGeneratorStep++;
                        return 0.3874614592641592;
                        
            case 1907:
            
                        randomGeneratorStep++;
                        return 0.2654162854887545;
                        
            case 1908:
            
                        randomGeneratorStep++;
                        return 0.9020494129508734;
                        
            case 1909:
            
                        randomGeneratorStep++;
                        return 0.5517332837916911;
                        
            case 1910:
            
                        randomGeneratorStep++;
                        return 0.34156214632093906;
                        
            case 1911:
            
                        randomGeneratorStep++;
                        return 0.687685550423339;
                        
            case 1912:
            
                        randomGeneratorStep++;
                        return 0.20055677462369204;
                        
            case 1913:
            
                        randomGeneratorStep++;
                        return 0.12250612769275904;
                        
            case 1914:
            
                        randomGeneratorStep++;
                        return 0.2292147937696427;
                        
            case 1915:
            
                        randomGeneratorStep++;
                        return 0.47434460278600454;
                        
            case 1916:
            
                        randomGeneratorStep++;
                        return 0.8149711594451219;
                        
            case 1917:
            
                        randomGeneratorStep++;
                        return 0.7599092903546989;
                        
            case 1918:
            
                        randomGeneratorStep++;
                        return 0.47743701562285423;
                        
            case 1919:
            
                        randomGeneratorStep++;
                        return 0.0718672233633697;
                        
            case 1920:
            
                        randomGeneratorStep++;
                        return 0.9473195637110621;
                        
            case 1921:
            
                        randomGeneratorStep++;
                        return 0.46055008191615343;
                        
            case 1922:
            
                        randomGeneratorStep++;
                        return 0.0495627005584538;
                        
            case 1923:
            
                        randomGeneratorStep++;
                        return 0.2968930678907782;
                        
            case 1924:
            
                        randomGeneratorStep++;
                        return 0.503285433165729;
                        
            case 1925:
            
                        randomGeneratorStep++;
                        return 0.5374653057660908;
                        
            case 1926:
            
                        randomGeneratorStep++;
                        return 0.7446140702813864;
                        
            case 1927:
            
                        randomGeneratorStep++;
                        return 0.9311877882573754;
                        
            case 1928:
            
                        randomGeneratorStep++;
                        return 0.5686528978403658;
                        
            case 1929:
            
                        randomGeneratorStep++;
                        return 0.07980185141786933;
                        
            case 1930:
            
                        randomGeneratorStep++;
                        return 0.19238440715707839;
                        
            case 1931:
            
                        randomGeneratorStep++;
                        return 0.26162490621209145;
                        
            case 1932:
            
                        randomGeneratorStep++;
                        return 0.44166482985019684;
                        
            case 1933:
            
                        randomGeneratorStep++;
                        return 0.475485720904544;
                        
            case 1934:
            
                        randomGeneratorStep++;
                        return 0.3315397519618273;
                        
            case 1935:
            
                        randomGeneratorStep++;
                        return 0.5213732530828565;
                        
            case 1936:
            
                        randomGeneratorStep++;
                        return 0.06438337452709675;
                        
            case 1937:
            
                        randomGeneratorStep++;
                        return 0.36082748672924936;
                        
            case 1938:
            
                        randomGeneratorStep++;
                        return 0.9249186001252383;
                        
            case 1939:
            
                        randomGeneratorStep++;
                        return 0.40121581009589136;
                        
            case 1940:
            
                        randomGeneratorStep++;
                        return 0.3191726333461702;
                        
            case 1941:
            
                        randomGeneratorStep++;
                        return 0.6521972548216581;
                        
            case 1942:
            
                        randomGeneratorStep++;
                        return 0.5710382633842528;
                        
            case 1943:
            
                        randomGeneratorStep++;
                        return 0.8422498551663011;
                        
            case 1944:
            
                        randomGeneratorStep++;
                        return 0.11982217570766807;
                        
            case 1945:
            
                        randomGeneratorStep++;
                        return 0.4696207141969353;
                        
            case 1946:
            
                        randomGeneratorStep++;
                        return 0.900172712514177;
                        
            case 1947:
            
                        randomGeneratorStep++;
                        return 0.5775611093267798;
                        
            case 1948:
            
                        randomGeneratorStep++;
                        return 0.5122541836462915;
                        
            case 1949:
            
                        randomGeneratorStep++;
                        return 0.9402353174518794;
                        
            case 1950:
            
                        randomGeneratorStep++;
                        return 0.10067656473256648;
                        
            case 1951:
            
                        randomGeneratorStep++;
                        return 0.25689495354890823;
                        
            case 1952:
            
                        randomGeneratorStep++;
                        return 0.28216045745648444;
                        
            case 1953:
            
                        randomGeneratorStep++;
                        return 0.4292441192083061;
                        
            case 1954:
            
                        randomGeneratorStep++;
                        return 0.3193229946773499;
                        
            case 1955:
            
                        randomGeneratorStep++;
                        return 0.9607278627809137;
                        
            case 1956:
            
                        randomGeneratorStep++;
                        return 0.023876820923760533;
                        
            case 1957:
            
                        randomGeneratorStep++;
                        return 0.6938853799365461;
                        
            case 1958:
            
                        randomGeneratorStep++;
                        return 0.49892693292349577;
                        
            case 1959:
            
                        randomGeneratorStep++;
                        return 0.4959963886067271;
                        
            case 1960:
            
                        randomGeneratorStep++;
                        return 0.7134634396061301;
                        
            case 1961:
            
                        randomGeneratorStep++;
                        return 0.14761226600967348;
                        
            case 1962:
            
                        randomGeneratorStep++;
                        return 0.7339444051031023;
                        
            case 1963:
            
                        randomGeneratorStep++;
                        return 0.9506348769646138;
                        
            case 1964:
            
                        randomGeneratorStep++;
                        return 0.3704034020192921;
                        
            case 1965:
            
                        randomGeneratorStep++;
                        return 0.8006451393011957;
                        
            case 1966:
            
                        randomGeneratorStep++;
                        return 0.3279265477322042;
                        
            case 1967:
            
                        randomGeneratorStep++;
                        return 0.819825247861445;
                        
            case 1968:
            
                        randomGeneratorStep++;
                        return 0.8837399738840759;
                        
            case 1969:
            
                        randomGeneratorStep++;
                        return 0.94676264654845;
                        
            case 1970:
            
                        randomGeneratorStep++;
                        return 0.969549079425633;
                        
            case 1971:
            
                        randomGeneratorStep++;
                        return 0.7797128229867667;
                        
            case 1972:
            
                        randomGeneratorStep++;
                        return 0.16592242545448244;
                        
            case 1973:
            
                        randomGeneratorStep++;
                        return 0.6833088195417076;
                        
            case 1974:
            
                        randomGeneratorStep++;
                        return 0.09199107973836362;
                        
            case 1975:
            
                        randomGeneratorStep++;
                        return 0.9445010148920119;
                        
            case 1976:
            
                        randomGeneratorStep++;
                        return 0.5515956149902195;
                        
            case 1977:
            
                        randomGeneratorStep++;
                        return 0.10730841476470232;
                        
            case 1978:
            
                        randomGeneratorStep++;
                        return 0.0041590307373553514;
                        
            case 1979:
            
                        randomGeneratorStep++;
                        return 0.3186281253583729;
                        
            case 1980:
            
                        randomGeneratorStep++;
                        return 0.8799055372364819;
                        
            case 1981:
            
                        randomGeneratorStep++;
                        return 0.9517107610590756;
                        
            case 1982:
            
                        randomGeneratorStep++;
                        return 0.6995378257706761;
                        
            case 1983:
            
                        randomGeneratorStep++;
                        return 0.04460656316950917;
                        
            case 1984:
            
                        randomGeneratorStep++;
                        return 0.27022357378154993;
                        
            case 1985:
            
                        randomGeneratorStep++;
                        return 0.3741206170525402;
                        
            case 1986:
            
                        randomGeneratorStep++;
                        return 0.8001794829033315;
                        
            case 1987:
            
                        randomGeneratorStep++;
                        return 0.10100397188216448;
                        
            case 1988:
            
                        randomGeneratorStep++;
                        return 0.402071536751464;
                        
            case 1989:
            
                        randomGeneratorStep++;
                        return 0.6668959483504295;
                        
            case 1990:
            
                        randomGeneratorStep++;
                        return 0.7875759566668421;
                        
            case 1991:
            
                        randomGeneratorStep++;
                        return 0.304154388140887;
                        
            case 1992:
            
                        randomGeneratorStep++;
                        return 0.9626791495829821;
                        
            case 1993:
            
                        randomGeneratorStep++;
                        return 0.24203636217862368;
                        
            case 1994:
            
                        randomGeneratorStep++;
                        return 0.43792796158231795;
                        
            case 1995:
            
                        randomGeneratorStep++;
                        return 0.11898093554191291;
                        
            case 1996:
            
                        randomGeneratorStep++;
                        return 0.612069739960134;
                        
            case 1997:
            
                        randomGeneratorStep++;
                        return 0.8510742445942014;
                        
            case 1998:
            
                        randomGeneratorStep++;
                        return 0.6477057822048664;
                        
            case 1999:
            
                        randomGeneratorStep++;
                        return 0.27229244937188923;
                        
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
        