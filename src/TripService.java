import java.time.LocalDateTime;
import java.util.List;

public class TripService {
    private final TripRepository tripRepository;
    private final DriverRepository driverRepository;
    private final TariffCatalog tariffCatalog;

    public TripService(TripRepository tripRepository,
                       DriverRepository driverRepository,
                       TariffCatalog tariffCatalog) {
        this.tripRepository = tripRepository;
        this.driverRepository = driverRepository;
        this.tariffCatalog = tariffCatalog;
    }

    public Trip createTrip(Customer customer, String from, String to,
                           LocalDateTime when, CarType type, double km) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean assignDriver(int tripId, int driverId) {
        Trip trip = tripRepository.findById(tripId);
        Driver driver = driverRepository.findById(driverId);
        if (trip == null || driver == null || !trip.assignDriver(driver)) return false;

        driver.takeOrder();
        tripRepository.save();
        driverRepository.save();
        return true;
    }

    public boolean startTrip(int tripId) {
        throw new UnsupportedOperationException("TODO");
    }

    public boolean finishTrip(int tripId) {
        Trip trip = tripRepository.findById(tripId);
        if (trip == null || !trip.finish()) return false;

        Driver driver = trip.getDriver();
        if (driver != null) driver.release();
        tripRepository.save();
        driverRepository.save();
        return true;
    }

    public boolean cancelTrip(int tripId) {
        Trip trip = tripRepository.findById(tripId);
        if (trip == null || !trip.cancel()) return false;

        Driver driver = trip.getDriver();
        if (driver != null) driver.release();
        tripRepository.save();
        driverRepository.save();
        return true;
    }

    public List<Trip> findAll() {
        throw new UnsupportedOperationException("TODO");
    }
}
