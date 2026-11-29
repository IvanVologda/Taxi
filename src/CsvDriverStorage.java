import java.nio.file.Path;

public class CsvDriverStorage extends AbstractFileStorage<Driver> implements DriverStorage{
    public CsvDriverStorage(Path filepath) {
        super(filepath);
    }

    @Override
    protected Driver parseLine(String line) {
        throw new UnsupportedOperationException("Пока не реализовано");
    }

    @Override
    protected String formatItem(Driver driver){
        throw new UnsupportedOperationException("Пока не реализовано");
    }

    @Override
    protected String header(){
        return "id,name,phone,licenseNumber,carType,status";
    }
}
