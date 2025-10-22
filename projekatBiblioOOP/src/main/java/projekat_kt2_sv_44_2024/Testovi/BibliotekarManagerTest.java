package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import projekat_kt2_sv_44_2024.Managers.BibliotekarManager;
import projekat_kt2_sv_44_2024.Entiteti.Bibliotekar;

public class BibliotekarManagerTest {
    
    private BibliotekarManager bm;
    private String testFile = "test_bibliotekari.txt";
    
    @Before
    public void setUp() {
        bm = new BibliotekarManager(testFile);
    }
    
    @After
    public void tearDown() {
        new File(testFile).delete();
    }
    
    @Test
    public void testDodajBibliotekara() {
        bm.dodajBibliotekara("Marko", "Markovic", "M", "15-03-1985", 
                            "bibliotekar1", "biblio123", "Adresa 1", 
                            "VSS", 5, 45000, "0642345678");
        
        assertEquals(1, bm.getBibliotekari().size());
        assertNotNull(bm.nadjiBibliotekara("bibliotekar1"));
    }
    
    @Test
    public void testNadjiBibliotekara() {
        bm.dodajBibliotekara("Ana", "Anic", "Z", "22-07-1990", 
                            "bibliotekar2", "ana456", "Adresa 2", 
                            "BACHELOR", 3, 50000, "0643456789");
        
        Bibliotekar bibl = bm.nadjiBibliotekara("bibliotekar2");
        
        assertNotNull(bibl);
        assertEquals("Ana", bibl.getIme());
        assertEquals("Anic", bibl.getPrezime());
        assertEquals("BACHELOR", bibl.getNivoStrucneSpreme());
        assertEquals(3, bibl.getGodStaza());
    }
    
    @Test
    public void testNadjiNepostojecegBibliotekara() {
        Bibliotekar bibl = bm.nadjiBibliotekara("nepostoji");
        assertNull(bibl);
    }
    
    @Test
    public void testObrisiBibliotekara() {
        bm.dodajBibliotekara("Petar", "Petrovic", "M", "10-11-1988", 
                            "bibliotekar3", "petar789", "Adresa 3", 
                            "VSS", 4, 47000, "0644567890");
        
        assertEquals(1, bm.getBibliotekari().size());
        
        bm.obrisiBibliotekara("bibliotekar3");
        
        assertEquals(0, bm.getBibliotekari().size());
        assertNull(bm.nadjiBibliotekara("bibliotekar3"));
    }
    
    @Test
    public void testIzmeniBibliotekara() {
        bm.dodajBibliotekara("Jovan", "Jovanovic", "M", "05-05-1992", 
                            "bibliotekar4", "jovan123", "Adresa 4", 
                            "SSS", 2, 42000, "0645678901");
        
        bm.izmeniBibliotekara("Jovan", "Jovanovic", "M", "05-05-1992", 
                             "bibliotekar4", "novaLozinka", "Nova Adresa", 
                             "VSS", 7, 52000, "0646789012");
        
        Bibliotekar bibl = bm.nadjiBibliotekara("bibliotekar4");
        
        assertEquals("novaLozinka", bibl.getLozinka());
        assertEquals("Nova Adresa", bibl.getAdresa());
        assertEquals("VSS", bibl.getNivoStrucneSpreme());
        assertEquals(7, bibl.getGodStaza());
        assertEquals(52000, bibl.getOsnova());
    }
    
    @Test
    public void testPlataSeRacunaIspravno() {
        bm.dodajBibliotekara("Test", "Test", "M", "01-01-1985", 
                            "test", "pass", "Adr", "VSS", 5, 45000, "060111");
        
        Bibliotekar bibl = bm.nadjiBibliotekara("test");
        
        // plata = osnova * (0.004 * godStaza)
        // plata = 45000 * (0.004 * 5) = 45000 * 0.02 = 900
        assertEquals(900.0, bibl.getPlata(), 0.01);
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        bm.dodajBibliotekara("Save", "Test", "M", "01-01-1985", 
                            "save", "pass", "Adr", "VSS", 5, 45000, "060999");
        
        bm.sacuvaj();
        
        BibliotekarManager bm2 = new BibliotekarManager(testFile);
        bm2.ucitaj();
        
        assertEquals(1, bm2.getBibliotekari().size());
        assertNotNull(bm2.nadjiBibliotekara("save"));
        
        Bibliotekar bibl = bm2.nadjiBibliotekara("save");
        assertEquals("Save", bibl.getIme());
        assertEquals("Test", bibl.getPrezime());
        assertEquals("VSS", bibl.getNivoStrucneSpreme());
    }
}