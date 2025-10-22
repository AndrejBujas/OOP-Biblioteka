package projekat_kt2_sv_44_2024.Entiteti;

public class Knjiga {
	
	public enum StatusKnjige {
        DOSTUPNA,
        IZDATA;
        
        public static StatusKnjige fromString(String status) {
            try {
                return StatusKnjige.valueOf(status.toUpperCase());
            } catch (IllegalArgumentException e) {
                return DOSTUPNA;
            }
        }
    }
	
	private int id;
    private String naslov;
    private String autor;
    private Zanr zanr;
    private StatusKnjige status;
    
    public Knjiga(int id,String naslov, String autor, Zanr zanr, StatusKnjige status) {
    	this.id = id;
    	this.naslov = naslov;
    	this.autor = autor;
    	this.zanr = zanr;
    	this.status = status;
    }
    
    public int getId() {return id;}
    public void setId(int id) {this.id = id;}
    
    public String getNaslov() { return naslov; }
    public void setNaslov(String n) { this.naslov = n; }

    public String getAutor() { return autor; }
    public void setAutor(String a) { this.autor = a; }
    

    public Zanr getZanr() { return zanr; }
    public void setZanr(Zanr z) { this.zanr = z; }
    
    public StatusKnjige getStatus() { return status; }
    public void setStatus(StatusKnjige status) { this.status = status; }
    
    public String toString() {return Integer.toString(id) +"|"+ naslov+ "|" + autor +  "|" + zanr.naziv + "|" + status.name();}
    

}
