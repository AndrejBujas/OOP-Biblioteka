package projekat_kt2_sv_44_2024.Entiteti;

import java.time.LocalDate;
import java.time.LocalDateTime;

import projekat_kt2_sv_44_2024.Entiteti.Clanarina.TipClanarine;

public class Clan extends Korisnik{
	private String kategorija;
	private Clanarina clanarina;
	private int brojKasnjenja;
	private LocalDateTime datumOtkazivanja; 
	
	public Clan(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String kategorija, Clanarina.TipClanarine clanarina,String telefon) {
		super(ime,prezime,pol,datum_rodjenja, korisnicko_ime, lozinka,adresa,telefon);
		this.kategorija = kategorija;
        this.clanarina = new Clanarina(clanarina);
        this.brojKasnjenja = 0;
        this.datumOtkazivanja = null;
	}
	public Clan(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String kategorija, TipClanarine tip, LocalDate datumPocetka, LocalDate datumIsteka,int brojKasnjenja,LocalDateTime datumOtkazivanja ,String telefon) {
		super(ime,prezime,pol,datum_rodjenja, korisnicko_ime, lozinka,adresa,telefon);
		this.kategorija = kategorija;
        this.clanarina = new Clanarina(tip, datumPocetka, datumIsteka);
        this.brojKasnjenja = brojKasnjenja;
        this.datumOtkazivanja = datumOtkazivanja;
	}
	
	
	public boolean mozeRezervirati() {
       
        if (!clanarina.isVazeca()) {
            return false;
        }
        
        if (datumOtkazivanja != null) {
            if (LocalDateTime.now().isBefore(datumOtkazivanja.plusHours(24))) {
                return false;
            }
        }
        
        return true;
    }
    
    public boolean mozeProduziti() {
        return brojKasnjenja <= 5;
    }
	public void setKategorija(String kategorija) {
		this.kategorija = kategorija;
	}
	public String getKategorija() {
		return kategorija;
	}
	
    public Clanarina getClanarina() { return clanarina; }
    public void setClanarina(Clanarina clanarina) { this.clanarina = clanarina; }
    
    public Clanarina.TipClanarine getTipClanarine(){return clanarina.getTip();}
    public void setTipClanarine(TipClanarine tip) {clanarina.setTip(tip);}
    
    public LocalDateTime getDatumOtkazivanja() { return datumOtkazivanja; }
    public void setDatumOtkazivanja(LocalDateTime datumOtkazivanja) { 
        this.datumOtkazivanja = datumOtkazivanja; 
    }
    
    public int getBrojKasnjenja() {return brojKasnjenja;}
    public void setBrojKasnjenja(int br) {this.brojKasnjenja = br;}

    @Override
    public String toString() {
    String datumOtkaz = (datumOtkazivanja == null) ? "null" : datumOtkazivanja.toString();
    return ime + "|" + prezime + "|" + pol + "|" + datum_rodjenja + "|" + 
           korisnicko_ime + "|" + lozinka + "|" + adresa+ "|" + 
           kategorija + "|" + clanarina.getTip().name() + "|" + clanarina.toString() + 
           "|" + brojKasnjenja + "|" + datumOtkaz + "|" + telefon ;
    }
}
