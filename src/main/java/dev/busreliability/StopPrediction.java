package dev.busreliability;

public class StopPrediction {
    private String stopId;
    private Integer stopSequence;
    private Integer arrivalDelay;
    private Long arrivalTime;
    private Integer departureDelay;
    private Long departureTime;
    private String scheduleRelationship;

    public StopPrediction(String stopId, Integer stopSequence, Integer arrivalDelay, Long arrivalTime, Integer departureDelay, Long departureTime, String scheduleRelationship) {
        this.stopId = stopId;
        this.stopSequence = stopSequence;
        this.arrivalDelay = arrivalDelay;
        this.arrivalTime = arrivalTime;
        this.departureDelay = departureDelay;
        this.departureTime = departureTime;
        this.scheduleRelationship = scheduleRelationship;
    }

    public String getStopId() {
        return stopId;
    }
    public Integer getStopSequence() {
        return stopSequence;
    }
    public Integer getArrivalDelay() {
        return arrivalDelay;
    }
    public Long getArrivalTime() {
        return arrivalTime;
    }
    public Integer getDepartureDelay() {
        return departureDelay;
    }
    public Long getDepartureTime() {
        return departureTime;
    }
    public String getScheduleRelationship() {
        return scheduleRelationship;
    }
}
