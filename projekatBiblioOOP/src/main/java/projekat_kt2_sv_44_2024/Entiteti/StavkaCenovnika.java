package projekat_kt2_sv_44_2024.Entiteti;

public class StavkaCenovnika {
    private Usluga usluga;
    private double osnovnaCena;
    private double popust;      
    private double porez;       
    
    public StavkaCenovnika(Usluga usluga, double osnovnaCena, double popust, double porez) {
        this.usluga = usluga;
        this.osnovnaCena = osnovnaCena;
        this.popust = popust;
        this.porez = porez;
    }
    

    public double izracunajKonacnuCenu() {
        double cenaPopust = osnovnaCena - (osnovnaCena * popust / 100);
        double konacnaCena = cenaPopust * (1 + porez / 100);
        return konacnaCena;
    }
    



    public Usluga getUsluga() { return usluga; }
    public void setUsluga(Usluga usluga) { this.usluga = usluga; }
    
    public double getOsnovnaCena() { return osnovnaCena; }
    public void setOsnovnaCena(double osnovnaCena) { this.osnovnaCena = osnovnaCena; }
    
    public double getPopust() { return popust; }
    public void setPopust(double popust) { this.popust = popust; }
    
    public double getPorez() { return porez; }
    public void setPorez(double porez) { this.porez = porez; }
    
    @Override
    public String toString() {
        return usluga.getSifra() + "|" + 
               String.format("%.2f", osnovnaCena) + "|" + 
               String.format("%.2f", popust) + "|" + 
               String.format("%.2f", porez);
    }
}