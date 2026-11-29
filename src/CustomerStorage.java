import java.util.List;

public interface CustomerStorage {
    List<Customer> load();

    void saveAll(List<Customer> customers);
}
