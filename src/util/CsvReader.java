package util;
import java.util.*;

public abstract class CsvReader<T> {
    public abstract List<T> read(String file) throws Exception;
}
