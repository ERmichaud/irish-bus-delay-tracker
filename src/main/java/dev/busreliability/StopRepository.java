package dev.busreliability;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class StopRepository {
    private final JdbcTemplate jdbcTemplate;

    public StopRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Stop> searchStops(String search) {
        String sql = """
                SELECT stop_id, stop_code, stop_name, stop_lat, stop_lon
                FROM stops
                WHERE stop_name ILIKE ?
                    OR stop_code = ?
                ORDER BY stop_name
                LIMIT 50
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Stop(
                        rs.getString("stop_id"),
                        rs.getString("stop_code"),
                        rs.getString("stop_name"),
                        rs.getObject("stop_lat", Double.class),
                        rs.getObject("stop_lon", Double.class)
                ), "%" + search + "%", search);
    }
}
