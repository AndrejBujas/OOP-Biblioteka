package projekat_kt2_sv_44_2024.Managers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class IzvestajManager {
    
    
    public static class PrihodiRashodi {
        public double ukupniPrihodi;
        public double ukupniRashodi;
        public double clanarinePrihod;
        public double uslugePrihod;
        public double kaznePrihod;
        public double plataRashod;
        
        public double neto() {
            return ukupniPrihodi - ukupniRashodi;
        }
    }
    
    public PrihodiRashodi izvestajPrihodiRashodi(LocalDate datumOd, LocalDate datumDo, 
                                                 RezervacijaManager rm,
                                                 ClanManager cm,
                                                 AdministratorManager am,
                                                 BibliotekarManager bm,
                                                 CenovnikManager cenovnikManager) {
        PrihodiRashodi izvestaj = new PrihodiRashodi();
        Cenovnik cenovnik = cenovnikManager.getCenovnik();
        
        for (Clan clan : cm.getClanovi()) {
            LocalDate datumPocetka = clan.getClanarina().getDatumPocetka();
            if (!datumPocetka.isBefore(datumOd) && !datumPocetka.isAfter(datumDo)) {
                int cena = cenovnik.getCenaClanarine(clan.getClanarina().getTip(), 
                                                     clan.getKategorija());
                izvestaj.clanarinePrihod += cena;
            }
        }
        
        
        for (Rezervacija r : rm.getRezervacije()) {
            if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                izvestaj.uslugePrihod += r.getCenaUsluga();
                izvestaj.kaznePrihod += r.getKazna();
            }
        }
        
        
        long meseci = java.time.temporal.ChronoUnit.MONTHS.between(datumOd, datumDo) + 1;
        for (Administrator admin : am.getAdministratori()) {
            izvestaj.plataRashod += admin.getPlata() * meseci;
        }
        for (Bibliotekar bibl : bm.getBibliotekari()) {
            izvestaj.plataRashod += bibl.getPlata() * meseci;
        }
        
        izvestaj.ukupniPrihodi = izvestaj.clanarinePrihod + izvestaj.uslugePrihod + 
                                 izvestaj.kaznePrihod;
        izvestaj.ukupniRashodi = izvestaj.plataRashod;
        
        return izvestaj;
    }
    
    
    public Map<String, Integer> brojIzdavanjaPoBliotekaru(LocalDate datumOd, LocalDate datumDo, 
                                                           RezervacijaManager rm) {
        Map<String, Integer> mapa = new HashMap<>();
        
        for (Rezervacija r : rm.getRezervacije()) {
            if (r.getStatus() == Rezervacija.StatusRezervacije.POTVRDJENA) {
                if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                    String bibliotekar = "Bibliotekar"; // TODO: dodati polje u Rezervacija
                    mapa.put(bibliotekar, mapa.getOrDefault(bibliotekar, 0) + 1);
                }
            }
        }
        
        return mapa;
    }
    
    
    public Map<Rezervacija.StatusRezervacije, Integer> brojRezervacijaPoStatusu(LocalDate datumOd, LocalDate datumDo,
                                                                     RezervacijaManager rm) {
        Map<Rezervacija.StatusRezervacije, Integer> mapa = new HashMap<>();
        
        for (Rezervacija.StatusRezervacije status : Rezervacija.StatusRezervacije.values()) {
            mapa.put(status, 0);
        }
        
        for (Rezervacija r : rm.getRezervacije()) {
            if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                mapa.put(r.getStatus(), mapa.get(r.getStatus()) + 1);
            }
        }
        
        return mapa;
    }
    
    
    public static class StatistikaKnjige {
        public String naslov;
        public String autor;
        public String zanr;
        public int brojIznajmljivanja;
        public int brojRezervacija;
    }
    
    public StatistikaKnjige statistikaKnjige(int knjigaId, LocalDate datumOd, LocalDate datumDo,
                                             KnjigaManager km, RezervacijaManager rm) {
        Knjiga knjiga = km.nadjiKnjiguPoId(knjigaId);
        if (knjiga == null) return null;
        
        StatistikaKnjige stats = new StatistikaKnjige();
        stats.naslov = knjiga.getNaslov();
        stats.autor = knjiga.getAutor();
        stats.zanr = knjiga.getZanr().getNaziv();
        stats.brojIznajmljivanja = 0;
        stats.brojRezervacija = 0;
        
        for (Rezervacija r : rm.getRezervacije()) {
            if (r.getKnjigaId() == knjigaId) {
                if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                    stats.brojRezervacija++;
                    if (r.getStatus() == Rezervacija.StatusRezervacije.POTVRDJENA) {
                        stats.brojIznajmljivanja++;
                    }
                }
            }
        }
        
        return stats;
    }
    
    
    public double ukupniPrihodi(LocalDate datumOd, LocalDate datumDo, RezervacijaManager rm,
                               ClanManager cm, Cenovnik cenovnik) {
        double ukupno = 0.0;
        
       
        for (Clan clan : cm.getClanovi()) {
            LocalDate datumPocetka = clan.getClanarina().getDatumPocetka();
            if (!datumPocetka.isBefore(datumOd) && !datumPocetka.isAfter(datumDo)) {
                int cena = cenovnik.getCenaClanarine(clan.getClanarina().getTip(), 
                                                     clan.getKategorija());
                ukupno += cena;
            }
        }
        
        
        for (Rezervacija r : rm.getRezervacije()) {
            if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                ukupno += r.getCenaUsluga() + r.getKazna();
            }
        }
        
        return ukupno;
    }
    
    //  za chart
    public Map<String, Double> prihodiPoKategorijama(LocalDate datumOd, LocalDate datumDo,
                                                     RezervacijaManager rm,
                                                     ClanManager cm,
                                                     Cenovnik cenovnik) {
        Map<String, Double> mapa = new HashMap<>();
        mapa.put("DETE", 0.0);
        mapa.put("UCENIK", 0.0);
        mapa.put("STUDENT", 0.0);
        mapa.put("PENZIONER", 0.0);
        mapa.put("OSTALI", 0.0);
        
        
        for (Clan clan : cm.getClanovi()) {
            LocalDate datumPocetka = clan.getClanarina().getDatumPocetka();
            if (!datumPocetka.isBefore(datumOd) && !datumPocetka.isAfter(datumDo)) {
                int cena = cenovnik.getCenaClanarine(clan.getClanarina().getTip(), 
                                                     clan.getKategorija());
                String kategorija = clan.getKategorija();
                if (kategorija == null || kategorija.isEmpty()) {
                    kategorija = "OSTALI";
                }
                mapa.put(kategorija.toUpperCase(), 
                        mapa.getOrDefault(kategorija.toUpperCase(), 0.0) + cena);
            }
        }
        
        // Usluge i kazne po kategorijama
        for (Rezervacija r : rm.getRezervacije()) {
            if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                Clan clan = cm.nadjiClana(r.getClan());
                if (clan != null) {
                    String kategorija = clan.getKategorija();
                    if (kategorija == null || kategorija.isEmpty()) {
                        kategorija = "OSTALI";
                    }
                    double prihod = r.getCenaUsluga() + r.getKazna();
                    mapa.put(kategorija.toUpperCase(), 
                            mapa.getOrDefault(kategorija.toUpperCase(), 0.0) + prihod);
                }
            }
        }
        
        return mapa;
    }
}