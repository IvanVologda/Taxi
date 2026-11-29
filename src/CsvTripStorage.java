import java.nio.file.Path;

public class CsvTripStorage extends AbstractFileStorage<Trip> implements TripStorage{
    public CsvTripStorage(Path filepath) {
        super(filepath);
    }

    @Override
    protected Trip parseLine(String line) {
        throw new UnsupportedOperationException("Пока не реализовано");
    }

    @Override
    protected String formatItem(Trip trip){
        throw new UnsupportedOperationException("Пока не реализовано");
    }

    @Override
    protected String header(){
        return "id,customer,fromAddress,toAddress";
    }
}
