package dev.busreliability;

public class Stop {
    private final String stopId;
    private final String stopCode;
    private final String stopName;
    private final Double latitude;
    private final Double longitude;
    public Stop(String stopId, String stopCode, String stopName, Double latitude, Double longitude) {
        this.stopId = stopId;
        this.stopCode = stopCode;
        this.stopName = stopName;
        this.latitude = latitude;
        this.longitude =longitude;
    }

    public String getStopId() {
        return stopId;
    }

    public String getStopCode() {
        return stopCode;
    }

    public String getStopName() {
        return stopName;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }
}
