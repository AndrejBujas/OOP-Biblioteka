package projekat_kt2_sv_44_2024.Managers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Entiteti.Bibliotekar;
public class BibliotekarManager {
	ArrayList<Bibliotekar> bibliotekari;
	String fileBibliotekar;
	
	public BibliotekarManager(String fileBibliotekar) {
		this.fileBibliotekar = fileBibliotekar;
		this.bibliotekari = new ArrayList<>();
	}
	
	public ArrayList<Bibliotekar> getBibliotekari(){return bibliotekari;}
	public void dodajBibliotekara(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String nivoStrucneSpreme, int godStaza, int osnova, String telefon) {
		Bibliotekar bibl = new Bibliotekar(ime, prezime, pol, datum_rodjenja, korisnicko_ime, lozinka, adresa, nivoStrucneSpreme, godStaza, osnova, telefon);
		bibliotekari.add(bibl);
	}
	
	public void obrisiBibliotekara(String korisnicko_ime) {
		Bibliotekar bibl = nadjiBibliotekara(korisnicko_ime);
		bibliotekari.remove(bibl);
	}
	
	public void izmeniBibliotekara(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String nivoStrucneSpreme, int godStaza, int osnova, String telefon) {
		Bibliotekar bibl = nadjiBibliotekara(korisnicko_ime); 
		bibl.setIme(ime);
		bibl.setPrezime(prezime);
		bibl.setPol(pol);
		bibl.setDatumRodj(datum_rodjenja);
		bibl.setLozinka(lozinka);
		bibl.setAdresa(adresa);
		bibl.setNivoStrucneSpreme(nivoStrucneSpreme);
		bibl.setGodStaza(godStaza);
		bibl.setOsnova(osnova);
		bibl.setTelefon(telefon);
	}
	public Bibliotekar nadjiBibliotekara(String korisnicko_ime) {
		for (Bibliotekar bibl : bibliotekari) {
			if (bibl.getKorisnickoIme().equals(korisnicko_ime)) {
				return bibl;
			}
			
		}
		return null;
	}
	
	public void ucitaj() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(this.fileBibliotekar));
			String s;
			while ((s = br.readLine()) != null) {
				String[] delovi = s.split("\\|");
				if (delovi.length != 12) {
				    System.out.println("Neispravan broj polja u liniji: " + s);
				    continue;
				}

				dodajBibliotekara(delovi[0], delovi[1], delovi[2], delovi[3], delovi[4], delovi[5], delovi[6], delovi[7], Integer.parseInt(delovi[8]), Integer.parseInt(delovi[9]), delovi[11]);
			}
			br.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	public void sacuvaj() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(this.fileBibliotekar));
			for (Bibliotekar bibl : bibliotekari) {
				bw.write(bibl.toString()+"\n");
			}
			bw.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	
}
