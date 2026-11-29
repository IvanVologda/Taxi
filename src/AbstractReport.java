import java.util.List;

public abstract class AbstractReport implements Report {
    @Override
    public abstract void print(List<Trip> trips);

    protected void printTitle(String title) {
        throw new UnsupportedOperationException("TODO");
    }

    protected void printRow(String name, int count, double total) {
        throw new UnsupportedOperationException("TODO");
    }
}
