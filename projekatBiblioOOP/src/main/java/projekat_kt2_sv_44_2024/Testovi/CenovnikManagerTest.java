package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import projekat_kt2_sv_44_2024.Managers.CenovnikManager;
import projekat_kt2_sv_44_2024.Managers.UslugaManager;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class CenovnikManagerTest {
    
    private CenovnikManager cvm;
    private UslugaManager um;
    private String testFileCenovnik = "test_cenovnik.txt";
    private String testFileStavke = "test_stavke.txt";
    private String testFileUsluga = "test_usluge.txt";
    
    @Before
    public void setUp() {
        um = new UslugaManager(testFileUsluga);
        cvm = new CenovnikManager(testFileCenovnik, testFileStavke, um);
        
        // Dodaj test usluge
        um.dodajUslugu("CLAN_MES", "Clanarina Mesec", 
            Usluga.KategorijaUsluge.CLANARINA, Usluga.JedinicaMere.MESEC);
        um.dodajUslugu("CLAN_GOD", "Clanarina Godina", 
            Usluga.KategorijaUsluge.CLANARINA, Usluga.JedinicaMere.GODINA);
        um.dodajUslugu("PRI_PREUZ", "Prioritetno Preuzimanje", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, Usluga.JedinicaMere.KOMAD);
    }
    
    @After
    public void tearDown() {
        new File(testFileCenovnik).delete();
        new File(testFileStavke).delete();
        new File(testFileUsluga).delete();
    }
    
    @Test
    public void testDodajCenovnik() {
        cvm.dodajCenovnik("Cenovnik 2025", "01-01-2025", "31-12-2025");
        
        assertEquals(1, cvm.getCenovnici().size());
        assertNotNull(cvm.pronadjiCenovnik("Cenovnik 2025"));
    }
    
    @Test
    public void testPronadjiCenovnik() {
        cvm.dodajCenovnik("Test Cenovnik", "01-01-2025", "30-06-2025");
        
        Cenovnik cenovnik = cvm.pronadjiCenovnik("Test Cenovnik");
        
        assertNotNull(cenovnik);
        assertEquals("Test Cenovnik", cenovnik.getNaziv());
    }
    
    @Test
    public void testObrisiCenovnik() {
        cvm.dodajCenovnik("Za Brisanje", "01-01-2025", "31-12-2025");
        assertEquals(1, cvm.getCenovnici().size());
        
        cvm.obrisiCenovnik("Za Brisanje");
        assertEquals(0, cvm.getCenovnici().size());
    }
    
    @Test
    public void testDodajStavku() {
        cvm.dodajCenovnik("Test", "01-01-2025", "31-12-2025");
        cvm.dodajStavku("Test", "CLAN_MES", 2000, 0, 0);
        
        Cenovnik cenovnik = cvm.pronadjiCenovnik("Test");
        assertEquals(1, cenovnik.getStavke().size());
        
        StavkaCenovnika stavka = cenovnik.pronadjiStavku("CLAN_MES");
        assertNotNull(stavka);
        assertEquals(2000.0, stavka.getOsnovnaCena(), 0.01);
    }
    
    @Test
    public void testGetVazeciCenovnik() {
        cvm.dodajCenovnik("Vazeci", "01-01-2025", "31-12-2025");
        cvm.dodajCenovnik("Stari", "01-01-2024", "31-12-2024");
        
        Cenovnik vazeci = cvm.getVazeciCenovnik();
        
        assertNotNull(vazeci);
        assertEquals("Vazeci", vazeci.getNaziv());
    }
    
    @Test
    public void testGetCenaUsluge() {
        cvm.dodajCenovnik("Test", "01-01-2025", "31-12-2025");
        cvm.dodajStavku("Test", "CLAN_MES", 2000, 10, 5);
        
        // Cena = (2000 - 10%) * (1 + 5%) = 1800 * 1.05 = 1890
        double cena = cvm.getCenaUsluge("CLAN_MES");
        assertEquals(1890.0, cena, 0.01);
    }
    
    @Test
    public void testGetCenaClanarine() {
        cvm.dodajCenovnik("Test", "01-01-2025", "31-12-2025");
        cvm.dodajStavku("Test", "CLAN_MES", 2000, 0, 0);
        cvm.dodajStavku("Test", "CLAN_GOD", 18000, 0, 0);
        
        // Mesecna bez popusta
        int cenaMes = cvm.getCenaClanarine(Clanarina.TipClanarine.MESECNA, "");
        assertEquals(2000, cenaMes);
        
        // Godisnja bez popusta
        int cenaGod = cvm.getCenaClanarine(Clanarina.TipClanarine.GODISNJA, "");
        assertEquals(18000, cenaGod);
        
        // Mesecna sa popustom za studente (15%)
        int cenaMesStudent = cvm.getCenaClanarine(Clanarina.TipClanarine.MESECNA, "STUDENT");
        assertEquals(1700, cenaMesStudent); // 2000 - 15% = 1700
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        cvm.dodajCenovnik("Save Test", "01-01-2025", "31-12-2025");
        cvm.dodajStavku("Save Test", "CLAN_MES", 2000, 0, 0);
        cvm.dodajStavku("Save Test", "PRI_PREUZ", 500, 0, 0);
        
        cvm.sacuvaj();
        um.sacuvaj();
        
        UslugaManager um2 = new UslugaManager(testFileUsluga);
        um2.ucitaj();
        
        CenovnikManager cvm2 = new CenovnikManager(testFileCenovnik, testFileStavke, um2);
        cvm2.ucitaj();
        
        assertEquals(1, cvm2.getCenovnici().size());
        
        Cenovnik cenovnik = cvm2.pronadjiCenovnik("Save Test");
        assertNotNull(cenovnik);
        assertEquals(2, cenovnik.getStavke().size());
    }
}