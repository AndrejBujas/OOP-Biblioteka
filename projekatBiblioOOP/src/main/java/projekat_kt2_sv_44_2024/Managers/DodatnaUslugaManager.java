//package projekat_kt2_sv_44_2024.Managers;
//
//import java.io.*;
//import java.util.ArrayList;
//import projekat_kt2_sv_44_2024.Entiteti.DodatnaUsluga;
//
//public class DodatnaUslugaManager {
//    private ArrayList<DodatnaUsluga> dodatneUsluge;
//    private String fileDodatnaUsluga;
//    
//    public DodatnaUslugaManager(String fileDodatnaUsluga) {
//        this.fileDodatnaUsluga = fileDodatnaUsluga;
//        this.dodatneUsluge = new ArrayList<>();
//    }
//    
//    public ArrayList<DodatnaUsluga> getDodatneUsluge() { 
//        return dodatneUsluge; 
//    }
//    
//    public void dodajDodatnuUslugu(int id, String naziv, double cena, String tip) {
//        DodatnaUsluga usluga = new DodatnaUsluga(id, naziv, cena, tip);
//        dodatneUsluge.add(usluga);
//    }
//    
//    public void obrisiDodatnuUslugu(int id) {
//        DodatnaUsluga usluga = nadjiDodatnuUslugu(id);
//        if (usluga != null) {
//            dodatneUsluge.remove(usluga);
//        }
//    }
//    
//    public void izmeniDodatnuUslugu(int id, String naziv, double cena, String tip) {
//        DodatnaUsluga usluga = nadjiDodatnuUslugu(id);
//        if (usluga != null) {
//            usluga.setNaziv(naziv);
//            usluga.setCena(cena);
//            usluga.setTip(tip);
//        }
//    }
//    
//    public DodatnaUsluga nadjiDodatnuUslugu(int id) {
//        for (DodatnaUsluga usluga : dodatneUsluge) {
//            if (usluga.getId() == id) {
//                return usluga;
//            }
//        }
//        return null;
//    }
//    
//    public void ucitaj() {
//        try {
//            File file = new File(fileDodatnaUsluga);
//            if (!file.exists()) {
//                file.getParentFile().mkdirs();
//                file.createNewFile();
//                return;
//            }
//            
//            BufferedReader br = new BufferedReader(new FileReader(file));
//            String s;
//            while ((s = br.readLine()) != null) {
//                String[] delovi = s.split("\\|");
//                if (delovi.length != 4) {
//                    System.out.println("Neispravan broj polja u liniji: " + s);
//                    continue;
//                }
//                
//                dodajDodatnuUslugu(Integer.parseInt(delovi[0]), delovi[1], 
//                                  Double.parseDouble(delovi[2]), delovi[3]);
//            }
//            br.close();
//        } catch(Exception ex) {
//            System.out.println("Greška pri učitavanju dodatnih usluga: " + ex.getMessage());
//        }
//    }
//    
//    public void sacuvaj() {
//        try {
//            File file = new File(fileDodatnaUsluga);
//            file.getParentFile().mkdirs();
//            
//            BufferedWriter bw = new BufferedWriter(new FileWriter(file));
//            for (DodatnaUsluga usluga : dodatneUsluge) {
//                bw.write(usluga.toString() + "\n");
//            }
//            bw.close();
//        } catch(Exception ex) {
//            System.out.println("Greška pri čuvanju dodatnih usluga: " + ex.getMessage());
//        }
//    }
//}