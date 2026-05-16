// I. lépés: töltsd fel a GitLinket, ahol látszik a generált fájl és a beolvasott alapszerkezet, bármilyen kérdés megválaszolásához felkészítve!
// II. lépés: a mellékelt kérdésekre készítsd el a programot! A 6,7 feladatot meg lehet próbálni tömbbel, a 8. feladaton csak gondolkozz!

// 1.: Összes fuvar értéke
// 2.: Legdrágább fuvar rendszáma
// 3.: Legolcsóbb fuvar forintban
// 4.: Hány kártyás fizetés volt
// 5. Minden fizetési mód meghatározott:
// 6.: hányféle fizetési mód van?
// 7. hány darab autó van a rendszerben?
// 8. melyik autó mennyi fuvart teljesített?

package test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class programElemzes {

    private static final Path FILE = Path.of("src", "adatok.csv");
    private static final String ELVALASZTO = ",";
    private static final Set<String> FIZETESI_MODOK =
            Set.of("atutalas", "csekk", "kartya", "keszpenz");

    public static void main(String[] args) throws IOException {
        feladatok();
    }

    private static void feladatok() throws IOException {
        List<String> sorok = Files.readAllLines(FILE);
        osszesErtek(sorok);
        legdragabbRendszama(sorok);
        legolcsobbForintban(sorok);
        kartyasFizetesek(sorok);
        mindenModMeghatarozott(sorok);
        fizetesiModFajtak(sorok);
        autokSzama(sorok);
        autoFuvarok(sorok);
    }

    private static void osszesErtek(List<String> sorok) {
        double osszesen = 0;
        for (int i = 1; i < sorok.size(); i++) {
            osszesen += Double.parseDouble(sorok.get(i).split(ELVALASZTO, -1)[2]);
        }
        System.out.println("1. Összes fuvar értéke: " + (long) osszesen + " Ft");
    }

    private static void legdragabbRendszama(List<String> sorok) {
        double maxOsszeg = Double.NEGATIVE_INFINITY;
        String rendszam = null;
        for (int i = 1; i < sorok.size(); i++) {
            String[] mezok = sorok.get(i).split(ELVALASZTO, -1);
            double osszeg = Double.parseDouble(mezok[2]);
            if (osszeg > maxOsszeg) {
                maxOsszeg = osszeg;
                rendszam = mezok[0];
            }
        }
        System.out.println("2. Legdrágább fuvar rendszáma: " + rendszam
                + " (" + (long) maxOsszeg + " Ft)");
    }

    private static void legolcsobbForintban(List<String> sorok) {
        double minOsszeg = Double.POSITIVE_INFINITY;
        for (int i = 1; i < sorok.size(); i++) {
            double osszeg = Double.parseDouble(sorok.get(i).split(ELVALASZTO, -1)[2]);
            if (osszeg < minOsszeg) {
                minOsszeg = osszeg;
            }
        }
        System.out.println("3. Legolcsóbb fuvar: " + (long) minOsszeg + " Ft");
    }

    private static void kartyasFizetesek(List<String> sorok) {
        int kartyasDb = 0;
        for (int i = 1; i < sorok.size(); i++) {
            if (sorok.get(i).split(ELVALASZTO, -1)[3].equals("kartya")) {
                kartyasDb++;
            }
        }
        System.out.println("4. Kártyás fizetések száma: " + kartyasDb);
    }

    private static void mindenModMeghatarozott(List<String> sorok) {
        Set<String> ismeretlen = new LinkedHashSet<>();
        for (int i = 1; i < sorok.size(); i++) {
            String fm = sorok.get(i).split(ELVALASZTO, -1)[3];
            if (!FIZETESI_MODOK.contains(fm)) {
                ismeretlen.add(fm);
            }
        }
        System.out.println("5. Minden fizetési mód meghatározott: "
                + (ismeretlen.isEmpty() ? "igen" : "nem, ismeretlen: " + ismeretlen));
    }

    private static void fizetesiModFajtak(List<String> sorok) {
        Set<String> modok = new LinkedHashSet<>();
        for (int i = 1; i < sorok.size(); i++) {
            modok.add(sorok.get(i).split(ELVALASZTO, -1)[3]);
        }
        System.out.println("6. Fizetési módok száma: " + modok.size() + " " + modok);
    }

    private static void fizetesiModFajtakTombbel(List<String> sorok) {
        String[] modok = new String[sorok.size()];
        int db = 0;
        for (int i = 1; i < sorok.size(); i++) {
            String fm = sorok.get(i).split(ELVALASZTO, -1)[3];
            boolean megvan = false;
            for (int j = 0; j < db; j++) {
                if (modok[j].equals(fm)) {
                    megvan = true;
                    break;
                }
            }
            if (!megvan) {
                modok[db] = fm;
                db++;
            }
        }
        // System.out.println("6. Fizetési módok száma: " + db);
    }

    private static void autokSzama(List<String> sorok) {
        Set<String> rendszamok = new LinkedHashSet<>();
        for (int i = 1; i < sorok.size(); i++) {
            rendszamok.add(sorok.get(i).split(ELVALASZTO, -1)[0]);
        }
        System.out.println("7. Autók száma a rendszerben: " + rendszamok.size());
    }

    private static void autokSzamaTombbel(List<String> sorok) {
        String[] rendszamok = new String[sorok.size()];
        int db = 0;
        for (int i = 1; i < sorok.size(); i++) {
            String rsz = sorok.get(i).split(ELVALASZTO, -1)[0];
            boolean megvan = false;
            for (int j = 0; j < db; j++) {
                if (rendszamok[j].equals(rsz)) {
                    megvan = true;
                    break;
                }
            }
            if (!megvan) {
                rendszamok[db] = rsz;
                db++;
            }
        }
        // System.out.println("7. Autók száma a rendszerben: " + db);
    }

    private static void autoFuvarok(List<String> sorok) {
        Map<String, Integer> autok = new LinkedHashMap<>();
        for (int i = 1; i < sorok.size(); i++) {
            String rsz = sorok.get(i).split(ELVALASZTO, -1)[0];
            autok.merge(rsz, 1, Integer::sum);
        }
        System.out.println("8. Autónként teljesített fuvarok:");
        for (Map.Entry<String, Integer> e : autok.entrySet()) {
            System.out.println("   " + e.getKey() + ": " + e.getValue() + " fuvar");
        }
    }
}
