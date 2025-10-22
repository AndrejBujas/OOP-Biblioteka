package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import projekat_kt2_sv_44_2024.Managers.ClanManager;
import projekat_kt2_sv_44_2024.Managers.CenovnikManager;
import projekat_kt2_sv_44_2024.Managers.UslugaManager;
import projekat_kt2_sv_44_2024.Entiteti.Clan;
import projekat_kt2_sv_44_2024.Entiteti.Clanarina;

public class ClanManagerTest {
    
    private ClanManager cm;
    private CenovnikManager cvm;
    private UslugaManager um;
    private String testFile = "test_clanovi.txt";
    private String testCenovnikFile = "test_cenovnik.txt";
    private String testStavkeFile = "test_stavke.txt";
    private String testUslugaFile = "test_usluge.txt";
    
    @Before
    public void setUp() {
        // Kreiranje test managera
        cm = new ClanManager(testFile);
        um = new UslugaManager(testUslugaFile);
        cvm = new CenovnikManager(testCenovnikFile, testStavkeFile, um);
        
        // Dodavanje test usluga
        um.dodajUslugu("CLAN_MES", "Clanarina Mesec", 
            projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.CLANARINA, 
            projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.MESEC);
        um.dodajUslugu("CLAN_GOD", "Clanarina Godina", 
            projekat_kt2_sv_44_2024.Entiteti.Usluga.KategorijaUsluge.CLANARINA, 
            projekat_kt2_sv_44_2024.Entiteti.Usluga.JedinicaMere.GODINA);
        
        // Kreiranje test cenovnika
        cvm.dodajCenovnik("Test Cenovnik", "01-01-2025", "31-12-2025");
        cvm.dodajStavku("Test Cenovnik", "CLAN_MES", 2000, 0, 0);
        cvm.dodajStavku("Test Cenovnik", "CLAN_GOD", 18000, 0, 0);
    }
    
    @After
    public void tearDown() {
        // Brisanje test fajlova nakon testiranja
        new File(testFile).delete();
        new File(testCenovnikFile).delete();
        new File(testStavkeFile).delete();
        new File(testUslugaFile).delete();
    }
    
    @Test
    public void testDodajClana() {
        cm.dodajClana("Marko", "Markovic", "M", "01-01-2000", 
                     "marko@test.com", "pass123", "Adresa 1", 
                     "STUDENT", Clanarina.TipClanarine.MESECNA, "0601234567");
        
        assertEquals(1, cm.getClanovi().size());
        assertNotNull(cm.nadjiClana("marko@test.com"));
    }
    
    @Test
    public void testNadjiClana() {
        cm.dodajClana("Ana", "Anic", "Z", "15-05-1995", 
                     "ana@test.com", "ana123", "Adresa 2", 
                     "UCENIK", Clanarina.TipClanarine.GODISNJA, "0602345678");
        
        Clan clan = cm.nadjiClana("ana@test.com");
        
        assertNotNull(clan);
        assertEquals("Ana", clan.getIme());
        assertEquals("Anic", clan.getPrezime());
        assertEquals("UCENIK", clan.getKategorija());
    }
    
    @Test
    public void testNadjiNepostojecegClana() {
        Clan clan = cm.nadjiClana("nepostoji@test.com");
        assertNull(clan);
    }
    
    @Test
    public void testObrisiClana() {
        cm.dodajClana("Petar", "Petrovic", "M", "20-10-1988", 
                     "petar@test.com", "petar123", "Adresa 3", 
                     "PENZIONER", Clanarina.TipClanarine.MESECNA, "0603456789");
        
        assertEquals(1, cm.getClanovi().size());
        
        cm.obrisiClana("petar@test.com");
        
        assertEquals(0, cm.getClanovi().size());
        assertNull(cm.nadjiClana("petar@test.com"));
    }
    
    @Test
    public void testIzmeniClana() {
        cm.dodajClana("Jovan", "Jovanovic", "M", "10-03-2005", 
                     "jovan@test.com", "jovan123", "Adresa 4", 
                     "DETE", Clanarina.TipClanarine.MESECNA, "0604567890");
        
        cm.izmeniClana("Jovan", "Jovanovic", "M", "10-03-2005", 
                      "jovan@test.com", "novaLozinka", "Nova Adresa", 
                      "UCENIK", Clanarina.TipClanarine.GODISNJA, "0605678901");
        
        Clan clan = cm.nadjiClana("jovan@test.com");
        
        assertEquals("novaLozinka", clan.getLozinka());
        assertEquals("Nova Adresa", clan.getAdresa());
        assertEquals("UCENIK", clan.getKategorija());
        assertEquals(Clanarina.TipClanarine.GODISNJA, clan.getTipClanarine());
    }
    
    @Test
    public void testMozeRezervirati_VazecaClanarina() {
        cm.dodajClana("Milan", "Milic", "M", "05-07-1992", 
                     "milan@test.com", "milan123", "Adresa 5", 
                     "STUDENT", Clanarina.TipClanarine.MESECNA, "0606789012");
        
        assertTrue(cm.mozeRezervirati("milan@test.com"));
    }
    
