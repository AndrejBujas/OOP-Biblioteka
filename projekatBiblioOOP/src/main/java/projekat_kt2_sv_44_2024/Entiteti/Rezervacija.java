package projekat_kt2_sv_44_2024.Entiteti;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
public class Rezervacija {
	
	public enum StatusRezervacije {
        NA_CEKANJU,
        POTVRDJENA,
        ODBIJENA,
        OTKAZANA,
        ZAVRSENA;
        
        public static StatusRezervacije fromString(String status) {
            try {
                return StatusRezervacije.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException e) {
                return NA_CEKANJU;
            }
        }
        
    }
	
	private String rezervacijaId;
	private int knjigaId;
	private String korisnicko_ime;
	private LocalDate datumPocetka;
	private LocalDate datumKraja;
	private StatusRezervacije status;          
	private boolean prioritetnoPreuzimanje;
	private boolean prioritetnoVracanje;
	private int produzenoZadrzavanje;
	private double cenaUsluga;
    private double kazna;
	private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	
	public Rezervacija(String id,int knjigaId, String korisnicko_ime, StatusRezervacije status, String pocetak, boolean prioritetnoPreuzimanje,boolean prioritetnoVracanje,int produzenoZadrzavanje) {
		this.rezervacijaId = id;
		this.knjigaId = knjigaId;
		this.korisnicko_ime = korisnicko_ime;
		this.status = status;
		this.produzenoZadrzavanje = produzenoZadrzavanje;
		
		LocalDate p = LocalDate.parse(pocetak, formatter);
		this.datumPocetka = p;
		this.datumKraja = p.plusDays(7 + produzenoZadrzavanje);
		this.prioritetnoPreuzimanje = prioritetnoPreuzimanje;
		this.prioritetnoVracanje = prioritetnoPreuzimanje;
		this.cenaUsluga = 0.0;
        this.kazna = 0.0;
	}
	
	public boolean isKasnjenje() {
	        return LocalDate.now().isAfter(datumKraja) && 
	               status == StatusRezervacije.POTVRDJENA;
	}
	
	// Mozda nije dobro
	public boolean isIstekla() {
        return LocalDate.now().isAfter(datumPocetka) && 
               status == StatusRezervacije.NA_CEKANJU;
    }
	
	public int getDaniKasnjenja() {
        if (isKasnjenje()) {
            return (int) java.time.temporal.ChronoUnit.DAYS.between(datumKraja, LocalDate.now());
        }
        return 0;
    }
	
	/////////////
    public void obracunajCenu(CenovnikManager cenovnikManager) {
        double cena = 0.0;
        if (prioritetnoPreuzimanje) {
            cena += cenovnikManager.getCenaUsluge("PRI_PREUZ");
        }
        if (prioritetnoVracanje) {
            cena += cenovnikManager.getCenaUsluge("PRI_VRAC");
        }
        if (produzenoZadrzavanje > 0) {
            cena += produzenoZadrzavanje * cenovnikManager.getCenaUsluge("PROD_ZAD");
        }
        this.cenaUsluga = cena;
    }
	/////////////
	///
	public String getId() {return rezervacijaId;}
	public void setId(String id) {this.rezervacijaId = id;}
		
    public String getClan() { return korisnicko_ime; }
    public void setClan(String c) { this.korisnicko_ime = c; }

    public int getKnjigaId() { return knjigaId; }
    public void setKnjigaId(int k) { this.knjigaId = k; }

    public LocalDate getDatumPocetka() { return datumPocetka; }
    public void setDatumPocetka(LocalDate d) { this.datumPocetka = d; }

    public LocalDate getDatumKraja() { return datumKraja; }
    public void setDatumKraja(LocalDate d) { this.datumKraja = d; }

    public StatusRezervacije getStatus() { return status; }
    public void setStatus(StatusRezervacije s) { this.status = s; }

    public boolean getPrioritetnoPreuzimanje() { return prioritetnoPreuzimanje; }
    public void setPrioritetnoPreuzimanje(boolean prioritetnoPreuzimanje) { this.prioritetnoPreuzimanje = prioritetnoPreuzimanje; }

    public boolean getPrioritetnoVracanje() { return prioritetnoVracanje; }
    public void setPrioritetnoVracanje(boolean prioritetnoVracanje) { this.prioritetnoVracanje = prioritetnoVracanje; }
    
    public int getProduzenoZadrzavanje() {return produzenoZadrzavanje;}
    public void setProduzenoZadrzavanje(int produzenoZadrzavanje) {this.produzenoZadrzavanje = produzenoZadrzavanje;}
    
    public double getCenaUsluga() { return cenaUsluga; }
    public void setCenaUsluga(double c) { this.cenaUsluga = c; }
    
    public double getKazna() { return kazna; }
    public void setKazna(double k) { this.kazna = k; }
    
    public String toString() {
        return rezervacijaId + "|" + knjigaId + "|" + korisnicko_ime + "|" + 
               datumPocetka.format(formatter) + "|" + datumKraja.format(formatter) + "|" + 
               status.name() + "|" + prioritetnoPreuzimanje + "|" + prioritetnoVracanje + 
               "|" + produzenoZadrzavanje + "|" + String.format("%.2f", cenaUsluga) + "|" + 
               String.format("%.2f", kazna);
    }
}
