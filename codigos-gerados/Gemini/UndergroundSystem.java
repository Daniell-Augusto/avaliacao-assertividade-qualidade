import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {
    private static class CheckInRecord {
        String stationName;
        int t;

        CheckInRecord(String stationName, int t) {
            this.stationName = stationName;
            this.t = t;
        }
    }

    private static class RouteStats {
        long totalTime;
        int count;

        RouteStats(long totalTime, int count) {
            this.totalTime = totalTime;
            this.count = count;
        }
    }

    private Map<Integer, CheckInRecord> checkIns;
    private Map<String, RouteStats> routes;

    public UndergroundSystem() {
        checkIns = new HashMap<>();
        routes = new HashMap<>();
    }
    
    public void checkIn(int id, String stationName, int t) {
        checkIns.put(id, new CheckInRecord(stationName, t));
    }
    
    public void checkOut(int id, String stationName, int t) {
        CheckInRecord record = checkIns.remove(id);
        if (record != null) {
            String routeKey = record.stationName + "->" + stationName;
            int travelTime = t - record.t;
            RouteStats stats = routes.get(routeKey);
            if (stats == null) {
                routes.put(routeKey, new RouteStats(travelTime, 1));
            } else {
                stats.totalTime += travelTime;
                stats.count++;
            }
        }
    }
    
    public double getAverageTime(String startStation, String endStation) {
        String routeKey = startStation + "->" + endStation;
        RouteStats stats = routes.get(routeKey);
        if (stats == null || stats.count == 0) {
            return 0.0;
        }
        return (double) stats.totalTime / stats.count;
    }
}
