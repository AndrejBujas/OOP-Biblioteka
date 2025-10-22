package projekat_kt2_sv_44_2024.Managers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.time.LocalDate;
import projekat_kt2_sv_44_2024.Entiteti.Knjiga;
import projekat_kt2_sv_44_2024.Entiteti.Zanr;
import projekat_kt2_sv_44_2024.Entiteti.Rezervacija;
import projekat_kt2_sv_44_2024.Entiteti.*;
public class KnjigaManager {
	ArrayList<Knjiga> knjige;
	String fileKnjiga;
	
	public KnjigaManager(String fileKnjiga) {
		this.fileKnjiga = fileKnjiga;
		this.knjige = new ArrayList<>();
	}
	
	public ArrayList<Knjiga> filtrirajKnjige(String naslov, String autor, String zanr, 
		            LocalDate dostupnostOd, LocalDate dostupnostDo,
		            ArrayList<Rezervacija> rezervacije) {
		ArrayList<Knjiga> rezultat = new ArrayList<>();
		
		for (Knjiga k : knjige) {
			boolean prolazi = true;
			
			
			if (naslov != null && !naslov.isEmpty()) {
				if (!k.getNaslov().toLowerCase().contains(naslov.toLowerCase())) {
				prolazi = false;
				}
			}
			
			
			if (autor != null && !autor.isEmpty()) {
				if (!k.getAutor().toLowerCase().contains(autor.toLowerCase())) {
				prolazi = false;
				}
			}
			
			
			if (zanr != null && !zanr.isEmpty()) {
				if (!k.getZanr().getNaziv().equalsIgnoreCase(zanr)) {
				prolazi = false;
				}
			}
			
			
			if (dostupnostOd != null && dostupnostDo != null) {
				if (!isDostupnaUPeriodu(k, dostupnostOd, dostupnostDo, rezervacije)) {
				prolazi = false;
				}
			}
			
			if (prolazi) {
			rezultat.add(k);
			}
		}

	return rezultat;
	}
	
	private boolean isDostupnaUPeriodu(Knjiga knjiga, LocalDate dostupnostOd, LocalDate dostupnostDo, 
            ArrayList<Rezervacija> rezervacije) {
		if (knjiga.getStatus() != Knjiga.StatusKnjige.DOSTUPNA) {
			System.out.print("nije dostupna");
			return false;
		}
		
		for (Rezervacija r : rezervacije) {
			if (r.getKnjigaId() == knjiga.getId() && (r.getStatus() == Rezervacija.StatusRezervacije.POTVRDJENA)) {
		
				boolean preklapanje = !(r.getDatumKraja().isBefore(dostupnostOd) || r.getDatumPocetka().isAfter(dostupnostDo));
				if (preklapanje) {
					System.out.print("datum pocetka rez:"+r.getDatumPocetka().toString());
					System.out.print("datum kraja rez:"+r.getDatumKraja().toString());
					System.out.print("Dostupnost od:"+ dostupnostOd.toString());
					System.out.print("Dostupnost do:"+ dostupnostDo.toString());
					System.out.print("nije dostupna");
				return false;
				}
			}
		}
		return true;
	}
	
	public ArrayList<Knjiga> dostupneKnjigeDatum(LocalDate pocetak, LocalDate kraj, ArrayList<Rezervacija> rezervacije) {
		 ArrayList<Knjiga> dostupne = new ArrayList<>();
	        
	        for (Knjiga k : knjige) {
	            if (isDostupnaUPeriodu(k, pocetak, kraj, rezervacije)) {
	                dostupne.add(k);
	            }
	        }
	        return dostupne;
	}
	
	public ArrayList<Knjiga> getKnjige(){return knjige;}
	
	public void dodajKnjigu(int id,String naslov, String autor, Zanr zanr, Knjiga.StatusKnjige status) {
		Knjiga k = new Knjiga(id,naslov,autor,zanr,status);
		knjige.add(k);
	}
	
    public void obrisiKnjigu(int id) {
        Knjiga k = nadjiKnjiguPoId(id);
        if (k != null) {
            knjige.remove(k);
        }
    }
	
	public void izmeniKnjigu(int id,String naslov, String autor, Zanr zanr, Knjiga.StatusKnjige status) {
		Knjiga k = nadjiKnjiguPoId(id);
		if (k != null) {
			k.setId(id);
			k.setNaslov(naslov);
			k.setAutor(autor);
			k.setZanr(zanr);
			k.setStatus(status);
		}
		else {
			System.out.print("Knjiga sa id-jem: " + id + " ne postoji");
		}

	}
	
	public Knjiga nadjiKnjiguPoId(int id) {
        for (Knjiga k : knjige) {
            if (k.getId() == id) {
                return k;
            }
        }
        return null;
    }
	
	public Knjiga nadjiKnjigu(String naslov) {
		for (Knjiga k : knjige) {
			if (k.getNaslov().equals(naslov)) {
				return k;
			}
			
		}
		return null;
	}
	
	public void izdajKnjigu(int id) {
        Knjiga k = nadjiKnjiguPoId(id);
        if (k != null && k.getStatus() == Knjiga.StatusKnjige.DOSTUPNA) {
            k.setStatus(Knjiga.StatusKnjige.IZDATA);
        }
    }
    
    public void vratiKnjigu(int id) {
        Knjiga k = nadjiKnjiguPoId(id);
        if (k != null && k.getStatus() == Knjiga.StatusKnjige.IZDATA) {
            k.setStatus(Knjiga.StatusKnjige.DOSTUPNA);
        }
    }
	
	public void ucitaj() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(this.fileKnjiga));
			String s;
			while ((s = br.readLine()) != null) {
				String[] delovi = s.split("\\|");
				if (delovi.length != 5) {
				    System.out.println("Neispravan broj polja u liniji: " + s);
				    continue;
				}
				
				Knjiga.StatusKnjige status = Knjiga.StatusKnjige.fromString(delovi[4]);
				dodajKnjigu(Integer.parseInt(delovi[0]),delovi[1],delovi[2],new Zanr(delovi[3]),status);
			}
			br.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	public void sacuvaj() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(this.fileKnjiga));
			for (Knjiga cl : knjige) {
				bw.write(cl.toString()+"\n");
			}
			bw.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	
}
