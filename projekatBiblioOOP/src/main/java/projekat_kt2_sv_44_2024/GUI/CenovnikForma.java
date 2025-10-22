package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class CenovnikForma extends JFrame {
    private CenovnikManager cvm;
    private UslugaManager um;
    
    private JTable tableStavke;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbCenovnici;
    private JComboBox<String> cmbUsluga;
    private JTextField txtOsnovnaCena, txtPopust, txtPorez;
    private JLabel lblStatus;
    
    private Cenovnik trenutniCenovnik;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public CenovnikForma(CenovnikManager cvm, UslugaManager um) {
        this.cvm = cvm;
        this.um = um;
        
        setTitle("Upravljanje Cenovnikom");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
        ucitajCenovnike();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
       
        JPanel gornjiPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        gornjiPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        
        JPanel izborPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        izborPanel.add(new JLabel("Izaberite cenovnik:"));
        cmbCenovnici = new JComboBox<>();
        cmbCenovnici.setPreferredSize(new Dimension(400, 25));
        cmbCenovnici.addActionListener(e -> promeniCenovnik());
        izborPanel.add(cmbCenovnici);
        gornjiPanel.add(izborPanel);
        
        
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lblStatus = new JLabel("Status: -");
        lblStatus.setFont(new Font("Arial", Font.BOLD, 12));
        statusPanel.add(lblStatus);
        gornjiPanel.add(statusPanel);
        
        
        JPanel dugmadCenovnikPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JButton btnNoviCenovnik = new JButton("Novi Cenovnik");
        btnNoviCenovnik.addActionListener(e -> kreirajNoviCenovnik());
        dugmadCenovnikPanel.add(btnNoviCenovnik);
        
        JButton btnIzmeniPeriod = new JButton("Izmeni Period");
        btnIzmeniPeriod.addActionListener(e -> izmeniPeriodVazenja());
        dugmadCenovnikPanel.add(btnIzmeniPeriod);
        
        JButton btnObrisiCenovnik = new JButton("Obrisi Cenovnik");
        btnObrisiCenovnik.addActionListener(e -> obrisiCenovnik());
        dugmadCenovnikPanel.add(btnObrisiCenovnik);
        
        gornjiPanel.add(dugmadCenovnikPanel);
        
        add(gornjiPanel, BorderLayout.NORTH);
        
        //  CENTRALNI PANEL - TABELA STAVKI
        String[] kolone = {"Usluga", "Osnovna Cena", "Popust (%)", "Porez (%)", "Konacna Cena"};
        tableModel = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableStavke = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableStavke);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Stavke Cenovnika"));
        add(scrollPane, BorderLayout.CENTER);
        
        // DONJI PANEL
        JPanel donjiPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        donjiPanel.setBorder(BorderFactory.createTitledBorder("Upravljanje Stavkama"));
        
        donjiPanel.add(new JLabel("Usluga:"));
        cmbUsluga = new JComboBox<>();
        ucitajUsluge();
        donjiPanel.add(cmbUsluga);
        
        donjiPanel.add(new JLabel("Osnovna cena (RSD):"));
        txtOsnovnaCena = new JTextField("0");
        donjiPanel.add(txtOsnovnaCena);
        
        donjiPanel.add(new JLabel("Popust (%):"));
        txtPopust = new JTextField("0");
        donjiPanel.add(txtPopust);
        
        donjiPanel.add(new JLabel("Porez (%):"));
        txtPorez = new JTextField("0");
        donjiPanel.add(txtPorez);
        
        
        JButton btnDodajStavku = new JButton("Dodaj Stavku");
        btnDodajStavku.addActionListener(e -> dodajStavku());
        donjiPanel.add(btnDodajStavku);
        
        JButton btnUkloniStavku = new JButton("Ukloni Stavku");
        btnUkloniStavku.addActionListener(e -> ukloniStavku());
        donjiPanel.add(btnUkloniStavku);
        
        donjiPanel.add(new JLabel());
        JButton btnSacuvaj = new JButton("Sacuvaj Sve");
        btnSacuvaj.addActionListener(e -> sacuvajSve());
        donjiPanel.add(btnSacuvaj);
        
        add(donjiPanel, BorderLayout.SOUTH);
    }
    
    private void ucitajUsluge() {
        cmbUsluga.removeAllItems();
        for (Usluga u : um.getUsluge()) {
            cmbUsluga.addItem(u.getSifra() + " - " + u.getNaziv());
        }
    }
    
    private void ucitajCenovnike() {
        cmbCenovnici.removeAllItems();
        
        if (cvm.getCenovnici().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Ne postoji nijedan cenovnik!\nKreirajte novi cenovnik.",
                "Upozorenje", JOptionPane.WARNING_MESSAGE);
            trenutniCenovnik = null;
            lblStatus.setText("Status: Nema cenovnika");
            tableModel.setRowCount(0);
            return;
        }
        
        
        for (Cenovnik c : cvm.getCenovnici()) {
            String prikaz = c.getNaziv() + " (" + 
                           c.getDatumPocetka().format(formatter) + " - " + 
                           c.getDatumKraja().format(formatter) + ")";
            
            if (c.isVazeci()) {
                prikaz += " [VAZECI]";
            }
            
            cmbCenovnici.addItem(prikaz);
        }
        
        
        int indexVazeceg = -1;
        for (int i = 0; i < cvm.getCenovnici().size(); i++) {
            if (cvm.getCenovnici().get(i).isVazeci()) {
                indexVazeceg = i;
                break;
            }
        }
        
        if (indexVazeceg != -1) {
            cmbCenovnici.setSelectedIndex(indexVazeceg);
        } else {
            cmbCenovnici.setSelectedIndex(0);
        }
    }
    
    private void promeniCenovnik() {
        int index = cmbCenovnici.getSelectedIndex();
        
        if (index >= 0 && index < cvm.getCenovnici().size()) {
            trenutniCenovnik = cvm.getCenovnici().get(index);
            prikaziCenovnik(trenutniCenovnik);
        } else {
            trenutniCenovnik = null;
            lblStatus.setText("Status: -");
            tableModel.setRowCount(0);
        }
    }
    
    private void prikaziCenovnik(Cenovnik cenovnik) {
        if (cenovnik == null) {
            lblStatus.setText("Status: -");
            tableModel.setRowCount(0);
            return;
        }
        
        
        if (cenovnik.isVazeci()) {
            lblStatus.setText("Status: VAZECI");
            lblStatus.setForeground(new Color(0, 128, 0));
        } else {
            lblStatus.setText("Status: Neaktivan");
            lblStatus.setForeground(Color.ORANGE);
        }
        
       
        tableModel.setRowCount(0);
        for (StavkaCenovnika stavka : cenovnik.getStavke()) {
            Object[] red = {
                stavka.getUsluga().getSifra() + " - " + stavka.getUsluga().getNaziv(),
                String.format("%.2f", stavka.getOsnovnaCena()),
                String.format("%.2f", stavka.getPopust()),
                String.format("%.2f", stavka.getPorez()),
                String.format("%.2f", stavka.izracunajKonacnuCenu())
            };
            tableModel.addRow(red);
        }
    }
    
    private void kreirajNoviCenovnik() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        
        JTextField txtNaziv = new JTextField();
        JTextField txtOd = new JTextField();
        JTextField txtDo = new JTextField();
        
        panel.add(new JLabel("Naziv cenovnika:"));
        panel.add(txtNaziv);
        panel.add(new JLabel("Datum pocetka (dd-MM-yyyy):"));
        panel.add(txtOd);
        panel.add(new JLabel("Datum kraja (dd-MM-yyyy):"));
        panel.add(txtDo);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
            "Kreiranje Novog Cenovnika", JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                String naziv = txtNaziv.getText().trim();
                String datumOd = txtOd.getText().trim();
                String datumDo = txtDo.getText().trim();
                
                if (naziv.isEmpty() || datumOd.isEmpty() || datumDo.isEmpty()) {
                    JOptionPane.showMessageDialog(this, 
                        "Sva polja moraju biti popunjena!");
                    return;
                }
                
                if (cvm.pronadjiCenovnik(naziv) != null) {
                    JOptionPane.showMessageDialog(this, 
                        "Cenovnik sa nazivom '" + naziv + "' vec postoji!");
                    return;
                }
                
                cvm.dodajCenovnik(naziv, datumOd, datumDo);
                
                JOptionPane.showMessageDialog(this, "Cenovnik uspesno kreiran!");
                
                ucitajCenovnike();
                
                // Selektuj novi cenovnik
                for (int i = 0; i < cvm.getCenovnici().size(); i++) {
                    if (cvm.getCenovnici().get(i).getNaziv().equals(naziv)) {
                        cmbCenovnici.setSelectedIndex(i);
                        break;
                    }
                }
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                    "Greska: " + ex.getMessage());
            }
        }
    }
    
    private void izmeniPeriodVazenja() {
        if (trenutniCenovnik == null) {
            JOptionPane.showMessageDialog(this, "Izaberite cenovnik!");
            return;
        }
        
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        
        JLabel lblNaziv = new JLabel(trenutniCenovnik.getNaziv());
        JTextField txtOd = new JTextField(trenutniCenovnik.getDatumPocetka().format(formatter));
        JTextField txtDo = new JTextField(trenutniCenovnik.getDatumKraja().format(formatter));
        
        panel.add(new JLabel("Naziv:"));
        panel.add(lblNaziv);
        panel.add(new JLabel("Novi datum pocetka:"));
        panel.add(txtOd);
        panel.add(new JLabel("Novi datum kraja:"));
        panel.add(txtDo);
        
        int result = JOptionPane.showConfirmDialog(this, panel, 
            "Izmena Perioda Vazenja", JOptionPane.OK_CANCEL_OPTION);
        
        if (result == JOptionPane.OK_OPTION) {
            try {
                trenutniCenovnik.setDatumPocetka(txtOd.getText().trim());
                trenutniCenovnik.setDatumKraja(txtDo.getText().trim());
                
                JOptionPane.showMessageDialog(this, "Period vazenja izmenjen!");
                
                ucitajCenovnike();
                
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Greska: " + ex.getMessage());
            }
        }
    }
    
    private void obrisiCenovnik() {
        if (trenutniCenovnik == null) {
            JOptionPane.showMessageDialog(this, "Izaberite cenovnik!");
            return;
        }
        
        if (trenutniCenovnik.isVazeci()) {
            JOptionPane.showMessageDialog(this, 
                "Ne mozete obrisati vazeci cenovnik!");
            return;
        }
        
        int potvrda = JOptionPane.showConfirmDialog(this,
            "Da li ste sigurni da zelite obrisati cenovnik:\n'" + 
            trenutniCenovnik.getNaziv() + "'?",
            "Potvrda Brisanja", JOptionPane.YES_NO_OPTION);
        
        if (potvrda == JOptionPane.YES_OPTION) {
            String naziv = trenutniCenovnik.getNaziv();
            cvm.obrisiCenovnik(naziv);
            
            JOptionPane.showMessageDialog(this, "Cenovnik obrisan!");
            
            trenutniCenovnik = null;
            ucitajCenovnike();
        }
    }
    
    private void dodajStavku() {
        if (trenutniCenovnik == null) {
            JOptionPane.showMessageDialog(this, 
                "Izaberite cenovnik u koji zelite da dodate stavku!");
            return;
        }
        
        try {
            String uslugaStr = (String) cmbUsluga.getSelectedItem();
            if (uslugaStr == null) {
                JOptionPane.showMessageDialog(this, "Izaberite uslugu!");
                return;
            }
            String sifraUsluge = uslugaStr.split(" - ")[0];
            
           
            if (trenutniCenovnik.pronadjiStavku(sifraUsluge) != null) {
                JOptionPane.showMessageDialog(this, 
                    "Stavka za ovu uslugu vec postoji!\n" +
                    "Prvo uklonite staru stavku ako zelite da je izmenite.");
                return;
            }
            
            double osnovnaCena = Double.parseDouble(txtOsnovnaCena.getText().trim());
            double popust = Double.parseDouble(txtPopust.getText().trim());
            double porez = Double.parseDouble(txtPorez.getText().trim());
            
            if (osnovnaCena < 0 || popust < 0 || popust > 100 || porez < 0) {
                JOptionPane.showMessageDialog(this, 
                    "Neispravne vrednosti!\n" +
                    "Osnovna cena >= 0\n" +
                    "Popust: 0-100%\n" +
                    "Porez >= 0");
                return;
            }
            
            cvm.dodajStavku(trenutniCenovnik.getNaziv(), sifraUsluge, 
                           osnovnaCena, popust, porez);
            
            prikaziCenovnik(trenutniCenovnik);
            
            txtOsnovnaCena.setText("0");
            txtPopust.setText("0");
            txtPorez.setText("0");
            
            JOptionPane.showMessageDialog(this, "Stavka dodata!");
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cene moraju biti brojevi!");
        }
    }
    
    private void ukloniStavku() {
        int selectedRow = tableStavke.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, 
                "Izaberite stavku koju zelite da uklonite!");
            return;
        }
        
        if (trenutniCenovnik == null) return;
        
        String uslugaStr = tableModel.getValueAt(selectedRow, 0).toString();
        String sifraUsluge = uslugaStr.split(" - ")[0];
        
        int potvrda = JOptionPane.showConfirmDialog(this,
            "Ukloniti stavku:\n" + uslugaStr + "?",
            "Potvrda", JOptionPane.YES_NO_OPTION);
        
        if (potvrda == JOptionPane.YES_OPTION) {
            trenutniCenovnik.ukloniStavku(sifraUsluge);
            prikaziCenovnik(trenutniCenovnik);
            
            JOptionPane.showMessageDialog(this, "Stavka uklonjena!");
        }
    }
    
    private void sacuvajSve() {
        try {
            cvm.sacuvaj();
            um.sacuvaj();
            
            JOptionPane.showMessageDialog(this, "Svi podaci uspesno sacuvani!");
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Greska pri cuvanju:\n" + ex.getMessage());
        }
    }
}

