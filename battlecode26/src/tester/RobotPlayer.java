package tester;

import battlecode.common.*;
public class RobotPlayer {
    public static void run(RobotController rc) throws GameActionException{
        while(true){
            switch (rc.getType()) {
                case BABY_RAT:
                    runRat(rc);
                    break;
            
                default:
                    runKing(rc);
                    break;
            }
            Clock.yield();
        }
    }
    static double scoreMapInfo(MapInfo map){
        if(map.isWall()) return 1.0;
        if(map.hasCheeseMine()) return 2.0;
        if(map.isDirt()) return 3.0 + map.getCheeseAmount() / 1000;
        return 4.0 + map.getTrap().ordinal() + map.getCheeseAmount() / 1000;
    }
    static boolean lastDirection = true;
    static double[] mapRepresentation = new double[49]; 
    static double[] playerTeamRepresentation = new double[81];
    static double[] enemyTeamRepresentation = new double[81];  
    static void runRat(RobotController rc) throws GameActionException{
        MapLocation location = rc.getLocation();
        MapInfo[] firstPass = rc.senseNearbyMapInfos(0);
        RobotInfo[] firstPassRobots = rc.senseNearbyRobots(0);
        if(lastDirection){
            if(rc.canTurn()){
                rc.turn(Direction.NORTHWEST);
            }
        }else{
            if(rc.canTurn()){
                rc.turn(Direction.NORTHEAST);
            }
        }
        MapInfo[] secondPass = rc.senseNearbyMapInfos(0);
        RobotInfo[] secondPassRobots = rc.senseNearbyRobots(-1);
        int firstPassLength = firstPass.length;
        int secondPassLength = secondPass.length;
        int firstPassRobotsLength = firstPassRobots.length;
        int secondPassRobotsLength = secondPassRobots.length;
        int bytecode = Clock.getBytecodeNum();
        MapInfo map;
        MapLocation loc;
        for(;firstPassLength-->0;){
            map = firstPass[firstPassLength];
            loc = map.getMapLocation();
            mapRepresentation[(loc.x - location.x + 3) * 7 + loc.y - location.y + 3] = scoreMapInfo(map);
            rc.setIndicatorDot(loc, 255,0,0);
        }
        for(;secondPassLength-->0;){
            map = secondPass[secondPassLength];
            loc = map.getMapLocation();
            mapRepresentation[(loc.x - location.x + 3) * 7 + loc.y - location.y + 3] = scoreMapInfo(map);
            rc.setIndicatorDot(loc, 255,0,0);
        }
        RobotInfo robot;
        int encoding;
        for(;firstPassRobotsLength-->0;){
            robot = firstPassRobots[firstPassRobotsLength];
            loc = robot.getLocation();
            rc.setIndicatorDot(loc, 0,255,0);
            encoding = (loc.x - location.x + 4) * 7 + loc.y - location.y + 4;
            if(robot.team.isPlayer()){
                playerTeamRepresentation[encoding] = 1.0;
            } else enemyTeamRepresentation[encoding] = 1.0;
        }
        for(;secondPassRobotsLength-->0;){
            robot = secondPassRobots[secondPassRobotsLength];
            loc = robot.getLocation();
            rc.setIndicatorDot(loc, 0,255,0);
            encoding = (loc.x - location.x + 4) * 7 + loc.y - location.y + 4;
            if(robot.team.isPlayer()){
                playerTeamRepresentation[encoding] = 1.0;
            } else enemyTeamRepresentation[encoding] = 1.0;
        }
        System.out.println(Clock.getBytecodeNum() - bytecode);
        lastDirection = !lastDirection;
    }
    static void runKing(RobotController rc) throws GameActionException{
        MapLocation self = rc.getLocation();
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
        for(Direction dir : direction){
            if(rc.canBuildRat(self.add(dir).add(dir))){
            rc.buildRat(self.add(dir).add(dir));
        }
        }
    }
}
