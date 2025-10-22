package projekat_kt2_sv_44_2024;
import java.time.LocalDate;
import java.util.ArrayList;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;
import javax.swing.*;
import projekat_kt2_sv_44_2024.GUI.LoginForma;

public class Main {

	public static void main(String[] args) {
		
        
        String dataDir = "C:\\\\Users\\\\andre\\\\eclipse-workspace\\\\projekatai\\\\";
        
        AdministratorManager am = new AdministratorManager(dataDir + "administratori.txt");
        BibliotekarManager bm = new BibliotekarManager(dataDir + "bibliotekari.txt");
        ClanManager cm = new ClanManager(dataDir + "clanovi.txt");
        KnjigaManager km = new KnjigaManager(dataDir + "knjige.txt");
        
        
        UslugaManager um = new UslugaManager(dataDir + "usluge.txt");
        um.ucitaj();
        
      
        
        
        
        
       
        CenovnikManager cvm = new CenovnikManager(
            dataDir + "cenovnik.txt", 
            dataDir + "stavke_cenovnika.txt",
            um
        );
        
        RezervacijaManager rm = new RezervacijaManager(dataDir + "rezervacije.txt");
        ClanskaKartaManager ckm = new ClanskaKartaManager(dataDir + "clanske_karte.txt");
        
  
        System.out.println("Ucitavanje podataka");
        am.ucitaj();
        bm.ucitaj();
        cm.ucitaj();
        km.ucitaj();
        cvm.ucitaj();
        rm.ucitaj();
        ckm.ucitaj();
       // dum.ucitaj();
        
       
        if (am.getAdministratori().isEmpty()) {
            System.out.println("Kreiranje test podataka");
            kreirajTestPodatke(am, bm, cm, km,um, cvm, rm, ckm);
        }
        
//        if (cvm.getVazeciCenovnik() == null) {
//            System.out.println("UPOZORENJE: Nema važećeg cenovnika! Kreiram novi...");
//            kreirajCenovnik(um, cvm);
//        }
        System.out.println("\n=== PROVERA CENOVNIKA ===");
        Cenovnik cen = cvm.getVazeciCenovnik();
        if (cen != null) {
            System.out.println("Mesečna članarina: " + cen.getClanarinaMesec() + " RSD");
            System.out.println("Godišnja članarina: " + cen.getClanarinaGod() + " RSD");
            System.out.println("Prioritetno preuzimanje: " + cen.getPrioritetnoPreuzimanje() + " RSD");
            System.out.println("Prioritetno vraćanje: " + cen.getPrioritetnoVracanje() + " RSD");
            System.out.println("Produženo zadržavanje: " + cen.getProduzenoZadrzavanje() + " RSD/dan");
            System.out.println("Kazna: " + cen.getKaznaPoDanu() + " RSD/dan");
        } else {
            System.out.println("GREŠKA: Cenovnik nije kreiran!");
        }
   
        rm.odbijIstekleRezervacije();
        
  
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            LoginForma loginForma = new LoginForma(am, bm, cm, km, rm, cvm, ckm, um);
            loginForma.setVisible(true);
        });
    }
    
    private static void kreirajTestPodatke(AdministratorManager am, BibliotekarManager bm,
                                          ClanManager cm, KnjigaManager km,UslugaManager um, CenovnikManager cvm,
                                          RezervacijaManager rm, ClanskaKartaManager ckm
                                         ) {
    	
    	um.dodajUslugu("CLAN_MES", "ClanarinaMesec", projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.CLANARINA, projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.MESEC);
        um.dodajUslugu("CLAN_GOD", "ClanarinaGodina", projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.CLANARINA, projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.GODINA);
        um.dodajUslugu("PRI_PREUZ", "PrioritetnoPreuzimanje", projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.DODATNA_USLUGA, projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.KOMAD);
        um.dodajUslugu("PRI_VRAC", "PrioritetnoVracanje", projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.DODATNA_USLUGA, projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.KOMAD);
        um.dodajUslugu("PROD_ZAD", "ProduzenoZadrzavanje", projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.DODATNA_USLUGA, projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.DAN);
        um.dodajUslugu("KAZNA_DAN", "KaznaDan", projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.KAZNA, projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.DAN);
        // Administrator
        am.dodajAdministratora("Petar", "Petrović", "M", "01-01-1980", "admin", "admin123",
                              "Bulevar Kralja Aleksandra 73", "MASTER", 10, 60000, "0641234567");
        
        // Bibliotekari
        bm.dodajBibliotekara("Marko", "Marković", "M", "15-03-1985", "bibliotekar1", 
                            "biblio123", "Kralja Petra 15", "VSS", 5, 45000, "0642345678");
        bm.dodajBibliotekara("Ana", "Anić", "Z", "22-07-1990", "bibliotekar2",
                            "biblio456", "Maksima Gorkog 5", "BACHELOR", 3, 50000, "0643456789");
        bm.dodajBibliotekara("Jelena", "Jovanović", "Z", "10-11-1988", "bibliotekar3",
                            "biblio789", "Cara Dušana 20", "VSS", 4, 47000, "0644567890");
        
        // clanovi
        cm.dodajClana("Milan", "Nikolić", "M", "05-05-2000", "milan@email.com", "milan123","Studentska 2", "STUDENT", projekat_kt2_sv_44_2024.Entiteti.Clanarina.TipClanarine.MESECNA, "0651234567");
        cm.dodajClana("Jovana", "Jović", "Z", "12-08-1995", "jovana@email.com", "jovana123",
                     "Kneza Miloša 10", "UCENIK",
                     projekat_kt2_sv_44_2024.Entiteti.Clanarina.TipClanarine.GODISNJA, "0652345678");
        cm.dodajClana("Stefan", "Stefanović", "M", "20-12-1975", "stefan@email.com", "stefan123",
                     "Vojvode Stepe 8", "PENZIONER",
                     projekat_kt2_sv_44_2024.Entiteti.Clanarina.TipClanarine.MESECNA, "0653456789");
        cm.dodajClana("Marija", "Matić", "Z", "18-04-2010", "marija@email.com", "marija123",
                     "Bulevar Oslobođenja 50", "DETE",
                     projekat_kt2_sv_44_2024.Entiteti.Clanarina.TipClanarine.MESECNA, "0654567890");
        
        // clanske karte
        ckm.dodajClanskuKartu(1001, "milan@email.com");
        ckm.dodajClanskuKartu(1002, "jovana@email.com");
        ckm.dodajClanskuKartu(1003, "stefan@email.com");
        ckm.dodajClanskuKartu(1004, "marija@email.com");
        
        // Knjige
        km.dodajKnjigu(1001, "Ana Karenjina", "Lav Tolstoj",
                      new projekat_kt2_sv_44_2024.Entiteti.Zanr("Roman"), 
                      projekat_kt2_sv_44_2024.Entiteti.Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1002, "Zločin i Kazna", "Fjodor Dostojevski",new projekat_kt2_sv_44_2024.Entiteti.Zanr("Klasika"),
                      projekat_kt2_sv_44_2024.Entiteti.Knjiga.StatusKnjige.DOSTUPNA
                      );
        km.dodajKnjigu(1003, "1984", "Džordž Orvel",
                      new projekat_kt2_sv_44_2024.Entiteti.Zanr("Distopija"),
                      projekat_kt2_sv_44_2024.Entiteti.Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1004, "Gospodar Prstenova", "J.R.R. Tolkin",
                      new projekat_kt2_sv_44_2024.Entiteti.Zanr("Fantazija"),
                      projekat_kt2_sv_44_2024.Entiteti.Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1005, "Harry Potter i Kamen Mudrosti", "J.K. Rowling",
                      new projekat_kt2_sv_44_2024.Entiteti.Zanr("Fantazija"),
                      projekat_kt2_sv_44_2024.Entiteti.Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1006, "Na Drini Ćuprija", "Ivo Andrić",
                      new projekat_kt2_sv_44_2024.Entiteti.Zanr("Istorijski Roman"),
                      projekat_kt2_sv_44_2024.Entiteti.Knjiga.StatusKnjige.DOSTUPNA);
        
        // Cenovnik
        cvm.dodajCenovnik("Cenovnik 2025", "01-01-2025", "31-12-2025");
        cvm.dodajStavku("Cenovnik 2025", "CLAN_MES", 2000, 0, 0);
        cvm.dodajStavku("Cenovnik 2025", "CLAN_GOD", 18000, 0, 0);
        cvm.dodajStavku("Cenovnik 2025", "PRI_PREUZ", 500, 0, 0);
        cvm.dodajStavku("Cenovnik 2025", "PRI_VRAC", 500, 0, 0);
        cvm.dodajStavku("Cenovnik 2025", "PROD_ZAD", 200, 0, 0);
        cvm.dodajStavku("Cenovnik 2025", "KAZNA_DAN", 100, 0, 0);
        
        // cuvanje podataka
        am.sacuvaj();
        bm.sacuvaj();
        cm.sacuvaj();
        km.sacuvaj();
        um.sacuvaj();
        cvm.sacuvaj();
        rm.sacuvaj();
        ckm.sacuvaj();
       // dum.sacuvaj();
        
        System.out.println("Test podaci kreirani!");
        System.out.println("\nTest nalozi:");
        System.out.println("Administrator: admin / admin123");
        System.out.println("Bibliotekar: bibliotekar1 / biblio123");
        System.out.println("Član: milan@email.com / milan123");
	}

}
