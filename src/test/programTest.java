package test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class programTest {

    private static final Path FILE = Path.of("src", "adatok.csv");
    private static final String ELVALASZTO = ",";
    private static final Set<String> FIZETESI_MODOK =
            Set.of("atutalas", "csekk", "kartya", "keszpenz");

    public static void main(String[] args) throws IOException {
        tesztesetek();
    }

    private static void tesztesetek() throws IOException {
        List<String> sorok = tesztFileMegvan();

        try { tesztSorokSzamaPont100(sorok); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { tesztSoronkent4adat(sorok); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { tesztRendszam3Betu3SzamFormatumu(sorok); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { tesztVanAzonosRendszam(sorok); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { tesztNincsMeghatarozatlanFizetesimod(sorok); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
    }

    private static List<String> tesztFileMegvan() throws IOException {
        List<String> sorok = Files.readAllLines(FILE);
        System.out.println("OK: a file megvan.");
        return sorok;
    }

    private static void tesztSorokSzamaPont100(List<String> sorok) {
        int adatSorok = sorok.size() - 1; // az első sor (fejléc) nem számít

        if (adatSorok != 100) {
            throw new IllegalStateException(
                    "HIBA: nem 100 adatsor van (fejléc nélkül), hanem: " + adatSorok);
        }
        System.out.println("OK: a sorok száma 100.");

        // assert-et a jvm alapvetően nem engedélyezi, külön bootstrap classel vagy runtime configgal engedélyeztethető csak
    }

    private static void tesztSoronkent4adat(List<String> sorok) {
        for (int i = 1; i < sorok.size(); i++) {
            String[] mezok = sorok.get(i).split(ELVALASZTO, -1);
            if (mezok.length != 4) {
                throw new IllegalStateException(
                        "HIBA: a(z) " + (i + 1) + ". sorban nem 4 adat van, hanem "
                                + mezok.length + ": " + sorok.get(i));
            }
        }
        System.out.println("OK: minden sorban 4 adat van.");
    }

    private static void tesztRendszam3Betu3SzamFormatumu(List<String> sorok) {
        for (int i = 1; i < sorok.size(); i++) {
            String rendszam = sorok.get(i).split(ELVALASZTO, -1)[0];
            if (!rendszam.matches("[A-Z]{3}-[0-9]{3}")) {
                throw new IllegalStateException(
                        "HIBA: a(z) " + (i + 1) + ". sorban a rendszám nem 3 betű - 3 szám "
                                + "formátumú: " + rendszam);
            }
        }
        System.out.println("OK: minden rendszám 3 betű - 3 szám formátumú.");
    }

    private static void tesztVanAzonosRendszam(List<String> sorok) {
        Map<String, List<Integer>> elofordulasok = new LinkedHashMap<>();
        for (int i = 1; i < sorok.size(); i++) {
            String rendszam = sorok.get(i).split(ELVALASZTO, -1)[0];
            elofordulasok.computeIfAbsent(rendszam, k -> new ArrayList<>()).add(i + 1);
        }

        StringBuilder hiba = new StringBuilder();
        for (Map.Entry<String, List<Integer>> e : elofordulasok.entrySet()) {
            if (e.getValue().size() > 1) {
                hiba.append("\n  ").append(e.getKey())
                        .append(" -> sorok: ").append(e.getValue());
            }
        }

        if (hiba.length() > 0) {
            throw new IllegalStateException("HIBA: ismétlődő rendszám(ok):" + hiba);
        }
        System.out.println("OK: nincs két azonos rendszám.");
    }

    private static void tesztNincsMeghatarozatlanFizetesimod(List<String> sorok) {
        for (int i = 1; i < sorok.size(); i++) {
            String fizetesimod = sorok.get(i).split(ELVALASZTO, -1)[3];
            if (!FIZETESI_MODOK.contains(fizetesimod)) {
                throw new IllegalStateException(
                        "HIBA: a(z) " + (i + 1) + ". sorban meghatározatlan fizetési mód: \""
                                + fizetesimod + "\" (engedélyezett: " + FIZETESI_MODOK + ")");
            }
        }
        System.out.println("OK: minden fizetési mód meghatározott.");
    }
}
