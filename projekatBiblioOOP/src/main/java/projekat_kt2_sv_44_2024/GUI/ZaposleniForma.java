package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;


class ZaposleniForma extends JFrame {
    private AdministratorManager am;
    private BibliotekarManager bm;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtIme, txtPrezime, txtDatumRodj, txtKorisnickoIme, txtAdresa, txtTelefon;
    private JPasswordField txtLozinka;
    private JTextField txtNivoSS, txtGodStaza, txtOsnova;
    private JComboBox<String> cmbPol, cmbUloga;
    
    public ZaposleniForma(AdministratorManager am, BibliotekarManager bm) {
        this.am = am;
        this.bm = bm;
        
        setTitle("Upravljanje Zaposlenim");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
        ucitajPodatke();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
        String[] kolone = {"Ime", "Prezime", "Pol", "Korisničko Ime", "Telefon", 
                          "Uloga", "Nivo SS", "Staž", "Osnova", "Plata"};
        tableModel = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        JPanel formaPanel = new JPanel(new GridLayout(12, 2, 5, 5));
        formaPanel.setBorder(BorderFactory.createTitledBorder("Detalji zaposlenog"));
        
        formaPanel.add(new JLabel("Uloga:"));
        cmbUloga = new JComboBox<>(new String[]{"Administrator", "Bibliotekar"});
        formaPanel.add(cmbUloga);
        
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
        
        formaPanel.add(new JLabel("Korisničko Ime:"));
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
        
        formaPanel.add(new JLabel("Nivo Stručne Spreme (SSS/VSS/BACHELOR/MASTER):"));
        txtNivoSS = new JTextField();
        formaPanel.add(txtNivoSS);
        
        formaPanel.add(new JLabel("Godine Staža:"));
        txtGodStaza = new JTextField();
        formaPanel.add(txtGodStaza);
        
        formaPanel.add(new JLabel("Osnova plate:"));
        txtOsnova = new JTextField();
        formaPanel.add(txtOsnova);
        
        JPanel dugmadPanel = new JPanel(new FlowLayout());
        JButton btnDodaj = new JButton("Dodaj");
        JButton btnObrisi = new JButton("Obriši");
        JButton btnOcisti = new JButton("Očisti");
        
        btnDodaj.addActionListener(e -> dodajZaposlenog());
        btnObrisi.addActionListener(e -> obrisiZaposlenog());
        btnOcisti.addActionListener(e -> ocistiPolja());
        
        dugmadPanel.add(btnDodaj);
        dugmadPanel.add(btnObrisi);
        dugmadPanel.add(btnOcisti);
        
        formaPanel.add(dugmadPanel);
        add(formaPanel, BorderLayout.SOUTH);
    }
    
    private void ucitajPodatke() {
        tableModel.setRowCount(0);
        for (Administrator a : am.getAdministratori()) {
            tableModel.addRow(new Object[]{
                a.getIme(), a.getPrezime(), a.getPol(), a.getKorisnickoIme(), a.getTelefon(),
                "Administrator", a.getNivoStrucneSpreme(), a.getGodStaza(), 
                a.getOsnova(), String.format("%.2f", a.getPlata())
            });
        }
        for (Bibliotekar b : bm.getBibliotekari()) {
            tableModel.addRow(new Object[]{
                b.getIme(), b.getPrezime(), b.getPol(), b.getKorisnickoIme(), b.getTelefon(),
                "Bibliotekar", b.getNivoStrucneSpreme(), b.getGodStaza(), 
                b.getOsnova(), String.format("%.2f", b.getPlata())
            });
        }
    }
    
    private void dodajZaposlenog() {
        try {
            String uloga = cmbUloga.getSelectedItem().toString();
            String ime = txtIme.getText().trim();
            String prezime = txtPrezime.getText().trim();
            String pol = cmbPol.getSelectedItem().toString();
            String datumRodj = txtDatumRodj.getText().trim();
            String korisnickoIme = txtKorisnickoIme.getText().trim();
            String lozinka = new String(txtLozinka.getPassword());
            String adresa = txtAdresa.getText().trim();
            String telefon = txtTelefon.getText().trim();
            String nivoSS = txtNivoSS.getText().trim();
            int godStaza = Integer.parseInt(txtGodStaza.getText().trim());
            int osnova = Integer.parseInt(txtOsnova.getText().trim());
            
//            if (!Korisnik.validirajLozinku(lozinka)) {
//                JOptionPane.showMessageDialog(this, "Lozinka nije validna!");
//                return;
//            }
            
            if (uloga.equals("Administrator")) {
                am.dodajAdministratora(ime, prezime, pol, datumRodj, korisnickoIme, 
                                      lozinka, adresa, nivoSS, godStaza, osnova, telefon);
            } else {
                bm.dodajBibliotekara(ime, prezime, pol, datumRodj, korisnickoIme, 
                                    lozinka, adresa, nivoSS, godStaza, osnova, telefon);
            }
            
            ucitajPodatke();
            ocistiPolja();
            JOptionPane.showMessageDialog(this, "Zaposleni uspešno dodat!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
        }
    }
    
    private void obrisiZaposlenog() {
        String korisnickoIme = txtKorisnickoIme.getText().trim();
        if (korisnickoIme.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Unesite korisničko ime!");
            return;
        }
        
        String uloga = cmbUloga.getSelectedItem().toString();
        if (uloga.equals("Administrator")) {
            am.obrisiAdministratora(korisnickoIme);
        } else {
            bm.obrisiBibliotekara(korisnickoIme);
        }
        
        ucitajPodatke();
        ocistiPolja();
        JOptionPane.showMessageDialog(this, "Zaposleni obrisan!");
    }
    
    private void ocistiPolja() {
        txtIme.setText("");
        txtPrezime.setText("");
        txtDatumRodj.setText("");
        txtKorisnickoIme.setText("");
        txtLozinka.setText("");
        txtAdresa.setText("");
        txtTelefon.setText("");
        txtNivoSS.setText("");
        txtGodStaza.setText("");
        txtOsnova.setText("");
    }
}