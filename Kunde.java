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

    public Kunde (){
        this.adresse = adresse;
        this.nachname = nachname;
        this.vorname = vorname;
    }

}
