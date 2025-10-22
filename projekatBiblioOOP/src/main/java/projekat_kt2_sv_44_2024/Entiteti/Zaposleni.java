package projekat_kt2_sv_44_2024.Entiteti;

public class Zaposleni extends Korisnik {
	protected String nivoStrucneSpreme;
	protected int godStaza;
	protected int osnova;
	protected double plata;
    
	public Zaposleni(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String nivoStrucneSpreme, int godStaza, int osnova,String telefon) {
		super(ime,prezime,pol,datum_rodjenja, korisnicko_ime, lozinka,adresa, telefon);
		this.nivoStrucneSpreme = nivoStrucneSpreme;
		this.godStaza = godStaza;
		this.osnova = osnova;
		plata = osnova*(0.004*godStaza);
	}
	
	public void setNivoStrucneSpreme(String nivoStrucneSpreme) {
		this.nivoStrucneSpreme = nivoStrucneSpreme;
	}
	public String getNivoStrucneSpreme() {
		return nivoStrucneSpreme;
	}
	public void setGodStaza(int godStaza) {
		this.godStaza = godStaza;
	}
	public int getGodStaza() {
		return godStaza;
	}
	public void setOsnova(int osnova) {
		this.osnova = osnova;
	}
	public int getOsnova() {
		return osnova;	
	}
	
	public double getPlata() {
		return plata;
	}
}
