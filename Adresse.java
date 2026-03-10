package swp_2.oop.onlineshop;

public class Adresse {
    private String hausnummer;
    private String plz;
    private String stadt;
    private String strasse;

    public Adresse(String plz,String stadt, String strasse, String hausnummer) {
        this.plz = plz;
        this.hausnummer = hausnummer;
        this.stadt = stadt;
        this.strasse = strasse;

    }

    public String getVollständigeAdresse() {
        return hausnummer + strasse + plz +stadt;
    }

}
