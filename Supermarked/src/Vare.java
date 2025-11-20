public class Vare {
    private final String varenummer;
    private final String navn;
    private final String prisAendringsDato;
    private final double pris;
    private final double antalEnhed;
    private final String enhed;

    public Vare(String varenummer, String navn, String prisAendringsDato,
                double pris, double antalEnhed, String enhed) {
        this.varenummer = varenummer;
        this.navn = navn;
        this.prisAendringsDato = prisAendringsDato;
        this.pris = pris;
        this.antalEnhed = antalEnhed;
        this.enhed = enhed;
    }

    public String getVarenummer() {
        return varenummer;
    }

    public String getNavn() {
        return navn;
    }

    public String getPrisAendringsDato() {
        return prisAendringsDato;
    }

    public double getPris() {
        return pris;
    }

    public double getAntalEnhed() {
        return antalEnhed;
    }

    public String getEnhed() {
        return enhed;
    }

    @Override
    public String toString() {
        return navn + " (" + varenummer + ") " + pris + " kr";
    }
}

