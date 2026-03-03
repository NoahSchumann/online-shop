package swp_2.oop.onlineshop;

public class Kunde {
    private String vorname;
    private String nachname;
    private String anschrift;



    public void kundenProfilAnzeigen(String vorname, String nachname, String anschrift) {
        System.out.printf("Der Kunde heißt %d %d %d", vorname, nachname, anschrift);
    }

    public Kunde (String vorname,String nachname, String anschrift){
        this.anschrift = anschrift;
        this.nachname = nachname;
        this.vorname = vorname;
    }

}
