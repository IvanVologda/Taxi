import java.util.ArrayList;
import java.util.List;

public class CustomerRepository {
    private final CustomerStorage storage;
    private final List<Customer> customers;

    public CustomerRepository(CustomerStorage storage) {
        this.storage = storage;
        this.customers = new ArrayList<>();
    }

    public void add(Customer customer) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<Customer> findAll() {
        throw new UnsupportedOperationException("TODO");
    }

    public void save() {
        throw new UnsupportedOperationException("TODO");
    }
}
