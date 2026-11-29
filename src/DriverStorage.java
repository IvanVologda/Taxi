import java.util.List;

public interface DriverStorage {
    List<Driver> load();

    void saveAll(List<Driver> drivers);
}
