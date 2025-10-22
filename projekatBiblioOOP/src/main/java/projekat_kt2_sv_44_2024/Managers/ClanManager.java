package projekat_kt2_sv_44_2024.Managers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Entiteti.Clan;
import projekat_kt2_sv_44_2024.Entiteti.Clanarina;
import projekat_kt2_sv_44_2024.Entiteti.Clanarina.TipClanarine;
import projekat_kt2_sv_44_2024.Entiteti.*;
public class ClanManager {
	ArrayList<Clan> clanovi;
	String fileClan;
	private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
	private DateTimeFormatter formatterDT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	
	public ClanManager(String fileClan) {
		this.fileClan = fileClan;
		this.clanovi = new ArrayList<>();
	}
	
	public ArrayList<Clan> getClanovi(){return clanovi;}
	public void dodajClana(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String kategorija, Clanarina.TipClanarine clanarina, String telefon) {
		Clan cl = new Clan(ime, prezime, pol, datum_rodjenja, korisnicko_ime, lozinka, adresa, kategorija, clanarina, telefon);
		clanovi.add(cl);
	}
	public void dodajClanaPostojeci(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String kategorija, TipClanarine tip, LocalDate datumPocetka, LocalDate datumIsteka,int brojKasnjenja,LocalDateTime datumOtkazivanja ,String telefon) {
		if (postojiKorisnickoIme(korisnicko_ime)) {
            System.out.println("Greška: Korisničko ime već postoji!");
            return;
        }
		
		Clan cl = new Clan(ime, prezime, pol, datum_rodjenja, korisnicko_ime, lozinka, adresa, kategorija, tip,datumPocetka,datumIsteka,brojKasnjenja,datumOtkazivanja, telefon);
		clanovi.add(cl);
	}
	
    public boolean postojiKorisnickoIme(String korisnickoIme) {
        return nadjiClana(korisnickoIme) != null;
    }
	
	public void obrisiClana(String korisnicko_ime) {
		Clan cl = nadjiClana(korisnicko_ime);
		clanovi.remove(cl);
	}
	
	public void izmeniClana(String ime, String prezime, String pol, String datum_rodjenja, String korisnicko_ime, String lozinka, String adresa, String kategorija, Clanarina.TipClanarine clanarina, String telefon) {
		Clan cl = nadjiClana(korisnicko_ime); 
		cl.setIme(ime);
		cl.setPrezime(prezime);
		cl.setPol(pol);
		cl.setDatumRodj(datum_rodjenja);
		cl.setLozinka(lozinka);
		cl.setAdresa(adresa);
		cl.setKategorija(kategorija);
		cl.setTipClanarine(clanarina);
		cl.setTelefon(telefon);
	}
	public Clan nadjiClana(String korisnicko_ime) {
		for (Clan cl : clanovi) {
			if (cl.getKorisnickoIme().equals(korisnicko_ime)) {
				return cl;
			}
			
		}
		return null;
	}
	
    public boolean produziClanarinu(String korisnickoIme, CenovnikManager cenovnikManager) {
        Clan clan = nadjiClana(korisnickoIme);
        
        if (clan == null) {
            System.out.println("Greška: Član ne postoji!");
            return false;
        }
        
        if (!clan.mozeProduziti()) {
            System.out.println("Greška: Član ima više od 5 kašnjenja i ne može produžiti članarinu!");
            return false;
        }
        
        clan.getClanarina().produzClananrinu();
        
        System.out.println("Članarina uspešno produžena!");
        return true;
    }
    
    public void dodajKasnjenje(String korisnickoIme) {
        Clan clan = nadjiClana(korisnickoIme);
        if (clan != null) {
            clan.setBrojKasnjenja(clan.getBrojKasnjenja() + 1);
            System.out.println("Kašnjenje evidentirano. Ukupno kašnjenja: " + clan.getBrojKasnjenja());
            
            if (clan.getBrojKasnjenja() > 5) {
                System.out.println("UPOZORENJE: Član je premašio 5 kašnjenja i ne može produžiti članarinu!");
            }
        }
    }
    
    public void postaviZabranu(String korisnickoIme) {
        Clan clan = nadjiClana(korisnickoIme);
        if (clan != null) {
            clan.setDatumOtkazivanja(LocalDateTime.now());
            System.out.println("Postavljena 24h zabrana za rezervaciju.");
        }
    }
    
    public int ukupanBrojClanova() {
        return clanovi.size();
    }
    
    public int brojClanovaPoKategoriji(String kategorija) {
        int brojac = 0;
        for (Clan clan : clanovi) {
            if (clan.getKategorija().equalsIgnoreCase(kategorija)) {
                brojac++;
            }
        }
        return brojac;
    }
    
    public ArrayList<Clan> clanoviSaIsteklomClanarinom() {
        ArrayList<Clan> istekli = new ArrayList<>();
        for (Clan clan : clanovi) {
            if (!clan.getClanarina().isVazeca()) {
                istekli.add(clan);
            }
        }
        return istekli;
    }
    
    public ArrayList<Clan> clanoviSaViseDostKasnjenja(int brojKasnjenja) {
        ArrayList<Clan> kasnjenja = new ArrayList<>();
        for (Clan clan : clanovi) {
            if (clan.getBrojKasnjenja() >= brojKasnjenja) {
                kasnjenja.add(clan);
            }
        }
        return kasnjenja;
    }
    
    public boolean mozeRezervirati(String korisnickoIme) {
        Clan clan = nadjiClana(korisnickoIme);
        if (clan == null) {
            return false;
        }
        return clan.mozeRezervirati();
    }
	
	public void ucitaj() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(this.fileClan));
			String s;
			while ((s = br.readLine()) != null) {
				String[] delovi = s.split("\\|");
				if (delovi.length != 14) {
				    System.out.println("Neispravan broj polja u liniji: " + s);
				    continue;
				}
				
				
				Clanarina.TipClanarine tip = Clanarina.TipClanarine.fromString(delovi[8]);
				LocalDate datumPoc = LocalDate.parse(delovi[9],formatterDT);
				LocalDate datumIst = LocalDate.parse(delovi[10],formatterDT);
				LocalDateTime datumOtkaz = null;
				if (!delovi[12].equals("null")) {
					datumOtkaz = LocalDateTime.parse(delovi[12],formatter);
				}
				
				dodajClanaPostojeci(delovi[0], delovi[1], delovi[2], delovi[3], delovi[4], delovi[5], delovi[6], delovi[7],tip,datumPoc,datumIst,Integer.parseInt(delovi[11]),datumOtkaz,delovi[13]);
			}
			br.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	public void sacuvaj() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(this.fileClan));
			for (Clan cl : clanovi) {
				bw.write(cl.toString()+"\n");
			}
			bw.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	
}
