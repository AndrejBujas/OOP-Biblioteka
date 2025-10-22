package projekat_kt2_sv_44_2024.Entiteti;

public class Administrator extends Zaposleni{
	
	public Administrator(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String nivoStrucneSpreme, int godStaza, int osnova, String telefon) {
		super(ime,prezime,pol,datum_rodjenja, korisnicko_ime, lozinka,adresa,nivoStrucneSpreme,godStaza,osnova, telefon);
	}
	public String toString() {
		return ime + "|" + prezime + "|" + pol + "|" + datum_rodjenja + "|" + korisnicko_ime + "|" + lozinka + "|" + adresa + "|" + nivoStrucneSpreme + "|" + Integer.toString(godStaza) + "|" + Integer.toString(osnova) + "|" + Double.toString(plata) + "|" + telefon;
	}
}
