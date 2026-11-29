import java.nio.file.Path;
import java.util.List;

public abstract class AbstractFileStorage<T> {
    protected final Path filepath;

    public AbstractFileStorage(Path filepath) {
        this.filepath = filepath;
    }
    protected abstract T parseLine(String line);
    protected abstract String formatItem(T item);
    protected abstract String header();

    public final List<T> load() {
        throw new UnsupportedOperationException("Пока не реализовано");
    }

    public final void saveAll(List<T> items) {
        throw new UnsupportedOperationException("Пока не реализовано");
    }
}
