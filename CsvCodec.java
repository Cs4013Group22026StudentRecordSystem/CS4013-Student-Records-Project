import java.util.List;

final class CsvCodec {
    private CsvCodec() {
    }

    static String[] parseLine(String line) {
        return line.split(",", -1);
    }

    static String encodeRow(List<String> fields) {
        return String.join(",", fields);
    }
}
