package projekat_kt2_sv_44_2024.Entiteti;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Cenovnik {
    private String naziv;
    private LocalDate datumPocetka;
    private LocalDate datumKraja;
    private ArrayList<StavkaCenovnika> stavke;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public Cenovnik(String naziv, String datumPocetka, String datumKraja) {
        this.naziv = naziv;
        this.datumPocetka = LocalDate.parse(datumPocetka, formatter);
        this.datumKraja = LocalDate.parse(datumKraja, formatter);
        this.stavke = new ArrayList<>();
    }
    
   
    public void dodajStavku(StavkaCenovnika stavka) {
        stavke.add(stavka);
    }
 
    public void ukloniStavku(String sifraUsluge) {
        stavke.removeIf(stavka -> stavka.getUsluga().getSifra().equals(sifraUsluge));
    }

    public StavkaCenovnika pronadjiStavku(String sifraUsluge) {
        for (StavkaCenovnika stavka : stavke) {
            if (stavka.getUsluga().getSifra().equals(sifraUsluge)) {
                return stavka;
            }
        }
        return null;
    }
    

    public double getCenaUsluge(String sifraUsluge) {
        StavkaCenovnika stavka = pronadjiStavku(sifraUsluge);
        if (stavka != null) {
            return stavka.izracunajKonacnuCenu();
        }
        return 0.0;
    }

    public ArrayList<StavkaCenovnika> getStavkePoKategoriji(Usluga.KategorijaUsluge kategorija) {
        ArrayList<StavkaCenovnika> rezultat = new ArrayList<>();
        for (StavkaCenovnika stavka : stavke) {
            if (stavka.getUsluga().getKategorija() == kategorija) {
                rezultat.add(stavka);
            }
        }
        return rezultat;
    }
    

    public boolean isVazeci() {
        LocalDate danas = LocalDate.now();
        return !danas.isBefore(datumPocetka) && !danas.isAfter(datumKraja);
    }
    
    public int getPrioritetnoPreuzimanje() {
        return (int) getCenaUsluge("PRI_PREUZ");
    }
    

    public int getPrioritetnoVracanje() {
        return (int) getCenaUsluge("PRI_VRAC");
    }
    

    public int getProduzenoZadrzavanje() {
        return (int) getCenaUsluge("PROD_ZAD");
    }

    public int getKaznaPoDanu() {
        return (int) getCenaUsluge("KAZNA_DAN");
    }

    public int getClanarinaMesec() {
        return (int) getCenaUsluge("CLAN_MES");
    }

    public int getClanarinaGod() {
        return (int) getCenaUsluge("CLAN_GOD");
    }
    
    public int getPopustPoKategoriji(String kategorija) {
        if (kategorija == null || kategorija.isEmpty()) return 0;
        
        switch (kategorija.toUpperCase()) {
            case "DETE": return 25;
            case "UCENIK": return 20;
            case "STUDENT": return 15;
            case "PENZIONER": return 10;
            default: return 0;
        }
    }
    
    public int getCenaClanarine(Clanarina.TipClanarine tip, String kategorija) {
        int bazna = (tip == Clanarina.TipClanarine.GODISNJA) ? getClanarinaGod() : getClanarinaMesec();
        int popust = getPopustPoKategoriji(kategorija);
        return bazna - (bazna * popust / 100);
    }
    
    
    
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    
    public LocalDate getDatumPocetka() { return datumPocetka; }
    public void setDatumPocetka(String datum) { 
        this.datumPocetka = LocalDate.parse(datum, formatter); 
    }
    
    public LocalDate getDatumKraja() { return datumKraja; }
    public void setDatumKraja(String datum) { 
        this.datumKraja = LocalDate.parse(datum, formatter); 
    }
    
    public ArrayList<StavkaCenovnika> getStavke() { return stavke; }
    
    @Override
    public String toString() {
        return naziv + "|" + datumPocetka.format(formatter) + "|" + datumKraja.format(formatter);
    }
}