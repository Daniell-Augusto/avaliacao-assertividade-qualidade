import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {

    private static class CheckInInfo {
        final String station;
        final int time;

        CheckInInfo(String station, int time) {
            this.station = station;
            this.time = time;
        }
    }

    private static class Stats {
        long totalTime;
        int count;
    }

    private final Map<Integer, CheckInInfo> checkIns;
    private final Map<String, Stats> trips;

    public UndergroundSystem() {
        this.checkIns = new HashMap<>();
        this.trips = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        checkIns.put(id, new CheckInInfo(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        CheckInInfo info = checkIns.remove(id);
        if (info == null) {
            return;
        }
        String route = info.station + "->" + stationName;
        Stats stats = trips.computeIfAbsent(route, k -> new Stats());
        stats.totalTime += t - info.time;
        stats.count++;
    }

    public double getAverageTime(String startStation, String endStation) {
        Stats stats = trips.get(startStation + "->" + endStation);
        if (stats == null || stats.count == 0) {
            return 0.0;
        }
        return (double) stats.totalTime / stats.count;
    }
}
