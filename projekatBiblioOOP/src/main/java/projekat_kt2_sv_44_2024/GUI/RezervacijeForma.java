package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class RezervacijeForma extends JFrame {
    private RezervacijaManager rm;
    private KnjigaManager km;
    private ClanManager cm;
    private CenovnikManager cvm;
    private String uloga;
    private String korisnickoIme;
    
    private JTable table;
    private DefaultTableModel tableModel;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public RezervacijeForma(RezervacijaManager rm, KnjigaManager km, ClanManager cm,
                           CenovnikManager cvm, String uloga, String korisnickoIme) {
        this.rm = rm;
        this.km = km;
        this.cm = cm;
        this.cvm = cvm;
        this.uloga = uloga;
        this.korisnickoIme = korisnickoIme;
        
        setTitle("Upravljanje Rezervacijama");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
        ucitajPodatke();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
        
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoPanel.add(new JLabel("Rezervacije u sistemu"));
        add(infoPanel, BorderLayout.NORTH);
        
        
        String[] kolone = {"ID", "Knjiga ID", "Član", "Datum Od", "Datum Do", 
                          "Status", "Cena Usluga", "Kazna"};
        tableModel = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        
        
        JPanel dugmadPanel = new JPanel(new FlowLayout());
        
        if (uloga.equals("Administrator") || uloga.equals("Bibliotekar")) {
            JButton btnPotvrdi = new JButton("Potvrdi Rezervaciju");
            JButton btnOdbij = new JButton("Odbij Rezervaciju");
            JButton btnOdbijIstekle = new JButton("Odbij Istekle");
            
            btnPotvrdi.addActionListener(e -> potvrdiRezervaciju());
            btnOdbij.addActionListener(e -> odbijRezervaciju());
            btnOdbijIstekle.addActionListener(e -> odbijIstekle());
            
            dugmadPanel.add(btnPotvrdi);
            dugmadPanel.add(btnOdbij);
            dugmadPanel.add(btnOdbijIstekle);
        }
        
        JButton btnRefresh = new JButton("Osveži");
        btnRefresh.addActionListener(e -> ucitajPodatke());
        dugmadPanel.add(btnRefresh);
        
        add(dugmadPanel, BorderLayout.SOUTH);
    }
    
    private void ucitajPodatke() {
        tableModel.setRowCount(0);
        for (Rezervacija r : rm.getRezervacije()) {
            Object[] red = {
                r.getId(),
                r.getKnjigaId(),
                r.getClan(),
                r.getDatumPocetka().format(formatter),
                r.getDatumKraja().format(formatter),
                r.getStatus().name(),
                String.format("%.2f", r.getCenaUsluga()),
                String.format("%.2f", r.getKazna())
            };
            tableModel.addRow(red);
        }
    }
    
    private void potvrdiRezervaciju() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Molimo izaberite rezervaciju!");
            return;
        }
        
        String rezervacijaId = tableModel.getValueAt(selectedRow, 0).toString();
        Rezervacija rez = rm.nadjiRezervaciju(rezervacijaId);
        
        if (rez.getStatus() != Rezervacija.StatusRezervacije.NA_CEKANJU) {
            JOptionPane.showMessageDialog(this, "Rezervacija nije na čekanju!");
            return;
        }
        
        boolean uspeh = rm.potvrdiRezervaciju(rezervacijaId, km, cvm);
        
        if (uspeh) {
            JOptionPane.showMessageDialog(this, "Rezervacija uspešno potvrđena!");
            ucitajPodatke();
        } else {
            JOptionPane.showMessageDialog(this, 
                "Knjiga nije dostupna u traženom periodu!", 
                "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void odbijRezervaciju() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Molimo izaberite rezervaciju!");
            return;
        }
        
        String rezervacijaId = tableModel.getValueAt(selectedRow, 0).toString();
        int potvrda = JOptionPane.showConfirmDialog(this, 
            "Da li ste sigurni da želite odbiti ovu rezervaciju?",
            "Potvrda", JOptionPane.YES_NO_OPTION);
        
        if (potvrda == JOptionPane.YES_OPTION) {
            rm.odbijRezervaciju(rezervacijaId);
            JOptionPane.showMessageDialog(this, "Rezervacija odbijena!");
            ucitajPodatke();
        }
    }
    
    private void odbijIstekle() {
        rm.odbijIstekleRezervacije();
        JOptionPane.showMessageDialog(this, "Istekle rezervacije su odbijene!");
        ucitajPodatke();
    }
}
