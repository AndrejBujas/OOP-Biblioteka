package projekat_kt2_sv_44_2024.Entiteti;

public class Usluga {
    
    public enum KategorijaUsluge {
        CLANARINA,           
        DODATNA_USLUGA,      
        KAZNA              
                    
    }
    
 
    public enum JedinicaMere {
        KOMAD,               
        DAN,                
        MESEC,               
        GODINA              
      
    }
    
    private String sifra;           
    private String naziv;
    private KategorijaUsluge kategorija;
    private JedinicaMere jedinicaMere;
    
    public Usluga(String sifra, String naziv, KategorijaUsluge kategorija, JedinicaMere jedinicaMere) {
        this.sifra = sifra;
        this.naziv = naziv;
        this.kategorija = kategorija;
        this.jedinicaMere = jedinicaMere;
    }
    
    
    public String getSifra() { return sifra; }
    public void setSifra(String sifra) { this.sifra = sifra; }
    
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    
    public KategorijaUsluge getKategorija() { return kategorija; }
    public void setKategorija(KategorijaUsluge kategorija) { this.kategorija = kategorija; }
    
    public JedinicaMere getJedinicaMere() { return jedinicaMere; }
    public void setJedinicaMere(JedinicaMere jedinicaMere) { this.jedinicaMere = jedinicaMere; }
    
    @Override
    public String toString() {
        return sifra + "|" + naziv + "|" + kategorija.name() + "|" + jedinicaMere.name();
    }
}