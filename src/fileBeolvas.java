import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class fileBeolvas {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src", "adatok.csv");

        List<String> sorok = Files.readAllLines(path);

        List<Fuvar> fuvarok = new ArrayList<>();
        for (int i = 1; i < sorok.size(); i++) {
            String[] mezok = sorok.get(i).split(",");
            fuvarok.add(new Fuvar(mezok[0], Integer.parseInt(mezok[1]), Double.parseDouble(mezok[2]), mezok[3]));
        }
    }
}