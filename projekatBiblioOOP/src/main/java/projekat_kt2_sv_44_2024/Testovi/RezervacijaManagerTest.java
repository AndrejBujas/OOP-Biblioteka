package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class RezervacijaManagerTest {
    
    private RezervacijaManager rm;
    private KnjigaManager km;
    private ClanManager cm;
    private CenovnikManager cvm;
    private UslugaManager um;
    private String testFileRez = "test_rezervacije.txt";
    private String testFileKnjiga = "test_knjige_rez.txt";
    private String testFileClan = "test_clanovi_rez.txt";
    private String testFileCenovnik = "test_cenovnik_rez.txt";
    private String testFileStavke = "test_stavke_rez.txt";
    private String testFileUsluga = "test_usluga_rez.txt";
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    @Before
    public void setUp() {
        rm = new RezervacijaManager(testFileRez);
        km = new KnjigaManager(testFileKnjiga);
        cm = new ClanManager(testFileClan);
        um = new UslugaManager(testFileUsluga);
        cvm = new CenovnikManager(testFileCenovnik, testFileStavke, um);
        
        // Setup test data
        um.dodajUslugu("PRI_PREUZ", "Prioritetno Preuzimanje", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, Usluga.JedinicaMere.KOMAD);
        um.dodajUslugu("PRI_VRAC", "Prioritetno Vracanje", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, Usluga.JedinicaMere.KOMAD);
        um.dodajUslugu("PROD_ZAD", "Produzeno Zadrzavanje", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, Usluga.JedinicaMere.DAN);
        um.dodajUslugu("KAZNA_DAN", "Kazna Dan", 
            Usluga.KategorijaUsluge.KAZNA, Usluga.JedinicaMere.DAN);
        
        cvm.dodajCenovnik("Test Cenovnik", "01-01-2025", "31-12-2025");
        cvm.dodajStavku("Test Cenovnik", "PRI_PREUZ", 500, 0, 0);
        cvm.dodajStavku("Test Cenovnik", "PRI_VRAC", 500, 0, 0);
        cvm.dodajStavku("Test Cenovnik", "PROD_ZAD", 200, 0, 0);
        cvm.dodajStavku("Test Cenovnik", "KAZNA_DAN", 100, 0, 0);
        
        km.dodajKnjigu(1001, "Test Knjiga", "Test Autor", 
                      new Zanr("Test"), Knjiga.StatusKnjige.DOSTUPNA);
        
        cm.dodajClana("Test", "Clan", "M", "01-01-2000", "test@test.com", 
                     "pass", "Adr", "STUDENT", Clanarina.TipClanarine.MESECNA, "060111");
    }
    
    @After
    public void tearDown() {
        new File(testFileRez).delete();
        new File(testFileKnjiga).delete();
        new File(testFileClan).delete();
        new File(testFileCenovnik).delete();
        new File(testFileStavke).delete();
        new File(testFileUsluga).delete();
    }
    
    @Test
    public void testDodajRezervaciju() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        rm.dodajRezervaciju("R1", 1001, "test@test.com", "NA_CEKANJU", 
                           sutra.format(formatter), false, false, 0);
        
        assertEquals(1, rm.getRezervacije().size());
        assertNotNull(rm.nadjiRezervaciju("R1"));
    }
    
    @Test
    public void testNadjiRezervaciju() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        rm.dodajRezervaciju("R2", 1001, "test@test.com", "NA_CEKANJU", 
                           sutra.format(formatter), false, false, 0);
        
        Rezervacija rez = rm.nadjiRezervaciju("R2");
        
        assertNotNull(rez);
        assertEquals("R2", rez.getId());
        assertEquals(1001, rez.getKnjigaId());
        assertEquals("test@test.com", rez.getClan());
        assertEquals(Rezervacija.StatusRezervacije.NA_CEKANJU, rez.getStatus());
    }
    
    @Test
    public void testObrisiRezervaciju() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        rm.dodajRezervaciju("R3", 1001, "test@test.com", "NA_CEKANJU", 
                           sutra.format(formatter), false, false, 0);
        
        assertEquals(1, rm.getRezervacije().size());
        
        rm.obrisiRezervaciju("R3");
        
        assertEquals(0, rm.getRezervacije().size());
        assertNull(rm.nadjiRezervaciju("R3"));
    }
    
    @Test
    public void testPotvrdiRezervaciju() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        Rezervacija rez = rm.dodajRezervaciju("R4", 1001, "test@test.com", "NA_CEKANJU", 
                                               sutra.format(formatter), false, false, 0);
        
        boolean uspeh = rm.potvrdiRezervaciju("R4", km, cvm);
        
        assertTrue(uspeh);
        assertEquals(Rezervacija.StatusRezervacije.POTVRDJENA, rez.getStatus());
    }
    
    @Test
    public void testOdbijRezervaciju() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        Rezervacija rez = rm.dodajRezervaciju("R5", 1001, "test@test.com", "NA_CEKANJU", 
                                               sutra.format(formatter), false, false, 0);
        
        rm.odbijRezervaciju("R5");
        
        assertEquals(Rezervacija.StatusRezervacije.ODBIJENA, rez.getStatus());
    }
    
    @Test
    public void testOtkaziRezervaciju() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        Rezervacija rez = rm.dodajRezervaciju("R6", 1001, "test@test.com", "POTVRDJENA", 
                                               sutra.format(formatter), false, false, 0);
        
        boolean uspeh = rm.otkaziRezervaciju("R6", cm);
        
        assertTrue(uspeh);
        assertEquals(Rezervacija.StatusRezervacije.OTKAZANA, rez.getStatus());
        
        // Proveri da je postavljena zabrana
        Clan clan = cm.nadjiClana("test@test.com");
        assertNotNull(clan.getDatumOtkazivanja());
    }
    
    @Test
    public void testDodajDodatneUsluge() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        Rezervacija rez = rm.dodajRezervaciju("R7", 1001, "test@test.com", "POTVRDJENA", 
                                               sutra.format(formatter), false, false, 0);
        
        rm.dodajDodatneUsluge("R7", true, true, 3, cvm);
        
        assertTrue(rez.getPrioritetnoPreuzimanje());
        assertTrue(rez.getPrioritetnoVracanje());
        assertEquals(3, rez.getProduzenoZadrzavanje());
        
        // Proveri cenu: 500 (pri_preuz) + 500 (pri_vrac) + 3*200 (prod_zad) = 1600
        assertEquals(1600.0, rez.getCenaUsluga(), 0.01);
    }
    
    @Test
    public void testVratiKnjiguBezKasnjenja() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        Rezervacija rez = rm.dodajRezervaciju("R8", 1001, "test@test.com", "POTVRDJENA", 
                                               sutra.format(formatter), false, false, 0);
        
        double kazna = rm.vratiKnjigu(rez, cvm);
        
        assertEquals(0.0, kazna, 0.01);
        assertEquals(0.0, rez.getKazna(), 0.01);
    }
    
    @Test
    public void testRezervacijeClana() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        rm.dodajRezervaciju("R9", 1001, "test@test.com", "POTVRDJENA", 
                           sutra.format(formatter), false, false, 0);
        rm.dodajRezervaciju("R10", 1001, "test@test.com", "NA_CEKANJU", 
                           sutra.format(formatter), false, false, 0);
        rm.dodajRezervaciju("R11", 1001, "drugi@test.com", "POTVRDJENA", 
                           sutra.format(formatter), false, false, 0);
        
        ArrayList<Rezervacija> rezervacije = rm.rezervacijeClana("test@test.com");
        
        assertEquals(2, rezervacije.size());
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        LocalDate sutra = LocalDate.now().plusDays(1);
        rm.dodajRezervaciju("R12", 1001, "test@test.com", "POTVRDJENA", 
                           sutra.format(formatter), true, false, 2);
        
        rm.sacuvaj();
        
        RezervacijaManager rm2 = new RezervacijaManager(testFileRez);
        rm2.ucitaj();
        
        assertEquals(1, rm2.getRezervacije().size());
        
        Rezervacija rez = rm2.nadjiRezervaciju("R12");
        assertNotNull(rez);
        assertEquals(1001, rez.getKnjigaId());
        assertTrue(rez.getPrioritetnoPreuzimanje());
        assertEquals(2, rez.getProduzenoZadrzavanje());
    }
}