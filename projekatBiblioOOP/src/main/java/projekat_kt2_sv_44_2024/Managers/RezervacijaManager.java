package projekat_kt2_sv_44_2024.Managers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import projekat_kt2_sv_44_2024.Entiteti.Rezervacija;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class RezervacijaManager {
	ArrayList<Rezervacija> rezervacije;
	String fileRezervacija;
	private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	public RezervacijaManager(String fileRezervacija) {
		this.fileRezervacija = fileRezervacija;
		this.rezervacije = new ArrayList<>();
	}
	
	public ArrayList<Rezervacija> aktuelneRezervacije(String korisnicko_ime){
		ArrayList<Rezervacija> aktuelne = new ArrayList<>();
		
		for (Rezervacija r : rezervacije) {
			if (r.getClan().equals(korisnicko_ime) && r.getStatus().equals("POTVRDJENA")) {
				if (!(r.getDatumKraja().isBefore(LocalDate.now()) || r.getDatumPocetka().isAfter(LocalDate.now()))) {
					aktuelne.add(r);
				}
				
			}
		}
		return aktuelne;
	}
	
	public ArrayList<Rezervacija> getRezervacije(){return rezervacije;}
	
	public Rezervacija dodajRezervaciju(String id, int knjigaId, String korisnickoIme, 
            String status, String pocetak, boolean prioritetnoPreuzimanje,
            boolean prioritetnoVracanje, int produzenoZadrzavanje) {
		Rezervacija.StatusRezervacije stat = Rezervacija.StatusRezervacije.fromString(status);
		Rezervacija r = new Rezervacija(id, knjigaId, korisnickoIme, stat, pocetak, 
		             prioritetnoPreuzimanje, prioritetnoVracanje, 
		             produzenoZadrzavanje);
		rezervacije.add(r);
		return r;
	}
			
	public ArrayList<Rezervacija> rezervacijeClana(String korisnickoIme) {
        ArrayList<Rezervacija> rez = new ArrayList<>();
        for (Rezervacija r : rezervacije) {
            if (r.getClan().equals(korisnickoIme)) {
                rez.add(r);
            }
        }
        return rez;
    }
	
	public void odbijIstekleRezervacije() {
        for (Rezervacija r : rezervacije) {
            if (r.isIstekla()) {
                r.setStatus(Rezervacija.StatusRezervacije.ODBIJENA);
            }
        }
    }
	
	public void obrisiRezervaciju(String id) {
		Rezervacija r = nadjiRezervaciju(id);
		rezervacije.remove(r);
	}
	
	public void izmeniRezervaciju(String id, int knjigaId, String clan, Rezervacija.StatusRezervacije status,
            LocalDate datumPocetka, LocalDate datumKraja,
            boolean prioritetnoPreuzimanje, boolean prioritetnoVracanje,
            int produzenoZadrzavanje) {
		Rezervacija r = nadjiRezervaciju(id);
		if (r != null) {
			r.setKnjigaId(knjigaId);
			r.setClan(clan);
			r.setStatus(status);
			r.setDatumPocetka(datumPocetka);
			r.setDatumKraja(datumKraja);
			r.setPrioritetnoPreuzimanje(prioritetnoPreuzimanje);
			r.setPrioritetnoVracanje(prioritetnoVracanje);
			r.setProduzenoZadrzavanje(produzenoZadrzavanje);
		}
	}
	public Rezervacija nadjiRezervaciju(String id) {
		for (Rezervacija r : rezervacije) {
			if (r.getId().equals(id)) {
				return r;
			}
			
		}
		return null;
	}
	
    public boolean potvrdiRezervaciju(String id, KnjigaManager km, CenovnikManager cvm) {
        Rezervacija r = nadjiRezervaciju(id);
        if (r == null) return false;
        
       
        ArrayList<Knjiga> dostupne = km.dostupneKnjigeDatum(r.getDatumPocetka(), 
                                                            r.getDatumKraja(), rezervacije);
        boolean postoji = false;
        for (Knjiga k : dostupne) {
            if (k.getId() == r.getKnjigaId()) {
                postoji = true;
                break;
            }
        }
        
        if (!postoji) {
            return false;
        }
        
        r.setStatus(Rezervacija.StatusRezervacije.POTVRDJENA);
        obracunajCenuRezervacije(r, cvm);
        return true;
    }
    
    private void obracunajCenuRezervacije(Rezervacija r, CenovnikManager cvm) {
        double ukupnaCena = 0.0;
        
        if (r.getPrioritetnoPreuzimanje()) {
            ukupnaCena += cvm.getCenaUsluge("PRI_PREUZ");
        }
        if (r.getPrioritetnoVracanje()) {
            ukupnaCena += cvm.getCenaUsluge("PRI_VRAC");
        }
        if (r.getProduzenoZadrzavanje() > 0) {
            double cenaPoDanu = cvm.getCenaUsluge("PROD_ZAD");
            ukupnaCena += r.getProduzenoZadrzavanje() * cenaPoDanu;
        }
        
        r.setCenaUsluga(ukupnaCena);
    }
	
    public void odbijRezervaciju(String id) {
        Rezervacija r = nadjiRezervaciju(id);
        if (r != null) {
            r.setStatus(Rezervacija.StatusRezervacije.ODBIJENA);
        }
    }
    
    public boolean otkaziRezervaciju(String id, ClanManager cm) {
        Rezervacija r = nadjiRezervaciju(id);
        if (r == null) return false;
        
        if (r.getStatus() != Rezervacija.StatusRezervacije.POTVRDJENA && 
            r.getStatus() != Rezervacija.StatusRezervacije.NA_CEKANJU) {
            return false;
        }
        
        r.setStatus(Rezervacija.StatusRezervacije.OTKAZANA);
        
        //  24h zabrane
        Clan clan = cm.nadjiClana(r.getClan());
        if (clan != null) {
            clan.setDatumOtkazivanja(LocalDateTime.now());
        }
        
        return true;
    }
    
    
    // Mozda treba dodati da se vrati status na dostupna.
    public double vratiKnjigu(Rezervacija r, CenovnikManager cvm) {
        if (r == null) return 0.0;
        
        int daniKasnjenja = r.getDaniKasnjenja();
        double kazna = 0.0;
        
        if (daniKasnjenja > 0) {
            double kaznaPoDanu = cvm.getCenaUsluge("KAZNA_DAN");
            kazna = daniKasnjenja * kaznaPoDanu;
            r.setKazna(kazna);
        }
        
        return kazna;
    }
	
    public void dodajDodatneUsluge(String rezervacijaId, boolean prioritetnoPreuzimanje,
            boolean prioritetnoVracanje, int produzenoZadrzavanje,
            CenovnikManager cvm) {
		Rezervacija r = nadjiRezervaciju(rezervacijaId);
		if (r != null) {
			r.setPrioritetnoPreuzimanje(prioritetnoPreuzimanje);
			r.setPrioritetnoVracanje(prioritetnoVracanje);
			r.setProduzenoZadrzavanje(produzenoZadrzavanje);
			
			if (produzenoZadrzavanje > 0) {
				LocalDate noviKraj = r.getDatumPocetka().plusDays(7 + produzenoZadrzavanje);
				r.setDatumKraja(noviKraj);
			}
			
			
			obracunajCenuRezervacije(r, cvm);
		}
	}   
    
    public int brojRezervacijaPoStatusu(Rezervacija.StatusRezervacije status, LocalDate datumOd, LocalDate datumDo) {
        int brojac = 0;
        for (Rezervacija r : rezervacije) {
            if (r.getStatus() == status) {
                if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                    brojac++;
                }
            }
        }
        return brojac;
    }
    
	public void ucitaj() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(this.fileRezervacija));
			String s;
			while ((s = br.readLine()) != null) {
				String[] delovi = s.split("\\|");
				if (delovi.length < 11) {
				    System.out.println("Neispravan broj polja u liniji: " + s);
				    continue;
				}
				Rezervacija.StatusRezervacije status = Rezervacija.StatusRezervacije.fromString(delovi[5]);
                boolean prioritetnoPreuzimanje = Boolean.parseBoolean(delovi[6]);
                boolean prioritetnoVracanje = Boolean.parseBoolean(delovi[7]);
                
                Rezervacija r = dodajRezervaciju(delovi[0], Integer.parseInt(delovi[1]),
                                                 delovi[2], delovi[5], delovi[3],
                                                 prioritetnoPreuzimanje, prioritetnoVracanje,
                                                 Integer.parseInt(delovi[8]));
                
                r.setCenaUsluga(Double.parseDouble(delovi[9]));
                r.setKazna(Double.parseDouble(delovi[10]));
			}
			br.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	public void sacuvaj() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(this.fileRezervacija));
			for (Rezervacija r : rezervacije) {
				bw.write(r.toString()+"\n");
			}
			bw.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	
}
