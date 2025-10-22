package projekat_kt2_sv_44_2024.Testovi;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.File;
import projekat_kt2_sv_44_2024.Managers.AdministratorManager;
import projekat_kt2_sv_44_2024.Entiteti.Administrator;

public class AdministratorManagerTest {
    
    private AdministratorManager am;
    private String testFile = "test_administratori.txt";
    
    @Before
    public void setUp() {
        am = new AdministratorManager(testFile);
    }
    
    @After
    public void tearDown() {
        new File(testFile).delete();
    }
    
    @Test
    public void testDodajAdministratora() {
        am.dodajAdministratora("Petar", "Petrovic", "M", "01-01-1980", 
                              "admin1", "admin123", "Adresa 1", 
                              "MASTER", 10, 60000, "0641234567");
        
        assertEquals(1, am.getAdministratori().size());
        assertNotNull(am.nadjiAdministratora("admin1"));
    }
    
    @Test
    public void testNadjiAdministratora() {
        am.dodajAdministratora("Ana", "Anic", "Z", "15-05-1985", 
                              "admin2", "ana123", "Adresa 2", 
                              "VSS", 5, 55000, "0642345678");
        
        Administrator admin = am.nadjiAdministratora("admin2");
        
        assertNotNull(admin);
        assertEquals("Ana", admin.getIme());
        assertEquals("Anic", admin.getPrezime());
        assertEquals("VSS", admin.getNivoStrucneSpreme());
        assertEquals(5, admin.getGodStaza());
    }
    
    @Test
    public void testNadjiNepostojecegAdministratora() {
        Administrator admin = am.nadjiAdministratora("nepostoji");
        assertNull(admin);
    }
    
    @Test
    public void testObrisiAdministratora() {
        am.dodajAdministratora("Marko", "Markovic", "M", "20-10-1988", 
                              "admin3", "marko123", "Adresa 3", 
                              "BACHELOR", 3, 50000, "0643456789");
        
        assertEquals(1, am.getAdministratori().size());
        
        am.obrisiAdministratora("admin3");
        
        assertEquals(0, am.getAdministratori().size());
        assertNull(am.nadjiAdministratora("admin3"));
    }
    
    @Test
    public void testIzmeniAdministratora() {
        am.dodajAdministratora("Jovan", "Jovanovic", "M", "10-03-1982", 
                              "admin4", "jovan123", "Adresa 4", 
                              "SSS", 2, 45000, "0644567890");
        
        am.izmeniAdministratora("Jovan", "Jovanovic", "M", "10-03-1982", 
                               "admin4", "novaLozinka", "Nova Adresa", 
                               "VSS", 8, 58000, "0645678901");
        
        Administrator admin = am.nadjiAdministratora("admin4");
        
        assertEquals("novaLozinka", admin.getLozinka());
        assertEquals("Nova Adresa", admin.getAdresa());
        assertEquals("VSS", admin.getNivoStrucneSpreme());
        assertEquals(8, admin.getGodStaza());
        assertEquals(58000, admin.getOsnova());
    }
    
    @Test
    public void testPlataSeRacunaIspravno() {
        am.dodajAdministratora("Test", "Test", "M", "01-01-1980", 
                              "test", "pass", "Adr", "MASTER", 10, 60000, "060111");
        
        Administrator admin = am.nadjiAdministratora("test");
        
        // plata = osnova * (0.004 * godStaza)
        // plata = 60000 * (0.004 * 10) = 60000 * 0.04 = 2400
        assertEquals(2400.0, admin.getPlata(), 0.01);
    }
    
    @Test
    public void testSacuvajIUcitaj() {
        am.dodajAdministratora("Save", "Test", "M", "01-01-1980", 
                              "save", "pass", "Adr", "MASTER", 10, 60000, "060999");
        
        am.sacuvaj();
        
        AdministratorManager am2 = new AdministratorManager(testFile);
        am2.ucitaj();
        
        assertEquals(1, am2.getAdministratori().size());
        assertNotNull(am2.nadjiAdministratora("save"));
        
        Administrator admin = am2.nadjiAdministratora("save");
        assertEquals("Save", admin.getIme());
        assertEquals("Test", admin.getPrezime());
        assertEquals("MASTER", admin.getNivoStrucneSpreme());
    }
}