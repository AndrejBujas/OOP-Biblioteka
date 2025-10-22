package projekat_kt2_sv_44_2024.Managers;

import java.io.*;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Entiteti.Usluga;

public class UslugaManager {
    private ArrayList<Usluga> usluge;
    private String fileUsluga;
    
    public UslugaManager(String fileUsluga) {
        this.fileUsluga = fileUsluga;
        this.usluge = new ArrayList<>();
    }
    
    public ArrayList<Usluga> getUsluge() { 
        return usluge; 
    }
    
    public void dodajUslugu(String sifra, String naziv, Usluga.KategorijaUsluge kategorija, 
                           Usluga.JedinicaMere jedinicaMere) {
        
        if (pronadjiUslugu(sifra) != null) {
            System.out.println("Greška: Usluga sa šifrom " + sifra + " već postoji!");
            return;
        }
        
        Usluga usluga = new Usluga(sifra, naziv, kategorija, jedinicaMere);
        usluge.add(usluga);
    }
    
    public void obrisiUslugu(String sifra) {
        Usluga usluga = pronadjiUslugu(sifra);
        if (usluga != null) {
            usluge.remove(usluga);
        } else {
            System.out.println("Greška: Usluga ne postoji!");
        }
    }
    
    public void izmeniUslugu(String sifra, String naziv, Usluga.KategorijaUsluge kategorija, 
                            Usluga.JedinicaMere jedinicaMere) {
        Usluga usluga = pronadjiUslugu(sifra);
        if (usluga != null) {
            usluga.setNaziv(naziv);
            usluga.setKategorija(kategorija);
            usluga.setJedinicaMere(jedinicaMere);
        } else {
            System.out.println("Greška: Usluga ne postoji!");
        }
    }
    
    public Usluga pronadjiUslugu(String sifra) {
        for (Usluga usluga : usluge) {
            if (usluga.getSifra().equals(sifra)) {
                return usluga;
            }
        }
        return null;
    }
    
    public ArrayList<Usluga> getUslugePoKategoriji(Usluga.KategorijaUsluge kategorija) {
        ArrayList<Usluga> rezultat = new ArrayList<>();
        for (Usluga usluga : usluge) {
            if (usluga.getKategorija() == kategorija) {
                rezultat.add(usluga);
            }
        }
        return rezultat;
    }
    
    public void ucitaj() {
        try {
            File file = new File(fileUsluga);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
                System.out.println("Kreiran novi fajl: " + fileUsluga);
                return;
            }
            
            BufferedReader br = new BufferedReader(new FileReader(file));
            String s;
            
            while ((s = br.readLine()) != null) {
                String[] delovi = s.split("\\|");
                if (delovi.length != 4) {
                    System.out.println("Neispravan broj polja u liniji: " + s);
                    continue;
                }
                
                try {
                    Usluga.KategorijaUsluge kategorija = Usluga.KategorijaUsluge.valueOf(delovi[2]);
                    Usluga.JedinicaMere jedinica = Usluga.JedinicaMere.valueOf(delovi[3]);
                    
                    Usluga usluga = new Usluga(delovi[0], delovi[1], kategorija, jedinica);
                    usluge.add(usluga);
                } catch (Exception ex) {
                    System.out.println("Greška pri parsiranju: " + ex.getMessage());
                }
            }
            
            br.close();
            System.out.println("Učitano " + usluge.size() + " usluga iz fajla.");
            
        } catch(IOException ex) {
            System.out.println("Greška pri učitavanju usluga: " + ex.getMessage());
        }
    }
    
    public void sacuvaj() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileUsluga));
            
            for (Usluga usluga : usluge) {
                bw.write(usluga.toString() + "\n");
            }
            
            bw.close();
            System.out.println("Sacuvano " + usluge.size() + " usluga u fajl.");
            
        } catch(IOException ex) {
            System.out.println("Greska pri cuvanju usluga: " + ex.getMessage());
        }
    }
}