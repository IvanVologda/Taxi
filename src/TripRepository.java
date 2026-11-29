import java.util.ArrayList;
import java.util.List;

public class TripRepository {
    private final TripStorage storage;
    private final List<Trip> trips;
    private int nextId;

    public TripRepository(TripStorage storage) {
        this.storage = storage;
        this.trips = new ArrayList<>(); // TODO: загрузить заявки из storage
        this.nextId = 1; // TODO: вычислить по максимальному ID после загрузки
    }

    public int getNextId() {
        return nextId++;
    }

    public void add(Trip trip) {
        throw new UnsupportedOperationException("TODO");
    }

    public Trip findById(int id) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Trip> findAll() {
        throw new UnsupportedOperationException("TODO");
    }

    public void save() {
        throw new UnsupportedOperationException("TODO");
    }
}
