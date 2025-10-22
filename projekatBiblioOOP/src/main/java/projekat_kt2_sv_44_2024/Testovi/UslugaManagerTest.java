package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Managers.UslugaManager;
import projekat_kt2_sv_44_2024.Entiteti.Usluga;

public class UslugaManagerTest {
    
    private UslugaManager um;
    private String testFile = "test_usluge.txt";
    
    @Before
    public void setUp() {
        um = new UslugaManager(testFile);
    }
    
    @After
    public void tearDown() {
        new File(testFile).delete();
    }
    
    @Test
    public void testDodajUslugu() {
        um.dodajUslugu("TEST_USL", "Test Usluga", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, 
            Usluga.JedinicaMere.KOMAD);
        
        assertEquals(1, um.getUsluge().size());
        assertNotNull(um.pronadjiUslugu("TEST_USL"));
    }
    
    @Test
    public void testPronadjiUslugu() {
        um.dodajUslugu("CLAN_MES", "Clanarina Mesec", 
            Usluga.KategorijaUsluge.CLANARINA, 
            Usluga.JedinicaMere.MESEC);
        
        Usluga usluga = um.pronadjiUslugu("CLAN_MES");
        
        assertNotNull(usluga);
        assertEquals("CLAN_MES", usluga.getSifra());
        assertEquals("Clanarina Mesec", usluga.getNaziv());
        assertEquals(Usluga.KategorijaUsluge.CLANARINA, usluga.getKategorija());
        assertEquals(Usluga.JedinicaMere.MESEC, usluga.getJedinicaMere());
    }
    
    @Test
    public void testPronadjiNepostojecuUslugu() {
        Usluga usluga = um.pronadjiUslugu("NEPOSTOJI");
        assertNull(usluga);
    }
    
    @Test
    public void testObrisiUslugu() {
        um.dodajUslugu("ZA_BRISANJE", "Test", 
            Usluga.KategorijaUsluge.KAZNA, 
            Usluga.JedinicaMere.DAN);
        
        assertEquals(1, um.getUsluge().size());
        
        um.obrisiUslugu("ZA_BRISANJE");
        
        assertEquals(0, um.getUsluge().size());
        assertNull(um.pronadjiUslugu("ZA_BRISANJE"));
    }
    
    @Test
    public void testIzmeniUslugu() {
        um.dodajUslugu("TEST", "Stari Naziv", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, 
            Usluga.JedinicaMere.KOMAD);
        
        um.izmeniUslugu("TEST", "Novi Naziv", 
            Usluga.KategorijaUsluge.KAZNA, 
            Usluga.JedinicaMere.DAN);
        
        Usluga usluga = um.pronadjiUslugu("TEST");
        
        assertEquals("Novi Naziv", usluga.getNaziv());
        assertEquals(Usluga.KategorijaUsluge.KAZNA, usluga.getKategorija());
        assertEquals(Usluga.JedinicaMere.DAN, usluga.getJedinicaMere());
    }
    
    @Test
    public void testGetUslugePoKategoriji() {
        um.dodajUslugu("CLAN_MES", "Clanarina Mesec", 
            Usluga.KategorijaUsluge.CLANARINA, Usluga.JedinicaMere.MESEC);
        um.dodajUslugu("CLAN_GOD", "Clanarina Godina", 
            Usluga.KategorijaUsluge.CLANARINA, Usluga.JedinicaMere.GODINA);
        um.dodajUslugu("PRI_PREUZ", "Prioritetno Preuzimanje", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, Usluga.JedinicaMere.KOMAD);
        
        ArrayList<Usluga> clanarine = um.getUslugePoKategoriji(Usluga.KategorijaUsluge.CLANARINA);
        assertEquals(2, clanarine.size());
        
        ArrayList<Usluga> dodatne = um.getUslugePoKategoriji(Usluga.KategorijaUsluge.DODATNA_USLUGA);
        assertEquals(1, dodatne.size());
    }
    
    @Test
    public void testNeMozeDodatiDuplikatSifre() {
        um.dodajUslugu("DUPLIKAT", "Prva", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, Usluga.JedinicaMere.KOMAD);
        
        um.dodajUslugu("DUPLIKAT", "Druga", 
            Usluga.KategorijaUsluge.KAZNA, Usluga.JedinicaMere.DAN);
        
        // Treba da postoji samo jedna usluga
        assertEquals(1, um.getUsluge().size());
        
        Usluga usluga = um.pronadjiUslugu("DUPLIKAT");
        assertEquals("Prva", usluga.getNaziv()); // Ostaje prva
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        um.dodajUslugu("SAVE1", "Usluga 1", 
            Usluga.KategorijaUsluge.CLANARINA, Usluga.JedinicaMere.MESEC);
        um.dodajUslugu("SAVE2", "Usluga 2", 
            Usluga.KategorijaUsluge.DODATNA_USLUGA, Usluga.JedinicaMere.KOMAD);
        
        um.sacuvaj();
        
        UslugaManager um2 = new UslugaManager(testFile);
        um2.ucitaj();
        
        assertEquals(2, um2.getUsluge().size());
        assertNotNull(um2.pronadjiUslugu("SAVE1"));
        assertNotNull(um2.pronadjiUslugu("SAVE2"));
        
        Usluga usluga = um2.pronadjiUslugu("SAVE1");
        assertEquals("Usluga 1", usluga.getNaziv());
    }
}