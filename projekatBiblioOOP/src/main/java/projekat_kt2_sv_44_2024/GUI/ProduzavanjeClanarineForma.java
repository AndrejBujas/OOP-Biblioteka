package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

class ProduzavanjeClanarineForma extends JFrame {
    private ClanManager cm;
    private CenovnikManager cvm;
    
    public ProduzavanjeClanarineForma(ClanManager cm, CenovnikManager cvm) {
        this.cm = cm;
        this.cvm = cvm;
        
        setTitle("Produžavanje Članarine");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
    }
    
    private void inicijalizujKomponente() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(new JLabel("Korisničko Ime:"));
        JTextField txtKorisnickoIme = new JTextField();
        panel.add(txtKorisnickoIme);
        
        JLabel lblInfo = new JLabel("Status: -");
        panel.add(new JLabel(""));
        panel.add(lblInfo);
        
        JLabel lblCena = new JLabel("Cena: 0 RSD");
        panel.add(new JLabel(""));
        panel.add(lblCena);
        
        JButton btnProveri = new JButton("Proveri Člana");
        btnProveri.addActionListener(e -> {
            Clan clan = cm.nadjiClana(txtKorisnickoIme.getText().trim());
            if (clan != null) {
                boolean vazeca = clan.getClanarina().isVazeca();
                lblInfo.setText("Status: " + (vazeca ? "Važeća" : "Istekla") + 
                              " | Kašnjenja: " + clan.getBrojKasnjenja());
                int cena = cvm.getCenovnik().getCenaClanarine(
                    clan.getClanarina().getTip(), clan.getKategorija());
                lblCena.setText("Cena: " + cena + " RSD");
            } else {
                lblInfo.setText("Član ne postoji!");
            }
        });
        panel.add(btnProveri);
        
        JButton btnProduzi = new JButton("Produži Članarinu");
        btnProduzi.addActionListener(e -> {
            String korisnickoIme = txtKorisnickoIme.getText().trim();
            boolean uspeh = cm.produziClanarinu(korisnickoIme, cvm);
            
            if (uspeh) {
                JOptionPane.showMessageDialog(this, "Članarina uspešno produžena!");
                txtKorisnickoIme.setText("");
                lblInfo.setText("Status: -");
                lblCena.setText("Cena: 0 RSD");
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Greška! Član ima više od 5 kašnjenja ili ne postoji.");
            }
        });
        panel.add(btnProduzi);
        
        add(panel);
    }
}