import java.util.ArrayList;
import java.util.List;

public class DriverRepository {
    private final DriverStorage storage;
    private final List<Driver> drivers;
    private int nextId;

    public DriverRepository(DriverStorage storage) {
        this.storage = storage;
        this.drivers = new ArrayList<>();
        this.nextId = 1;
    }

    public int getNextId() {
        return nextId++;
    }

    public void add(Driver driver) {
        throw new UnsupportedOperationException("TODO");
    }

    public Driver findById(int id) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Driver> findAll() {
        throw new UnsupportedOperationException("TODO");
    }

    public void save() {
        throw new UnsupportedOperationException("TODO");
    }
}
