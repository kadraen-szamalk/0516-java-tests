public class Fuvar {
    private String rsz;
    private int ido;
    private double osszeg;
    private String fm;

    public Fuvar(String rsz, int ido, double osszeg, String fm) {
        this.rsz = rsz;
        this.ido = ido;
        this.osszeg = osszeg;
        this.fm = fm;
    }

    public String getRendszam() {
        return rsz;
    }

    public int getIdo() {
        return ido;
    }

    public double getOsszeg() {
        return osszeg;
    }

    public String getFizetesmod() {
        return fm;
    }
}
