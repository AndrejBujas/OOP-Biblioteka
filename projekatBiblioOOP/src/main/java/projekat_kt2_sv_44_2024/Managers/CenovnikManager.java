package projekat_kt2_sv_44_2024.Managers;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import projekat_kt2_sv_44_2024.Entiteti.Cenovnik;
import projekat_kt2_sv_44_2024.Entiteti.Knjiga;
import projekat_kt2_sv_44_2024.Entiteti.Zanr;
import projekat_kt2_sv_44_2024.Entiteti.*;
import java.util.ArrayList;
public class CenovnikManager {
    private ArrayList<Cenovnik> cenovnici;
    private String fileCenovnik;
    private String fileStavke;
    private UslugaManager uslugaManager;
    
    public CenovnikManager(String fileCenovnik, String fileStavke, UslugaManager uslugaManager) {
        this.fileCenovnik = fileCenovnik;
        this.fileStavke = fileStavke;
        this.uslugaManager = uslugaManager;
        this.cenovnici = new ArrayList<>();
    }

    public ArrayList<Cenovnik> getCenovnici() { 
        return cenovnici; 
    }
    

	
    public Cenovnik getVazeciCenovnik() {
        for (Cenovnik c : cenovnici) {
            if (c.isVazeci()) {
                return c;
            }
        }
        return null;
    }
    
    public void dodajCenovnik(String naziv, String datumPocetka, String datumKraja) {
        Cenovnik cenovnik = new Cenovnik(naziv, datumPocetka, datumKraja);
        cenovnici.add(cenovnik);
    }
    
    public void obrisiCenovnik(String naziv) {
        cenovnici.removeIf(c -> c.getNaziv().equals(naziv));
    }
    
    public Cenovnik pronadjiCenovnik(String naziv) {
        for (Cenovnik c : cenovnici) {
            if (c.getNaziv().equals(naziv)) {
                return c;
            }
        }
        return null;
    }
    

    public void dodajStavku(String nazivCenovnika, String sifraUsluge, 
            double osnovnaCena, double popust, double porez) {
		Cenovnik cenovnik = pronadjiCenovnik(nazivCenovnika);
		if (cenovnik == null) {
			System.out.println("Greška: Cenovnik ne postoji!");
			return;
		}
		
		Usluga usluga = uslugaManager.pronadjiUslugu(sifraUsluge);
		if (usluga == null) {
			System.out.println("Greška: Usluga ne postoji!");
			return;
		}
		
		StavkaCenovnika stavka = new StavkaCenovnika(usluga, osnovnaCena, popust, porez);
		cenovnik.dodajStavku(stavka);
	}
		

	public double getCenaUsluge(String sifraUsluge) {
		Cenovnik vazeci = getVazeciCenovnik();
		if (vazeci != null) {
			return vazeci.getCenaUsluge(sifraUsluge);
		}
		return 0.0;
	}
    
	////////////
    public int getCenaClanarine(Clanarina.TipClanarine tip, String kategorija) {
       
        String sifra = (tip == Clanarina.TipClanarine.GODISNJA) ? "CLAN_GOD" : "CLAN_MES";
        double osnovna = getCenaUsluge(sifra);
        
       
        int popust = 0;
        if (kategorija != null && !kategorija.isEmpty()) {
            switch (kategorija.toUpperCase()) {
                case "DETE": popust = 25; break;
                case "UCENIK": popust = 20; break;
                case "STUDENT": popust = 15; break;
                case "PENZIONER": popust = 10; break;
            }
        }
        
        return (int) (osnovna - (osnovna * popust / 100));
    }
    
 
    public Cenovnik getCenovnik() {
        return getVazeciCenovnik();
    }
	////////////
	
	
	public void ucitaj() {
		try {
			BufferedReader br = new BufferedReader(new FileReader(this.fileCenovnik));
			String s;
			 while ((s = br.readLine()) != null) {
	                String[] delovi = s.split("\\|");
	                if (delovi.length != 3) continue;
	                
	                Cenovnik cenovnik = new Cenovnik(delovi[0], delovi[1], delovi[2]);
	                cenovnici.add(cenovnik);
	            }
			br.close();
			
			BufferedReader brStav = new BufferedReader(new FileReader(this.fileStavke));
            
            while ((s = brStav.readLine()) != null) {
                String[] delovi = s.split("\\|");
                if (delovi.length != 5) continue;
                
                String nazivCenovnika = delovi[0];
                String sifraUsluge = delovi[1];
                double osnovna = Double.parseDouble(delovi[2]);
                double popust = Double.parseDouble(delovi[3]);
                double porez = Double.parseDouble(delovi[4]);
                
                dodajStavku(nazivCenovnika, sifraUsluge, osnovna, popust, porez);
            }
            brStav.close();
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
	public void sacuvaj() {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter(this.fileCenovnik));
			 for (Cenovnik c : cenovnici) {
	                bw.write(c.toString() + "\n");
	            }
	        bw.close();
	        BufferedWriter bwStav = new BufferedWriter(new FileWriter(this.fileStavke));
            
            for (Cenovnik c : cenovnici) {
                for (StavkaCenovnika stavka : c.getStavke()) {
                    bwStav.write(c.getNaziv() + "|" + stavka.toString() + "\n");
                }
            }
            bwStav.close();
			
			
			
		}
		catch(Exception ex) {
			System.out.println("Doslo je do greske " + ex.toString());
		}
	}
}
