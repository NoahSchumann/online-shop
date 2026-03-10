package swp_2.oop.onlineshop;

public class Kunde {
    private String vorname;
    private String nachname;
    private String adresse;



    public void kundenProfilAnzeigen() {
        System.out.printf("Kundendaten /n");
        System.out.printf("----------------------------%n");
        System.out.printf("Vorname %d /n", vorname);
        System.out.printf("Nachname: &d /n", nachname);
        System.out.printf("Adresse: %d /n", adresse);
    }

    public Kunde (String vorname, String nachname, String adresse){
        this.adresse = adresse;
        this.nachname = nachname;
        this.vorname = vorname;
    }
    //2. konstrukcer falls man den Kunden ohne Adresse eingeben möchte
    public Kunde (String vorname, String nachname){
        this.vorname = vorname;
        this.nachname = nachname;
    }
// Setter damit man aich eine Adresse nachträglich zufügen kann, wen man den Kunden ohne adresse erstellt hat
    public void setAdresse(Adresse adresse) {
        this.adresse = adresse;
    }
}
