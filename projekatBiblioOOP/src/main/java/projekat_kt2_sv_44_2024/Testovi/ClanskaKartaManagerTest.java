package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import projekat_kt2_sv_44_2024.Managers.ClanskaKartaManager;
import projekat_kt2_sv_44_2024.Entiteti.ClanskaKarta;

public class ClanskaKartaManagerTest {
    
    private ClanskaKartaManager ckm;
    private String testFile = "test_clanske_karte.txt";
    
    @Before
    public void setUp() {
        ckm = new ClanskaKartaManager(testFile);
    }
    
    @After
    public void tearDown() {
        new File(testFile).delete();
    }
    
    @Test
    public void testDodajClanskuKartu() {
        ckm.dodajClanskuKartu(1001, "test@test.com");
        
        assertEquals(1, ckm.getClanskeKarte().size());
        assertNotNull(ckm.nadjiClanskuKartu(1001));
    }
    
    @Test
    public void testNadjiClanskuKartu() {
        ckm.dodajClanskuKartu(1002, "korisnik@test.com");
        
        ClanskaKarta karta = ckm.nadjiClanskuKartu(1002);
        
        assertNotNull(karta);
        assertEquals(1002, karta.getId());
        assertEquals("korisnik@test.com", karta.getKorisnickoIme());
    }
    
    @Test
    public void testNadjiNepostojecuKartu() {
        ClanskaKarta karta = ckm.nadjiClanskuKartu(9999);
        assertNull(karta);
    }
        
        
    @Test
    public void testNadjiClanskuKartuPoKorisniku() {
        ckm.dodajClanskuKartu(1003, "user1@test.com");
        ckm.dodajClanskuKartu(1004, "user2@test.com");
        
        ClanskaKarta karta = ckm.nadjiClanskuKartuPoKorisniku("user2@test.com");
        
        assertNotNull(karta);
        assertEquals(1004, karta.getId());
    }
    
    @Test
    public void testObrisiClanskuKartu() {
        ckm.dodajClanskuKartu(1005, "delete@test.com");
        assertEquals(1, ckm.getClanskeKarte().size());
        
        ckm.obrisiClanskuKartu(1005);
        
        assertEquals(0, ckm.getClanskeKarte().size());
        assertNull(ckm.nadjiClanskuKartu(1005));
    }
    
    @Test
    public void testGenerisiNoviId() {
        ckm.dodajClanskuKartu(1001, "user1@test.com");
        ckm.dodajClanskuKartu(1003, "user2@test.com");
        ckm.dodajClanskuKartu(1002, "user3@test.com");
        
        int noviId = ckm.generisiNoviId();
        
        assertEquals(1004, noviId); // Max je 1003, sledeci je 1004
    }
    
    @Test
    public void testGenerisiNoviIdPraznaLista() {
        int noviId = ckm.generisiNoviId();
        assertEquals(1, noviId);
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        ckm.dodajClanskuKartu(2001, "save1@test.com");
        ckm.dodajClanskuKartu(2002, "save2@test.com");
        
        ckm.sacuvaj();
        
        ClanskaKartaManager ckm2 = new ClanskaKartaManager(testFile);
        ckm2.ucitaj();
        
        assertEquals(2, ckm2.getClanskeKarte().size());
        assertNotNull(ckm2.nadjiClanskuKartu(2001));
        assertNotNull(ckm2.nadjiClanskuKartu(2002));
        
        ClanskaKarta karta = ckm2.nadjiClanskuKartu(2001);
        assertEquals("save1@test.com", karta.getKorisnickoIme());
    }
}