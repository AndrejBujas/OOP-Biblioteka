package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;
import projekat_kt2_sv_44_2024.Entiteti.Clanarina.TipClanarine;

public class ClanoviForma extends JFrame {
    private ClanManager cm;
    private ClanskaKartaManager ckm;
    private CenovnikManager cvm;
    
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtIme, txtPrezime, txtDatumRodj, txtKorisnickoIme;
    private JPasswordField txtLozinka;
    private JTextField txtAdresa, txtTelefon, txtKategorija;
    private JComboBox<String> cmbPol, cmbTipClanarine;
    
    public ClanoviForma(ClanManager cm, ClanskaKartaManager ckm, CenovnikManager cvm) {
        this.cm = cm;
        this.ckm = ckm;
        this.cvm = cvm;
        
        setTitle("Upravljanje Članovima");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
        ucitajPodatke();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
        
        String[] kolone = {"Ime", "Prezime", "Pol", "Datum Rođenja", "Korisničko Ime", 
                          "Telefon", "Kategorija", "Članarina", "Broj Kašnjenja"};
        tableModel = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        
        
        JPanel formaPanel = new JPanel(new GridLayout(11, 2, 5, 5));
        formaPanel.setBorder(BorderFactory.createTitledBorder("Detalji člana"));
        
        formaPanel.add(new JLabel("Ime:"));
        txtIme = new JTextField();
        formaPanel.add(txtIme);
        
        formaPanel.add(new JLabel("Prezime:"));
        txtPrezime = new JTextField();
        formaPanel.add(txtPrezime);
        
        formaPanel.add(new JLabel("Pol:"));
        cmbPol = new JComboBox<>(new String[]{"M", "Z"});
        formaPanel.add(cmbPol);
        
        formaPanel.add(new JLabel("Datum Rođenja (dd-MM-yyyy):"));
        txtDatumRodj = new JTextField();
        formaPanel.add(txtDatumRodj);
        
        formaPanel.add(new JLabel("Korisničko Ime (Email):"));
        txtKorisnickoIme = new JTextField();
        formaPanel.add(txtKorisnickoIme);
        
        formaPanel.add(new JLabel("Lozinka:"));
        txtLozinka = new JPasswordField();
        formaPanel.add(txtLozinka);
        
        formaPanel.add(new JLabel("Adresa:"));
        txtAdresa = new JTextField();
        formaPanel.add(txtAdresa);
        
        formaPanel.add(new JLabel("Telefon:"));
        txtTelefon = new JTextField();
        formaPanel.add(txtTelefon);
        
        formaPanel.add(new JLabel("Kategorija (DETE/UCENIK/STUDENT/PENZIONER):"));
        txtKategorija = new JTextField();
        formaPanel.add(txtKategorija);
        
        formaPanel.add(new JLabel("Tip Članarine:"));
        cmbTipClanarine = new JComboBox<>(new String[]{"MESECNA", "GODISNJA"});
        formaPanel.add(cmbTipClanarine);
        
        
        JPanel dugmadPanel = new JPanel(new FlowLayout());
        JButton btnDodaj = new JButton("Dodaj Člana");
        JButton btnIzmeni = new JButton("Izmeni");
        JButton btnObrisi = new JButton("Obriši");
        JButton btnOcisti = new JButton("Očisti");
        
        btnDodaj.addActionListener(e -> dodajClana());
        btnIzmeni.addActionListener(e -> izmeniClana());
        btnObrisi.addActionListener(e -> obrisiClana());
        btnOcisti.addActionListener(e -> ocistiPolja());
        
        dugmadPanel.add(btnDodaj);
        dugmadPanel.add(btnIzmeni);
        dugmadPanel.add(btnObrisi);
        dugmadPanel.add(btnOcisti);
        
        formaPanel.add(new JLabel());
        formaPanel.add(dugmadPanel);
        
        add(formaPanel, BorderLayout.SOUTH);
        
       
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int red = table.getSelectedRow();
                txtIme.setText(tableModel.getValueAt(red, 0).toString());
                txtPrezime.setText(tableModel.getValueAt(red, 1).toString());
                cmbPol.setSelectedItem(tableModel.getValueAt(red, 2).toString());
                txtDatumRodj.setText(tableModel.getValueAt(red, 3).toString());
                txtKorisnickoIme.setText(tableModel.getValueAt(red, 4).toString());
                txtTelefon.setText(tableModel.getValueAt(red, 5).toString());
                txtKategorija.setText(tableModel.getValueAt(red, 6).toString());
                cmbTipClanarine.setSelectedItem(tableModel.getValueAt(red, 7).toString());
            }
        });
    }
    
    private void ucitajPodatke() {
        tableModel.setRowCount(0);
        for (Clan c : cm.getClanovi()) {
            Object[] red = {
                c.getIme(),
                c.getPrezime(),
                c.getPol(),
                c.getDatumRodj(),
                c.getKorisnickoIme(),
                c.getTelefon(),
                c.getKategorija(),
                c.getClanarina().getTip().name(),
                c.getBrojKasnjenja()
            };
            tableModel.addRow(red);
        }
    }
    
    private void dodajClana() {
        try {
            String ime = txtIme.getText().trim();
            String prezime = txtPrezime.getText().trim();
            String pol = cmbPol.getSelectedItem().toString();
            String datumRodj = txtDatumRodj.getText().trim();
            String korisnickoIme = txtKorisnickoIme.getText().trim();
            String lozinka = new String(txtLozinka.getPassword());
            String adresa = txtAdresa.getText().trim();
            String telefon = txtTelefon.getText().trim();
            String kategorija = txtKategorija.getText().trim();
            Clanarina.TipClanarine tipClanarine = Clanarina.TipClanarine.valueOf(cmbTipClanarine.getSelectedItem().toString());
            
            if (ime.isEmpty() || prezime.isEmpty() || korisnickoIme.isEmpty() || lozinka.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Obavezna polja moraju biti popunjena!");
                return;
            }
            
           
            
            cm.dodajClana(ime, prezime, pol, datumRodj, korisnickoIme, lozinka, 
                         adresa,kategorija, tipClanarine,telefon);
            
            
            int noviId = ckm.generisiNoviId();
            ckm.dodajClanskuKartu(noviId, korisnickoIme);
            
            ucitajPodatke();
            ocistiPolja();
            JOptionPane.showMessageDialog(this, "Član uspešno dodat! Članska karta ID: " + noviId);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
    
    private void izmeniClana() {
        try {
            String ime = txtIme.getText().trim();
            String prezime = txtPrezime.getText().trim();
            String pol = cmbPol.getSelectedItem().toString();
            String datumRodj = txtDatumRodj.getText().trim();
            String korisnickoIme = txtKorisnickoIme.getText().trim();
            String lozinka = new String(txtLozinka.getPassword());
            String adresa = txtAdresa.getText().trim();
            String telefon = txtTelefon.getText().trim();
            String kategorija = txtKategorija.getText().trim();
            Clanarina.TipClanarine tipClanarine = Clanarina.TipClanarine.valueOf(cmbTipClanarine.getSelectedItem().toString());
            
           
            cm.izmeniClana(ime, prezime, pol, datumRodj, korisnickoIme, lozinka, 
                          adresa, kategorija, tipClanarine,telefon);
            
            ucitajPodatke();
            ocistiPolja();
            JOptionPane.showMessageDialog(this, "Član uspešno izmenjen!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
    
    private void obrisiClana() {
        String korisnickoIme = txtKorisnickoIme.getText().trim();
        if (korisnickoIme.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Izaberite člana!");
            return;
        }
        
        int potvrda = JOptionPane.showConfirmDialog(this, 
            "Da li ste sigurni da želite obrisati ovog člana?",
            "Potvrda brisanja", JOptionPane.YES_NO_OPTION);
        
        if (potvrda == JOptionPane.YES_OPTION) {
            cm.obrisiClana(korisnickoIme);
            ucitajPodatke();
            ocistiPolja();
            JOptionPane.showMessageDialog(this, "Član uspešno obrisan!");
        }
    }
    
    private void ocistiPolja() {
        txtIme.setText("");
        txtPrezime.setText("");
        txtDatumRodj.setText("");
        txtKorisnickoIme.setText("");
        txtLozinka.setText("");
        txtAdresa.setText("");
        txtTelefon.setText("");
        txtKategorija.setText("");
        cmbPol.setSelectedIndex(0);
        cmbTipClanarine.setSelectedIndex(0);
        table.clearSelection();
    }
}