    @Test
    public void testProduziClanarinu() {
        cm.dodajClana("Sara", "Saric", "Z", "12-12-1998", 
                     "sara@test.com", "sara123", "Adresa 6", 
                     "STUDENT", Clanarina.TipClanarine.MESECNA, "0607890123");
        
        Clan clan = cm.nadjiClana("sara@test.com");
        java.time.LocalDate stariIstek = clan.getClanarina().getDatumIsteka();
        
        System.out.println("Stari istek: " + stariIstek);
        System.out.println("Može produžiti: " + clan.mozeProduziti());
        System.out.println("Važeći cenovnik: " + (cvm.getVazeciCenovnik() != null));
        
        boolean rezultat = cm.produziClanarinu("sara@test.com", cvm);
        System.out.println("Rezultat produžavanja: " + rezultat);
        
        assertTrue(rezultat);
        
        java.time.LocalDate noviIstek = clan.getClanarina().getDatumIsteka();
        System.out.println("Novi istek: " + noviIstek);
        boolean rez =noviIstek.isAfter(stariIstek);
        System.out.println("Rezultat novog produžavanja: " + rez);
        assertTrue(rez);
    }
    
    @Test
    public void testProduziClanarinu_ViseDostKasnjenja() {
        cm.dodajClana("Nikola", "Nikolic", "M", "18-09-1990", 
                     "nikola@test.com", "nikola123", "Adresa 7", 
                     "PENZIONER", Clanarina.TipClanarine.GODISNJA, "0608901234");
        
        Clan clan = cm.nadjiClana("nikola@test.com");
        clan.setBrojKasnjenja(6); // Vise od 5
        
        assertFalse(cm.produziClanarinu("nikola@test.com", cvm));
    }
    
    @Test
    public void testDodajKasnjenje() {
        cm.dodajClana("Jelena", "Jelic", "Z", "25-04-1997", 
                     "jelena@test.com", "jelena123", "Adresa 8", 
                     "UCENIK", Clanarina.TipClanarine.MESECNA, "0609012345");
        
        Clan clan = cm.nadjiClana("jelena@test.com");
        assertEquals(0, clan.getBrojKasnjenja());
        
        cm.dodajKasnjenje("jelena@test.com");
        assertEquals(1, clan.getBrojKasnjenja());
        
        cm.dodajKasnjenje("jelena@test.com");
        assertEquals(2, clan.getBrojKasnjenja());
    }
    
    @Test
    public void testUkupanBrojClanova() {
        assertEquals(0, cm.ukupanBrojClanova());
        
        cm.dodajClana("Test1", "Test1", "M", "01-01-2000", 
                     "test1@test.com", "pass", "Adr", "STUDENT", 
                     Clanarina.TipClanarine.MESECNA, "060111");
        assertEquals(1, cm.ukupanBrojClanova());
        
        cm.dodajClana("Test2", "Test2", "Z", "02-02-2000", 
                     "test2@test.com", "pass", "Adr", "UCENIK", 
                     Clanarina.TipClanarine.GODISNJA, "060222");
        assertEquals(2, cm.ukupanBrojClanova());
    }
    
    @Test
    public void testBrojClanovaPoKategoriji() {
        cm.dodajClana("Student1", "S1", "M", "01-01-2000", 
                     "s1@test.com", "p", "A", "STUDENT", 
                     Clanarina.TipClanarine.MESECNA, "060111");
        cm.dodajClana("Student2", "S2", "Z", "02-02-2000", 
                     "s2@test.com", "p", "A", "STUDENT", 
                     Clanarina.TipClanarine.GODISNJA, "060222");
        cm.dodajClana("Ucenik1", "U1", "M", "03-03-2000", 
                     "u1@test.com", "p", "A", "UCENIK", 
                     Clanarina.TipClanarine.MESECNA, "060333");
        
        assertEquals(2, cm.brojClanovaPoKategoriji("STUDENT"));
        assertEquals(1, cm.brojClanovaPoKategoriji("UCENIK"));
        assertEquals(0, cm.brojClanovaPoKategoriji("DETE"));
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        cm.dodajClana("Save", "Test", "M", "01-01-2000", 
                     "save@test.com", "pass", "Adr", "STUDENT", 
                     Clanarina.TipClanarine.MESECNA, "060999");
        
        cm.sacuvaj();
        
        ClanManager cm2 = new ClanManager(testFile);
        cm2.ucitaj();
        
        assertEquals(1, cm2.getClanovi().size());
        assertNotNull(cm2.nadjiClana("save@test.com"));
        
        Clan clan = cm2.nadjiClana("save@test.com");
        assertEquals("Save", clan.getIme());
        assertEquals("Test", clan.getPrezime());
        assertEquals("STUDENT", clan.getKategorija());
    }
}