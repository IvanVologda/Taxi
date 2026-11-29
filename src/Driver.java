public class Driver {
    private final int id;
    private String name;
    private String phone;
    private String licenseNumber;
    private CarType carType;
    private DriverStatus status;

    public Driver(int id, String name, String phone, String licenseNumber,
                  CarType carType) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.licenseNumber = licenseNumber;
        this.carType = carType;
        this.status = DriverStatus.FREE;
    }

    public CarType getCarType() {
        return carType;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public DriverStatus getStatus() {
        return status;
    }

    public boolean isFree() {
        return status == DriverStatus.FREE;
    }
    public void takeOrder() {
        status = DriverStatus.ON_ORDER;
    }
    public void release() {
        status = DriverStatus.FREE;
    }
}
