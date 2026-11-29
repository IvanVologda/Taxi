import java.util.List;

public class TariffCatalog {
    private final List<Tariff> tariffs;

    public TariffCatalog(List<Tariff> tariffs) {
        this.tariffs = tariffs;
    }

    public Tariff findByCarType(CarType carType) {
        throw new UnsupportedOperationException("TODO");
    }
}
