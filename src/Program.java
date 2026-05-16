import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Program {
    public static void main(String[] args) throws IOException {
        Files.readAllLines(Path.of("adatok.csv"));
    }
}
