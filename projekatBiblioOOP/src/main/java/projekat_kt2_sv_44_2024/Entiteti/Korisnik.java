package projekat_kt2_sv_44_2024.Entiteti;

public class Korisnik {
	protected String ime;
	protected String prezime;
	protected String pol;
	protected String datum_rodjenja;
	protected String korisnicko_ime;
	protected String lozinka;
	protected String adresa;
	protected String telefon;
	
	public Korisnik(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa,String telefon) {
		this.ime = ime;
		this.prezime = prezime;
		this.pol = pol;
		this.datum_rodjenja = datum_rodjenja;
		this.korisnicko_ime = korisnicko_ime;
		this.lozinka = lozinka;
		this.adresa = adresa;
		this.telefon = telefon;
	}
	public void setIme(String ime) {
		this.ime = ime;
	}
	public String getIme() {
		return ime;
	}
	
	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}
	public String getPrezime() {
		return prezime;
	}
	
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPol() {
		return pol;
	}
	
	public void setDatumRodj(String datum_rodjenja) {
		this.datum_rodjenja = datum_rodjenja;
	}
	public String getDatumRodj() {
		return datum_rodjenja;
	}
	public void setKorisnickoIme(String korisnicko_ime) {
		this.korisnicko_ime = korisnicko_ime;
	}
	public String getKorisnickoIme() {
		return korisnicko_ime;
	}
	public void setLozinka(String lozinka) {
		this.lozinka = lozinka;
	}
	public String getLozinka() {
		return lozinka;
	}
	public void setAdresa(String adresa) {
		this.adresa = adresa;
	}
	public String getAdresa() {
		return adresa;
	}
	public void setTelefon(String telefon) {this.telefon = telefon;}
	public String getTelefon() {return telefon;}
	

}
