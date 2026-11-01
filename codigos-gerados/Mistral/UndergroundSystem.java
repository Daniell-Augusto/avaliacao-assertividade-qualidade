import java.util.HashMap;
import java.util.Map;

class UndergroundSystem {

    private static class CheckIn {
        String stationName;
        int time;

        CheckIn(String stationName, int time) {
            this.stationName = stationName;
            this.time = time;
        }
    }

    private static class TripData {
        long totalTime;
        int count;

        TripData(long totalTime, int count) {
            this.totalTime = totalTime;
            this.count = count;
        }
    }

    private final Map<Integer, CheckIn> checkIns = new HashMap<>();
    private final Map<String, TripData> trips = new HashMap<>();

    public UndergroundSystem() {
    }

    public void checkIn(int id, String stationName, int t) {
        checkIns.put(id, new CheckIn(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        CheckIn checkIn = checkIns.remove(id);
        String route = checkIn.stationName + "->" + stationName;
        int duration = t - checkIn.time;
        TripData data = trips.get(route);
        if (data == null) {
            trips.put(route, new TripData(duration, 1));
        } else {
            data.totalTime += duration;
            data.count++;
        }
    }

    public double getAverageTime(String startStation, String endStation) {
        TripData data = trips.get(startStation + "->" + endStation);
        return (double) data.totalTime / data.count;
    }
}
