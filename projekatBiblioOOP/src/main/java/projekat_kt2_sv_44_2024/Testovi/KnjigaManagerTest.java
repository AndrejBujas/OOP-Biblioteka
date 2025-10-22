package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Managers.KnjigaManager;
import projekat_kt2_sv_44_2024.Entiteti.Knjiga;
import projekat_kt2_sv_44_2024.Entiteti.Zanr;

public class KnjigaManagerTest {
    
    private KnjigaManager km;
    private String testFile = "test_knjige.txt";
    
    @Before
    public void setUp() {
        km = new KnjigaManager(testFile);
    }
    
    @After
    public void tearDown() {
        new File(testFile).delete();
    }
    
    @Test
    public void testDodajKnjigu() {
        km.dodajKnjigu(1001, "Ana Karenjina", "Lav Tolstoj", 
                      new Zanr("Roman"), Knjiga.StatusKnjige.DOSTUPNA);
        
        assertEquals(1, km.getKnjige().size());
        assertNotNull(km.nadjiKnjiguPoId(1001));
    }
    
    @Test
    public void testNadjiKnjiguPoId() {
        km.dodajKnjigu(1002, "1984", "Dzordz Orvel", 
                      new Zanr("Distopija"), Knjiga.StatusKnjige.DOSTUPNA);
        
        Knjiga knjiga = km.nadjiKnjiguPoId(1002);
        
        assertNotNull(knjiga);
        assertEquals("1984", knjiga.getNaslov());
        assertEquals("Dzordz Orvel", knjiga.getAutor());
        assertEquals("Distopija", knjiga.getZanr().getNaziv());
    }
    
    @Test
    public void testNadjiNepostojecuKnjigu() {
        Knjiga knjiga = km.nadjiKnjiguPoId(9999);
        assertNull(knjiga);
    }
    
    @Test
    public void testObrisiKnjigu() {
        km.dodajKnjigu(1003, "Test Knjiga", "Test Autor", 
                      new Zanr("Test"), Knjiga.StatusKnjige.DOSTUPNA);
        
        assertEquals(1, km.getKnjige().size());
        
        km.obrisiKnjigu(1003);
        
        assertEquals(0, km.getKnjige().size());
        assertNull(km.nadjiKnjiguPoId(1003));
    }
    
    @Test
    public void testIzmeniKnjigu() {
        km.dodajKnjigu(1004, "Stari Naslov", "Stari Autor", 
                      new Zanr("Stari Zanr"), Knjiga.StatusKnjige.DOSTUPNA);
        
        km.izmeniKnjigu(1004, "Novi Naslov", "Novi Autor", 
                       new Zanr("Novi Zanr"), Knjiga.StatusKnjige.IZDATA);
        
        Knjiga knjiga = km.nadjiKnjiguPoId(1004);
        
        assertEquals("Novi Naslov", knjiga.getNaslov());
        assertEquals("Novi Autor", knjiga.getAutor());
        assertEquals("Novi Zanr", knjiga.getZanr().getNaziv());
        assertEquals(Knjiga.StatusKnjige.IZDATA, knjiga.getStatus());
    }
    
    @Test
    public void testIzdajKnjigu() {
        km.dodajKnjigu(1005, "Test", "Test", new Zanr("Test"), 
                      Knjiga.StatusKnjige.DOSTUPNA);
        
        Knjiga knjiga = km.nadjiKnjiguPoId(1005);
        assertEquals(Knjiga.StatusKnjige.DOSTUPNA, knjiga.getStatus());
        
        km.izdajKnjigu(1005);
        assertEquals(Knjiga.StatusKnjige.IZDATA, knjiga.getStatus());
    }
    
    @Test
    public void testVratiKnjigu() {
        km.dodajKnjigu(1006, "Test", "Test", new Zanr("Test"), 
                      Knjiga.StatusKnjige.IZDATA);
        
        Knjiga knjiga = km.nadjiKnjiguPoId(1006);
        assertEquals(Knjiga.StatusKnjige.IZDATA, knjiga.getStatus());
        
        km.vratiKnjigu(1006);
        assertEquals(Knjiga.StatusKnjige.DOSTUPNA, knjiga.getStatus());
    }
    
    @Test
    public void testFiltrirajKnjigePoNaslovu() {
        km.dodajKnjigu(1007, "Harry Potter", "J.K. Rowling", 
                      new Zanr("Fantazija"), Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1008, "Gospodar Prstenova", "J.R.R. Tolkin", 
                      new Zanr("Fantazija"), Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1009, "1984", "Dzordz Orvel", 
                      new Zanr("Distopija"), Knjiga.StatusKnjige.DOSTUPNA);
        
        ArrayList<Knjiga> rezultat = km.filtrirajKnjige("Harry", null, null, null, null, null);
        
        assertEquals(1, rezultat.size());
        assertEquals("Harry Potter", rezultat.get(0).getNaslov());
    }
    
    @Test
    public void testFiltrirajKnjigePoAutoru() {
        km.dodajKnjigu(1010, "Knjiga 1", "Ivo Andric", 
                      new Zanr("Roman"), Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1011, "Knjiga 2", "Ivo Andric", 
                      new Zanr("Roman"), Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1012, "Knjiga 3", "Drugi Autor", 
                      new Zanr("Roman"), Knjiga.StatusKnjige.DOSTUPNA);
        
        ArrayList<Knjiga> rezultat = km.filtrirajKnjige(null, "Andric", null, null, null, null);
        
        assertEquals(2, rezultat.size());
    }
    
    @Test
    public void testFiltrirajKnjigePoZanru() {
        km.dodajKnjigu(1013, "Knjiga 1", "Autor 1", 
                      new Zanr("Fantazija"), Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1014, "Knjiga 2", "Autor 2", 
                      new Zanr("Fantazija"), Knjiga.StatusKnjige.DOSTUPNA);
        km.dodajKnjigu(1015, "Knjiga 3", "Autor 3", 
                      new Zanr("Drama"), Knjiga.StatusKnjige.DOSTUPNA);
        
        ArrayList<Knjiga> rezultat = km.filtrirajKnjige(null, null, "Fantazija", null, null, null);
        
        assertEquals(2, rezultat.size());
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        km.dodajKnjigu(1016, "Save Test", "Test Autor", 
                      new Zanr("Test Zanr"), Knjiga.StatusKnjige.DOSTUPNA);
        
        km.sacuvaj();
        
        KnjigaManager km2 = new KnjigaManager(testFile);
        km2.ucitaj();
        
        assertEquals(1, km2.getKnjige().size());
        assertNotNull(km2.nadjiKnjiguPoId(1016));
        
        Knjiga knjiga = km2.nadjiKnjiguPoId(1016);
        assertEquals("Save Test", knjiga.getNaslov());
        assertEquals("Test Autor", knjiga.getAutor());
        assertEquals("Test Zanr", knjiga.getZanr().getNaziv());
    }
}