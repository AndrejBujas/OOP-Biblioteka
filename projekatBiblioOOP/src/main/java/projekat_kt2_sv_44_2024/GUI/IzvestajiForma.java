package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class IzvestajiForma extends JFrame {
    private AdministratorManager am;
    private BibliotekarManager bm;
    private ClanManager cm;
    private KnjigaManager km;
    private RezervacijaManager rm;
    private CenovnikManager cvm;
    private IzvestajManager im;
    
    public IzvestajiForma(AdministratorManager am, BibliotekarManager bm, ClanManager cm,
                         KnjigaManager km, RezervacijaManager rm, CenovnikManager cvm) {
        this.am = am;
        this.bm = bm;
        this.cm = cm;
        this.km = km;
        this.rm = rm;
        this.cvm = cvm;
        this.im = new IzvestajManager();
        
        setTitle("Izveštaji");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
        
        JPanel menuPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JButton btnPrihodiRashodi = new JButton("Prihodi i Rashodi");
        JButton btnRezervacijePoStatusu = new JButton("Rezervacije po Statusu");
        JButton btnStatistikaKnjige = new JButton("Statistika Knjige");
        JButton btnUkupniPrihodi = new JButton("Ukupni Prihodi");
        JButton btnPrihodiPoKategorijama = new JButton("Prihodi po Kategorijama");
        
        btnPrihodiRashodi.addActionListener(e -> prikaziPrihodiRashodi());
        btnRezervacijePoStatusu.addActionListener(e -> prikaziRezervacijePoStatusu());
        btnStatistikaKnjige.addActionListener(e -> prikaziStatistikuKnjige());
        btnUkupniPrihodi.addActionListener(e -> prikaziUkupnePrihode());
        btnPrihodiPoKategorijama.addActionListener(e -> prikaziPrihodePoKategorijama());
        
        menuPanel.add(btnPrihodiRashodi);
        menuPanel.add(btnRezervacijePoStatusu);
        menuPanel.add(btnStatistikaKnjige);
        menuPanel.add(btnUkupniPrihodi);
        menuPanel.add(btnPrihodiPoKategorijama);
        
        add(menuPanel, BorderLayout.NORTH);
        

    }
    
    private void prikaziPrihodiRashodi() {
        String odStr = JOptionPane.showInputDialog(this, "Datum od (dd-MM-yyyy):");
        String doStr = JOptionPane.showInputDialog(this, "Datum do (dd-MM-yyyy):");
        
        if (odStr == null || doStr == null) return;
        
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate datumOd = LocalDate.parse(odStr, fmt);
            LocalDate datumDo = LocalDate.parse(doStr, fmt);
            
            IzvestajManager.PrihodiRashodi izvestaj = im.izvestajPrihodiRashodi(
            		datumOd, datumDo, rm, cm, am, bm, cvm);
            
            StringBuilder sb = new StringBuilder();
            sb.append("IZVEŠTAJ PRIHODA I RASHODA\n");
            sb.append("Period: ").append(odStr).append(" - ").append(doStr).append("\n\n");
            sb.append("PRIHODI:\n");
            sb.append(String.format("  Članarine: %.2f RSD\n", izvestaj.clanarinePrihod));
            sb.append(String.format("  Dodatne usluge: %.2f RSD\n", izvestaj.uslugePrihod));
            sb.append(String.format("  Kazne: %.2f RSD\n", izvestaj.kaznePrihod));
            sb.append(String.format("  UKUPNO PRIHODI: %.2f RSD\n\n", izvestaj.ukupniPrihodi));
            sb.append("RASHODI:\n");
            sb.append(String.format("  Plate zaposlenih: %.2f RSD\n", izvestaj.plataRashod));
            sb.append(String.format("  UKUPNO RASHODI: %.2f RSD\n\n", izvestaj.ukupniRashodi));
            sb.append(String.format("NETO: %.2f RSD", izvestaj.neto()));
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            
            JDialog dialog = new JDialog(this, "Prihodi i Rashodi", true);
            dialog.add(new JScrollPane(textArea));
            dialog.setSize(500, 400);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
    
    private void prikaziRezervacijePoStatusu() {
        String odStr = JOptionPane.showInputDialog(this, "Datum od (dd-MM-yyyy):");
        String doStr = JOptionPane.showInputDialog(this, "Datum do (dd-MM-yyyy):");
        
        if (odStr == null || doStr == null) return;
        
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate od = LocalDate.parse(odStr, fmt);
            LocalDate datumDo = LocalDate.parse(doStr, fmt);
            
            Map<Rezervacija.StatusRezervacije, Integer> mapa = im.brojRezervacijaPoStatusu(od, datumDo, rm);
            
            StringBuilder sb = new StringBuilder();
            sb.append("REZERVACIJE PO STATUSU\n");
            sb.append("Period: ").append(odStr).append(" - ").append(doStr).append("\n\n");
            
            for (Map.Entry<Rezervacija.StatusRezervacije, Integer> entry : mapa.entrySet()) {
                sb.append(String.format("%-20s: %d\n", entry.getKey().toString(), entry.getValue()));
            }
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            
            JDialog dialog = new JDialog(this, "Rezervacije po Statusu", true);
            dialog.add(new JScrollPane(textArea));
            dialog.setSize(400, 300);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
    
    private void prikaziStatistikuKnjige() {
        String knjigaIdStr = JOptionPane.showInputDialog(this, "ID Knjige:");
        String odStr = JOptionPane.showInputDialog(this, "Datum od (dd-MM-yyyy):");
        String doStr = JOptionPane.showInputDialog(this, "Datum do (dd-MM-yyyy):");
        
        if (knjigaIdStr == null || odStr == null || doStr == null) return;
        
        try {
            int knjigaId = Integer.parseInt(knjigaIdStr);
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate od = LocalDate.parse(odStr, fmt);
            LocalDate datumDo = LocalDate.parse(doStr, fmt);
            
            IzvestajManager.StatistikaKnjige stats = im.statistikaKnjige(knjigaId, od, datumDo, km, rm);
            
            if (stats == null) {
                JOptionPane.showMessageDialog(this, "Knjiga ne postoji!");
                return;
            }
            
            StringBuilder sb = new StringBuilder();
            sb.append("STATISTIKA KNJIGE\n");
            sb.append("Period: ").append(odStr).append(" - ").append(doStr).append("\n\n");
            sb.append("Naslov: ").append(stats.naslov).append("\n");
            sb.append("Autor: ").append(stats.autor).append("\n");
            sb.append("Žanr: ").append(stats.zanr).append("\n\n");
            sb.append("Broj rezervacija: ").append(stats.brojRezervacija).append("\n");
            sb.append("Broj iznajmljivanja: ").append(stats.brojIznajmljivanja).append("\n");
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            
            JDialog dialog = new JDialog(this, "Statistika Knjige", true);
            dialog.add(new JScrollPane(textArea));
            dialog.setSize(400, 300);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
    
    private void prikaziUkupnePrihode() {
        String odStr = JOptionPane.showInputDialog(this, "Datum od (dd-MM-yyyy):");
        String doStr = JOptionPane.showInputDialog(this, "Datum do (dd-MM-yyyy):");
        
        if (odStr == null || doStr == null) return;
        
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate od = LocalDate.parse(odStr, fmt);
            LocalDate datumDo = LocalDate.parse(doStr, fmt);
            
            double ukupno = im.ukupniPrihodi(od, datumDo, rm, cm, cvm.getCenovnik());
            
            JOptionPane.showMessageDialog(this, 
                String.format("Ukupni prihodi za period:\n%s - %s\n\n%.2f RSD", 
                odStr, doStr, ukupno));
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
    
    private void prikaziPrihodePoKategorijama() {
        String odStr = JOptionPane.showInputDialog(this, "Datum od (dd-MM-yyyy):");
        String doStr = JOptionPane.showInputDialog(this, "Datum do (dd-MM-yyyy):");
        
        if (odStr == null || doStr == null) return;
        
        try {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate od = LocalDate.parse(odStr, fmt);
            LocalDate datumDo = LocalDate.parse(doStr, fmt);
            
            Map<String, Double> mapa = im.prihodiPoKategorijama(od, datumDo, rm, cm, cvm.getCenovnik());
            
            StringBuilder sb = new StringBuilder();
            sb.append("PRIHODI PO KATEGORIJAMA ČLANOVA\n");
            sb.append("Period: ").append(odStr).append(" - ").append(doStr).append("\n\n");
            
            double ukupno = 0;
            for (Map.Entry<String, Double> entry : mapa.entrySet()) {
                sb.append(String.format("%-15s: %.2f RSD\n", entry.getKey(), entry.getValue()));
                ukupno += entry.getValue();
            }
            sb.append(String.format("\nUKUPNO: %.2f RSD", ukupno));
            
            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
            
            JDialog dialog = new JDialog(this, "Prihodi po Kategorijama", true);
            dialog.add(new JScrollPane(textArea));
            dialog.setSize(450, 350);
            dialog.setLocationRelativeTo(this);
            dialog.setVisible(true);
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
}