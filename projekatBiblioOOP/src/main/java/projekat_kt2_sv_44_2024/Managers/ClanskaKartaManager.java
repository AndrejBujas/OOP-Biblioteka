package projekat_kt2_sv_44_2024.Managers;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Entiteti.ClanskaKarta;

public class ClanskaKartaManager {
    private ArrayList<ClanskaKarta> clanskeKarte;
    private String fileClanskaKarta;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public ClanskaKartaManager(String fileClanskaKarta) {
        this.fileClanskaKarta = fileClanskaKarta;
        this.clanskeKarte = new ArrayList<>();
    }
    
    public ArrayList<ClanskaKarta> getClanskeKarte() { 
        return clanskeKarte; 
    }
    
    public void dodajClanskuKartu(int id, String korisnickoIme) {
        ClanskaKarta karta = new ClanskaKarta(id, korisnickoIme);
        clanskeKarte.add(karta);
    }
    
    public void obrisiClanskuKartu(int id) {
        ClanskaKarta karta = nadjiClanskuKartu(id);
        if (karta != null) {
            clanskeKarte.remove(karta);
        }
    }
    
    public ClanskaKarta nadjiClanskuKartu(int id) {
        for (ClanskaKarta karta : clanskeKarte) {
            if (karta.getId() == id) {
                return karta;
            }
        }
        return null;
    }
    
    public ClanskaKarta nadjiClanskuKartuPoKorisniku(String korisnickoIme) {
        for (ClanskaKarta karta : clanskeKarte) {
            if (karta.getKorisnickoIme().equals(korisnickoIme)) {
                return karta;
            }
        }
        return null;
    }
    
    public int generisiNoviId() {
        int maxId = 0;
        for (ClanskaKarta karta : clanskeKarte) {
            if (karta.getId() > maxId) {
                maxId = karta.getId();
            }
        }
        return maxId + 1;
    }
    
    public void ucitaj() {
        try {
            
            BufferedReader br = new BufferedReader(new FileReader(fileClanskaKarta));
            String s;
            while ((s = br.readLine()) != null) {
                String[] delovi = s.split("\\|");
                if (delovi.length != 3) {
                    System.out.println("Neispravan broj polja u liniji: " + s);
                    continue;
                }
                
                int id = Integer.parseInt(delovi[0]);
                String korisnickoIme = delovi[1];
                LocalDate datum = LocalDate.parse(delovi[2], formatter);
                
                ClanskaKarta karta = new ClanskaKarta(id, korisnickoIme, datum);
                clanskeKarte.add(karta);
            }
            br.close();
        } catch(Exception ex) {
            System.out.println("Greška pri učitavanju članskih karti: " + ex.getMessage());
        }
    }
    
    public void sacuvaj() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileClanskaKarta));
            
            for (ClanskaKarta karta : clanskeKarte) {
                bw.write(karta.toString() + "\n");
            }
            
            bw.close();
        } catch(Exception ex) {
            System.out.println("Greska pri cuvanju clanskih karti: " + ex.getMessage());
        }
    }
}