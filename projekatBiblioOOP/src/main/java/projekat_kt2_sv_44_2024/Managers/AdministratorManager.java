package projekat_kt2_sv_44_2024.Managers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Entiteti.Administrator;
public class AdministratorManager {
	ArrayList<Administrator> administratori;
	String fileAdmin;
	
	public AdministratorManager(String fileAdmin) {
		this.fileAdmin = fileAdmin;
		this.administratori = new ArrayList<>();
	}
	
	public ArrayList<Administrator> getAdministratori(){return administratori;}
	public void dodajAdministratora(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String nivoStrucneSpreme, int godStaza, int osnova, String telefon) {
		Administrator admin = new Administrator(ime, prezime, pol, datum_rodjenja, korisnicko_ime, lozinka, adresa, nivoStrucneSpreme, godStaza, osnova,telefon);
		administratori.add(admin);
	}
	
	public void obrisiAdministratora(String korisnicko_ime) {
		Administrator admin = nadjiAdministratora(korisnicko_ime);
		administratori.remove(admin);
	}
	
	public void izmeniAdministratora(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String nivoStrucneSpreme, int godStaza, int osnova,String telefon) {
		Administrator admin = nadjiAdministratora(korisnicko_ime); 
		admin.setIme(ime);
		admin.setPrezime(prezime);
		admin.setPol(pol);
		admin.setDatumRodj(datum_rodjenja);
		admin.setLozinka(lozinka);
		admin.setAdresa(adresa);
		admin.setNivoStrucneSpreme(nivoStrucneSpreme);
		admin.setGodStaza(godStaza);
		admin.setOsnova(osnova);
		admin.setTelefon(telefon);
	}
	public Administrator nadjiAdministratora(String korisnicko_ime) {
		for (Administrator admin : administratori) {
			if (admin.getKorisnickoIme().equals(korisnicko_ime)) {
				return admin;
			}
			
		}
		return null;
	}
	
	public void ucitaj() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(this.fileAdmin));
			String s;
			while ((s = br.readLine()) != null) {
				String[] delovi = s.split("\\|");
				if (delovi.length != 12) {
				    System.out.println("Neispravan broj polja u liniji: " + s);
				    continue;
				}
				dodajAdministratora(delovi[0], delovi[1], delovi[2], delovi[3], delovi[4], delovi[5], delovi[6], delovi[7], Integer.parseInt(delovi[8]), Integer.parseInt(delovi[9]), delovi[11]);
			}
			br.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	public void sacuvaj() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(this.fileAdmin));
			for (Administrator admin : administratori) {
				bw.write(admin.toString()+"\n");
			}
			bw.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	
}
