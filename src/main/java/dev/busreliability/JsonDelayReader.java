package dev.busreliability;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.util.ArrayList;

public class JsonDelayReader {
    public static ArrayList<TripUpdate> extractDelays(String json) throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(json);
        JsonNode entities = root.get("entity");

        ArrayList<TripUpdate> trips = new ArrayList<>();
        //ArrayList<BusDelay> delays = new ArrayList<>();

        for(int i = 0; i < entities.size(); i++) {
            JsonNode entity = entities.get(i);

            JsonNode tripUpdate = entity.get("trip_update");
            if (tripUpdate == null) {
                continue;
            }

            JsonNode trip = tripUpdate.get("trip");
            if (trip == null || !trip.hasNonNull("trip_id")) {
                continue;
            }

            String tripId = trip.get("trip_id").asText();
            String routeId = trip.get("route_id").asText(null);
            String startDate = trip.get("start_date").asText(null);
            String startTime = trip.get("start_time").asText(null);

            Integer directionId = readInteger(trip, "direction_id");
            String scheduleRelationship = trip.path("schedule_relationship").asText("SCHEDULED");
            Long timestamp = readLong(tripUpdate, "timestamp");
            ArrayList<StopPrediction> stopPredictions = new ArrayList<>();
            JsonNode stopUpdates = tripUpdate.path("stop_time_update");
            for (int j = 0; j < stopUpdates.size(); j++) {
                JsonNode stopUpdate = stopUpdates.get(j);

                String stopId = stopUpdate.path("stop_id").asText(null);
                Integer stopSequence = readInteger(stopUpdate, "stop_sequence");

                JsonNode arrival = stopUpdate.path("arrival");
                JsonNode departure = stopUpdate.path("departure");

                Integer arrivalDelay = readInteger(arrival, "delay");
                Long arrivalTime = readLong(arrival, "time");

                Integer departureDelay = readInteger(departure, "delay");
                Long departureTime = readLong(departure, "time");

                String stopRelationship = stopUpdate.path("schedule_relationship").asText("SCHEDULED");
                StopPrediction prediction = new StopPrediction(stopId, stopSequence, arrivalDelay, arrivalTime, departureDelay, departureTime, scheduleRelationship);
                stopPredictions.add(prediction);
            }

            TripUpdate update = new TripUpdate(tripId, startTime, startDate, scheduleRelationship, routeId, directionId, stopPredictions, timestamp);
            trips.add(update);
        }

            //IR - Iarnód Éireann
            //10000 GREEN - Luas green line
            //10000 RED - Luas red line
            /*
            boolean isBus =
                    routeId.startsWith("1_") || //Dublin bus
                            routeId.startsWith("2_") || //bus Éireann
                            routeId.startsWith("3_") || //Go-ahead Ireland
                            routeId.startsWith("03C_") || //Go-ahead
                            routeId.startsWith("WFRD_"); //Waterford bus Éireann
            if(!isBus) {
                continue;
            }
            JsonNode stopUpdates = tripUpdate.get("stop_time_update");
            if(stopUpdates == null) {
                continue;
            }
            for(int j = 0; j < stopUpdates.size(); j++) {
                JsonNode arrival = stopUpdates.get(j).get("arrival");
                if(arrival != null && arrival.hasNonNull("delay")) {
                    int delay = arrival.get("delay").asInt();
                    delays.add(new BusDelay(routeId, delay));
                }
            }
        }

             */
        return trips;
    }

    private static Integer readInteger(JsonNode node, String field) {
        if(node.hasNonNull(field)) {
            return node.get(field).asInt();
        }
        return null;
    }
    private static Long readLong(JsonNode node, String field) {
        if(node.hasNonNull(field)) {
            return node.get(field).asLong();
        }
        return null;
    }

}
