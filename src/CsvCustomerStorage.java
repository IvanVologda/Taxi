import java.nio.file.Path;

public class CsvCustomerStorage extends AbstractFileStorage<Customer> implements CustomerStorage {
    public CsvCustomerStorage(Path filepath) {
        super(filepath);
    }

    @Override
    protected Customer parseLine(String line) {
        throw new UnsupportedOperationException("Пока не реализовано");
    }

    @Override
    protected String formatItem(Customer customer) {
        throw new UnsupportedOperationException("Пока не реализовано");
    }

    @Override
    protected String header() {
        return "name,numberPhone";
    }
}
