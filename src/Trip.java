import java.time.LocalDateTime;

public class Trip {
    private final int id;
    private final Customer customer;
    private final LocalDateTime createdAt;
    private String fromAddress;
    private String toAddress;
    private LocalDateTime desiredTime;
    private CarType carType;
    private TripStatus status;
    private Driver driver;
    private double estimatedCost;

    public Trip(Customer customer, int id, String fromAddress, String toAddress,
                LocalDateTime desiredTime, CarType carType, double estimatedCost) {
        this.customer = customer;
        this.id = id;
        this.fromAddress = fromAddress;
        this.toAddress = toAddress;
        this.desiredTime = desiredTime;
        this.carType = carType;
        this.status = TripStatus.NEW;
        this.driver = null;
        this.estimatedCost = estimatedCost;
        this.createdAt = LocalDateTime.now();
    }

    public boolean assignDriver(Driver driver) {
        if (status != TripStatus.NEW || driver == null
                || !driver.isFree() || driver.getCarType() != carType) {
            return false;
        }
        this.driver = driver;
        status = TripStatus.ASSIGNED;
        return true;
    }

    public boolean start() {
        if (status != TripStatus.ASSIGNED) return false;
        status = TripStatus.IN_PROGRESS;
        return true;
    }

    public boolean finish() {
        if (status != TripStatus.IN_PROGRESS) return false;
        status = TripStatus.FINISHED;
        return true;
    }

    public boolean cancel() {
        if (status != TripStatus.NEW && status != TripStatus.ASSIGNED) return false;
        status = TripStatus.CANCELED;
        return true;
    }

    public int getId() { return id; }
    public Customer getCustomer() { return customer; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public String getFromAddress() { return fromAddress; }
    public String getToAddress() { return toAddress; }
    public LocalDateTime getDesiredTime() { return desiredTime; }
    public CarType getCarType() { return carType; }
    public TripStatus getStatus() { return status; }
    public Driver getDriver() { return driver; }
    public double getEstimatedCost() { return estimatedCost; }
}
