package projekat_kt2_sv_44_2024.Entiteti;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class Clanarina {
	
    public enum TipClanarine {
        MESECNA,
        GODISNJA;
        
        public static TipClanarine fromString(String tip) {
            try {
                return TipClanarine.valueOf(tip.toUpperCase());
            } catch (IllegalArgumentException e) {
                return MESECNA;
            }
        }
    }
	
    private TipClanarine tip;             
    private LocalDate datumPocetka;
    private LocalDate datumIsteka;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public Clanarina(TipClanarine tip) {
    	this.tip = tip;
    	datumPocetka = LocalDate.now();
    	if (tip == TipClanarine.GODISNJA) {
    		datumIsteka = LocalDate.now().plusYears(1);
    	}
    	else {
    		datumIsteka = LocalDate.now().plusMonths(1);
    	}
    	
    }
    public Clanarina(TipClanarine tip, LocalDate datumPocetka, LocalDate datumIsteka) {
    	this.tip = tip;
    	this.datumPocetka = datumPocetka;
    	this.datumIsteka = datumIsteka;
    }
    

    public boolean isVazeca() {
        return !LocalDate.now().isAfter(datumIsteka);
    }
    
    public void produzClananrinu() {
        LocalDate noviPocetak;
        
        if (LocalDate.now().isBefore(datumIsteka) || LocalDate.now().isEqual(datumIsteka)) {
            noviPocetak = datumIsteka;  
        } else {
            
            noviPocetak = LocalDate.now();
        }
        
        if (tip == TipClanarine.GODISNJA) {
            datumIsteka = noviPocetak.plusYears(1);
        } else {
            datumIsteka = noviPocetak.plusMonths(1);
        }
        datumPocetka = noviPocetak;
    }

    public TipClanarine getTip() { return tip; }
    public void setTip(TipClanarine tip) { this.tip = tip; }

    public LocalDate getDatumPocetka() { return datumPocetka; }
    public void setDatumPocetka(LocalDate d) { this.datumPocetka = d; }

    public LocalDate getDatumIsteka() { return datumIsteka; }
    public void setDatumIsteka(LocalDate d) { this.datumIsteka = d; }
    
    @Override
    public String toString() {
        return datumPocetka.format(formatter) + "|" + datumIsteka.format(formatter);
    }

}
