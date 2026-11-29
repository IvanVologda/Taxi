import java.util.List;

public interface TripStorage {
    List<Trip> load();
    void saveAll(List<Trip> trips);
}

