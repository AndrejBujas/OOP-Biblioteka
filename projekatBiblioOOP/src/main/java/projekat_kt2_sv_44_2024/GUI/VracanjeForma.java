package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

class VracanjeForma extends JFrame {
    private RezervacijaManager rm;
    private KnjigaManager km;
    private ClanManager cm;
    private CenovnikManager cvm;
    
    public VracanjeForma(RezervacijaManager rm, KnjigaManager km, ClanManager cm, CenovnikManager cvm) {
        this.rm = rm;
        this.km = km;
        this.cm = cm;
        this.cvm = cvm;
        
        setTitle("Vraćanje Knjiga");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
    }
    
    private void inicijalizujKomponente() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(new JLabel("ID Rezervacije:"));
        JTextField txtRezervacijaId = new JTextField();
        panel.add(txtRezervacijaId);
        
        JLabel lblInfo = new JLabel("Kašnjenje: - dana");
        panel.add(new JLabel(""));
        panel.add(lblInfo);
        
        JLabel lblKazna = new JLabel("Kazna: 0.00 RSD");
        panel.add(new JLabel(""));
        panel.add(lblKazna);
        
        JButton btnProveri = new JButton("Proveri Kašnjenje");
        btnProveri.addActionListener(e -> {
            String rezId = txtRezervacijaId.getText().trim();
            Rezervacija rez = rm.nadjiRezervaciju(rezId);
            if (rez != null) {
                int daniKasnjenja = rez.getDaniKasnjenja();
                double kazna = daniKasnjenja * cvm.getCenovnik().getKaznaPoDanu();
                lblInfo.setText("Kašnjenje: " + daniKasnjenja + " dana");
                lblKazna.setText(String.format("Kazna: %.2f RSD", kazna));
            }
        });
        panel.add(btnProveri);
        
        JButton btnVrati = new JButton("Vrati Knjigu");
        btnVrati.addActionListener(e -> {
            try {
                String rezId = txtRezervacijaId.getText().trim();
                Rezervacija rez = rm.nadjiRezervaciju(rezId);
                
                if (rez == null) {
                    JOptionPane.showMessageDialog(this, "Rezervacija ne postoji!");
                    return;
                }
                
                
                double kazna = rm.vratiKnjigu(rez, cvm);
                
                
                km.vratiKnjigu(rez.getKnjigaId());
                
                rez.setStatus(Rezervacija.StatusRezervacije.ZAVRSENA);
                
                
                if (kazna > 0) {
                    Clan clan = cm.nadjiClana(rez.getClan());
                    if (clan != null) {
                        clan.setBrojKasnjenja(clan.getBrojKasnjenja() + 1);
                    }
                }
                
                JOptionPane.showMessageDialog(this, 
                    String.format("Knjiga vraćena! Kazna: %.2f RSD", kazna));
                
                txtRezervacijaId.setText("");
                lblInfo.setText("Kašnjenje: - dana");
                lblKazna.setText("Kazna: 0.00 RSD");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
            }
        });
        panel.add(btnVrati);
        
        add(panel);
    }
}