public class Tariff {
    private final CarType carType;
    private final double pricePerKm;

    public Tariff(CarType carType, double pricePerKm) {
        this.carType = carType;
        this.pricePerKm = pricePerKm;
    }

    public double costFor(double km) {
        return pricePerKm * km;
    }

    public CarType getCarType() {
        return carType;
    }

    public double getPricePerKm() {
        return pricePerKm;
    }
}
