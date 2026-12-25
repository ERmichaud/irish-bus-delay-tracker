package dev.busreliability;

import java.util.List;

public class TripUpdate {
    private String tripId;
    private String startTime;
    private String startDate;
    private String scheduleRelationship;
    private String routeId;
    private Integer directionId;
    private List<StopPrediction> stopPredictions;
    private Long timestamp;

    public TripUpdate(String tripId, String startTime, String startDate, String scheduleRelationship, String routeId, Integer directionId, List<StopPrediction> stopPredictions, Long timestamp) {
        this.tripId = tripId;
        this.startTime = startTime;
        this.startDate = startDate;
        this.scheduleRelationship = scheduleRelationship;
        this.routeId = routeId;
        this.directionId = directionId;
        this.stopPredictions = stopPredictions;
        this.timestamp = timestamp;
    }

    public String getTripId() {
        return tripId;
    }
    public String getStartTime() {
        return startTime;
    }
    public String getStartDate() {
        return startDate;
    }
    public String getScheduleRelationship() {
        return scheduleRelationship;
    }
    public String getRouteId() {
        return routeId;
    }
    public Integer getDirectionId() {
        return directionId;
    }
    public List<StopPrediction> getStopPredictions() {
        return stopPredictions;
    }
    public Long getTimestamp() {
        return timestamp;
    }
}
