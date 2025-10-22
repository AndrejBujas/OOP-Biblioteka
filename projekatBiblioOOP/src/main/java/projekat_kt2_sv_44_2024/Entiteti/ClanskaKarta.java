package projekat_kt2_sv_44_2024.Entiteti;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ClanskaKarta {
	private int id;
	private String korisnicko_ime;
    private LocalDate datumIzdavanja;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public ClanskaKarta(int id, String korisnicko_ime) {
    	this.id = id;
    	this.korisnicko_ime = korisnicko_ime;
    	this.datumIzdavanja = LocalDate.now();
    }
    public ClanskaKarta(int id, String korisnicko_ime, LocalDate datum) {
    	this.id = id;
    	this.korisnicko_ime = korisnicko_ime;
    	this.datumIzdavanja = datum;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getKorisnickoIme() { return korisnicko_ime; }
    public void setKorisnickoIme(String korisnik) { this.korisnicko_ime = korisnik; }


    public LocalDate getDatumIzdavanja() { return datumIzdavanja; }
    public void setDatumIzdavanja(LocalDate d) { this.datumIzdavanja = d; }

    public String toString() {
    	return Integer.toString(id) + "|" + korisnicko_ime + "|" + datumIzdavanja.format(formatter);
    }
}
