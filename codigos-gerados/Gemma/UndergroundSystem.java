import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {

    private static class CheckInData {
        String stationName;
        int time;

        CheckInData(String stationName, int time) {
            this.stationName = stationName;
            this.time = time;
        }
    }

    private static class RouteData {
        long totalTime;
        int tripCount;

        RouteData(long totalTime, int tripCount) {
            this.totalTime = totalTime;
            this.tripCount = tripCount;
        }
    }

    private final Map<Integer, CheckInData> checkInMap;
    private final Map<String, RouteData> routeMap;

    public UndergroundSystem() {
        checkInMap = new HashMap<>();
        routeMap = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        checkInMap.put(id, new CheckInData(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        CheckInData checkIn = checkInMap.remove(id);
        String routeKey = checkIn.stationName + "->" + stationName;
        int travelTime = t - checkIn.time;

        RouteData routeData = routeMap.get(routeKey);
        if (routeData == null) {
            routeMap.put(routeKey, new RouteData(travelTime, 1));
        } else {
            routeData.totalTime += travelTime;
            routeData.tripCount++;
        }
    }

    public double getAverageTime(String startStation, String endStation) {
        String routeKey = startStation + "->" + endStation;
        RouteData routeData = routeMap.get(routeKey);
        return (double) routeData.totalTime / routeData.tripCount;
    }
}
