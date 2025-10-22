package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import java.awt.*;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class LoginForma extends JFrame {
    private JTextField txtKorisnickoIme;
    private JPasswordField txtLozinka;
    private JButton btnPrijava;
    
    private AdministratorManager am;
    private BibliotekarManager bm;
    private ClanManager cm;
    private KnjigaManager km;
    private RezervacijaManager rm;
    private CenovnikManager cvm;
    private ClanskaKartaManager ckm;
    //private DodatnaUslugaManager dum;
    private UslugaManager um;
    public LoginForma(AdministratorManager am, BibliotekarManager bm, ClanManager cm,
                     KnjigaManager km, RezervacijaManager rm, CenovnikManager cvm,
                     ClanskaKartaManager ckm, UslugaManager um) {
        this.am = am;
        this.bm = bm;
        this.cm = cm;
        this.km = km;
        this.rm = rm;
        this.cvm = cvm;
        this.ckm = ckm;
        this.um = um;
        
        setTitle("Bibliotkarski Sistem - Prijava");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        inicijalizujKomponente();
    }
    
    private void inicijalizujKomponente() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        
        JLabel lblNaslov = new JLabel("Dobrodošli u Bibliotekarski Sistem");
        lblNaslov.setFont(new Font("Arial", Font.BOLD, 16));
        lblNaslov.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblNaslov, gbc);
        
        
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Korisničko ime:"), gbc);
        
        txtKorisnickoIme = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtKorisnickoIme, gbc);
        
        
        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Lozinka:"), gbc);
        
        txtLozinka = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(txtLozinka, gbc);
        
       
        btnPrijava = new JButton("Prijavi se");
        btnPrijava.setPreferredSize(new Dimension(150, 35));
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(btnPrijava, gbc);
        
        
        btnPrijava.addActionListener(e -> prijaviSe());
        txtLozinka.addActionListener(e -> prijaviSe());
        
        add(panel);
    }
    
    private void prijaviSe() {
        String korisnickoIme = txtKorisnickoIme.getText().trim();
        String lozinka = new String(txtLozinka.getPassword());
        
        if (korisnickoIme.isEmpty() || lozinka.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Molimo unesite korisničko ime i lozinku!", 
                "Greška", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
       
        Administrator admin = am.nadjiAdministratora(korisnickoIme);
        if (admin != null && admin.getLozinka().equals(lozinka)) {
            otvoriGlavnuFormu("Administrator", korisnickoIme);
            return;
        }
        
        
        Bibliotekar bibl = bm.nadjiBibliotekara(korisnickoIme);
        if (bibl != null && bibl.getLozinka().equals(lozinka)) {
            otvoriGlavnuFormu("Bibliotekar", korisnickoIme);
            return;
        }
        
        
        Clan clan = cm.nadjiClana(korisnickoIme);
        if (clan != null && clan.getLozinka().equals(lozinka)) {
            otvoriGlavnuFormu("Clan", korisnickoIme);
            return;
        }
        
        JOptionPane.showMessageDialog(this, 
            "Pogrešno korisničko ime ili lozinka!", 
            "Greška", JOptionPane.ERROR_MESSAGE);
    }
    
    private void otvoriGlavnuFormu(String uloga, String korisnickoIme) {
        dispose();
        SwingUtilities.invokeLater(() -> {
            GlavnaForma glavna = new GlavnaForma(uloga, korisnickoIme, am, bm, cm, 
                                                 km, rm, cvm, ckm, um);
            glavna.setVisible(true);
        });
    }
}
