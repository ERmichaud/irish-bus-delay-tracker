package dev.busreliability;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StopService {

    private final StopRepository stopRepository;

    public StopService(StopRepository stopRepository) {
        this.stopRepository = stopRepository;
    }

    public List<Stop> searchStops(String search) {
        if (search == null || search.isBlank()) {
            return List.of();
        }
        return stopRepository.searchStops(search.trim());
    }
}
