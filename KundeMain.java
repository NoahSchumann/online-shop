package swp_2.oop.onlineshop;

import swp_2.oop.onlineshop_.Kunde;

public class KundeMain {
    public static void main(String[] args) {
        Adresse a1 = new Adresse("6020","Innsbruck","Mühle","6a");
        Adresse a2 = new Adresse("6108","Scharnitz","Auweg","200");


        swp_2.oop.onlineshop_.Kunde kunde1 = new swp_2.oop.onlineshop_.Kunde("noah", "schumann", "a1");
        swp_2.oop.onlineshop_.Kunde kunde2 = new Kunde("Felix","Huber", "a2");

    }

}
