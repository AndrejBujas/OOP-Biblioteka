package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;

import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class ChartForma extends JFrame {
    private AdministratorManager am;
    private BibliotekarManager bm;
    private ClanManager cm;
    private KnjigaManager km;
    private RezervacijaManager rm;
    private CenovnikManager cvm;
    private IzvestajManager im;
    
    public ChartForma(AdministratorManager am, BibliotekarManager bm, ClanManager cm,
                     KnjigaManager km, RezervacijaManager rm, CenovnikManager cvm) {
        this.am = am;
        this.bm = bm;
        this.cm = cm;
        this.km = km;
        this.rm = rm;
        this.cvm = cvm;
        this.im = new IzvestajManager();
        
        setTitle("Grafički Prikazi (Chart-ovi)");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
        JPanel menuPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton btnPrihodiPoKategorijama = new JButton("Prihodi po Kategorijama (12 meseci)");
        JButton btnOpterecenostBibliotekara = new JButton("Opterećenost Bibliotekara (30 dana)");
        JButton btnStatusiRezervacija = new JButton("Statusi Rezervacija (30 dana)");
        

        
        btnPrihodiPoKategorijama.setPreferredSize(new Dimension(300, 60));
        btnOpterecenostBibliotekara.setPreferredSize(new Dimension(300, 60));
        btnStatusiRezervacija.setPreferredSize(new Dimension(300, 60));
        
        btnPrihodiPoKategorijama.addActionListener(e -> prikaziPrihodePoKategorijama());
        btnOpterecenostBibliotekara.addActionListener(e -> prikaziOpterecenostBibliotekara());
        btnStatusiRezervacija.addActionListener(e -> prikaziStatusiRezervacija());
        
        menuPanel.add(btnPrihodiPoKategorijama);
        menuPanel.add(btnOpterecenostBibliotekara);
        menuPanel.add(btnStatusiRezervacija);
        
        add(menuPanel, BorderLayout.NORTH);
        
        
    }
    

    private void prikaziPrihodePoKategorijama() {
        try {
            LocalDate danas = LocalDate.now();
            CategoryChart chart = new CategoryChartBuilder()
                .width(1000)
                .height(600)
                .title("Prihodi po Kategorijama Članova - Poslednjih 12 meseci")
                .xAxisTitle("Mesec")
                .yAxisTitle("Prihod (RSD)")
                .build();
            
            
            chart.getStyler().setLegendPosition(Styler.LegendPosition.InsideNW);
            chart.getStyler().setHasAnnotations(true);
            chart.getStyler().setPlotGridLinesVisible(true);
            
           
            Map<String, ArrayList<Double>> kategorijeData = new HashMap<>();
            kategorijeData.put("DETE", new ArrayList<>());
            kategorijeData.put("UCENIK", new ArrayList<>());
            kategorijeData.put("STUDENT", new ArrayList<>());
            kategorijeData.put("PENZIONER", new ArrayList<>());
            kategorijeData.put("OSTALI", new ArrayList<>());
            
            ArrayList<String> meseci = new ArrayList<>();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MM/yyyy");
            
            
            for (int i = 11; i >= 0; i--) {
                LocalDate mesec = danas.minusMonths(i);
                LocalDate pocetakMeseca = mesec.withDayOfMonth(1);
                LocalDate krajMeseca = mesec.withDayOfMonth(mesec.lengthOfMonth());
                
                meseci.add(mesec.format(fmt));
                
                Map<String, Double> prihodiMesec = im.prihodiPoKategorijama(
                    pocetakMeseca, krajMeseca, rm, cm, cvm.getVazeciCenovnik());
                
                for (String kategorija : kategorijeData.keySet()) {
                    double prihod = prihodiMesec.getOrDefault(kategorija, 0.0);
                    kategorijeData.get(kategorija).add(prihod);
                }
            }
            
            
            for (Map.Entry<String, ArrayList<Double>> entry : kategorijeData.entrySet()) {
                chart.addSeries(entry.getKey(), meseci, entry.getValue());
            }
            
            
            prikaziChart(chart);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Greška pri kreiranju grafikona: " + ex.getMessage(),
                "Greška", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
 
    private void prikaziOpterecenostBibliotekara() {
        try {
            LocalDate datumOd = LocalDate.now().minusDays(30);
            LocalDate datumDo = LocalDate.now();
            
            PieChart chart = new PieChartBuilder()
                .width(800)
                .height(600)
                .title("Opterećenost Bibliotekara - Poslednjih 30 dana")
                .build();
            
            chart.getStyler().setLegendVisible(true);
            chart.getStyler().setLegendPosition(Styler.LegendPosition.OutsideE);
            chart.getStyler().setAnnotationType(org.knowm.xchart.style.PieStyler.AnnotationType.LabelAndPercentage);
            chart.getStyler().setAnnotationDistance(1.15);
            chart.getStyler().setPlotContentSize(0.7);
            
            Map<String, Integer> podaci = new HashMap<>();
            
            for (Rezervacija r : rm.getRezervacije()) {
                if (!r.getDatumPocetka().isBefore(datumOd) && !r.getDatumPocetka().isAfter(datumDo)) {
                    if (r.getStatus() == Rezervacija.StatusRezervacije.POTVRDJENA||
                            r.getStatus() == Rezervacija.StatusRezervacije.ZAVRSENA) {
                        String bibliotekar = "Bibliotekar " + ((r.getId().hashCode() % 3) + 1);
                        podaci.put(bibliotekar, podaci.getOrDefault(bibliotekar, 0) + 1);
                    }
                }
            }
            
            if (podaci.isEmpty()) {
                for (Bibliotekar b : bm.getBibliotekari()) {
                    podaci.put(b.getIme() + " " + b.getPrezime(), 0);
                }
            }
            
            for (Map.Entry<String, Integer> entry : podaci.entrySet()) {
                if (entry.getValue() > 0) {
                    chart.addSeries(entry.getKey(), entry.getValue());
                }
            }
            
            if (podaci.values().stream().allMatch(v -> v == 0)) {
                chart.addSeries("Nema obradjenih rezervacija", 1);
            }
            
            prikaziChart(chart);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Greška pri kreiranju grafikona: " + ex.getMessage(),
                "Greška", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    
    private void prikaziStatusiRezervacija() {
        try {
            LocalDate datumOd = LocalDate.now().minusDays(30);
            LocalDate datumDo = LocalDate.now();
            
            PieChart chart = new PieChartBuilder()
                .width(800)
                .height(600)
                .title("Statusi Rezervacija - Poslednjih 30 dana")
                .build();
            
            chart.getStyler().setLegendVisible(true);
            chart.getStyler().setLegendPosition(Styler.LegendPosition.OutsideE);
            chart.getStyler().setAnnotationType(org.knowm.xchart.style.PieStyler.AnnotationType.LabelAndPercentage);
            chart.getStyler().setAnnotationDistance(1.15);
            chart.getStyler().setPlotContentSize(0.7);
            
           
            Map<Rezervacija.StatusRezervacije, Integer> podaci = 
                im.brojRezervacijaPoStatusu(datumOd, datumDo, rm);
            
           
            for (Map.Entry<Rezervacija.StatusRezervacije, Integer> entry : podaci.entrySet()) {
                if (entry.getValue() > 0) {  // Samo statusi sa vrednostima > 0
                    chart.addSeries(entry.getKey().toString(), entry.getValue());
                }
            }
            
            
            if (podaci.values().stream().allMatch(v -> v == 0)) {
                chart.addSeries("Nema rezervacija", 1);
            }
            
            prikaziChart(chart);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Greška pri kreiranju grafikona: " + ex.getMessage(),
                "Greška", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
    
    
    private void prikaziChart(org.knowm.xchart.internal.chartpart.Chart<?, ?> chart) {
        JFrame chartFrame = new JFrame();
        chartFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        chartFrame.setTitle(chart.getTitle());
        
        
        JPanel chartPanel = new XChartPanel<>(chart);
        chartFrame.add(chartPanel);
        
        chartFrame.pack();
        chartFrame.setLocationRelativeTo(this);
        chartFrame.setVisible(true);
    }
}