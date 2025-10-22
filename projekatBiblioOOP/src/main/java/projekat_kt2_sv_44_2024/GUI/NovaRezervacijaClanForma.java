package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

class NovaRezervacijaClanForma extends JFrame {
    public NovaRezervacijaClanForma(RezervacijaManager rm, KnjigaManager km, 
                                    ClanManager cm, CenovnikManager cvm, String korisnickoIme) {
        setTitle("Nova Rezervacija");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        Clan clan = cm.nadjiClana(korisnickoIme);
        if (clan == null || !clan.mozeRezervirati()) {
            JOptionPane.showMessageDialog(this, "Ne možete rezervisati (članarina ili 24h zabrana)!");
            dispose();
            return;
        }
        
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(new JLabel("ID Knjige:"));
        JTextField txtKnjigaId = new JTextField();
        panel.add(txtKnjigaId);
        
        panel.add(new JLabel("Datum Početka (dd-MM-yyyy):"));
        JTextField txtDatum = new JTextField(LocalDate.now().plusDays(1).format(
            DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        panel.add(txtDatum);
        
        panel.add(new JLabel("Prioritetno Preuzimanje:"));
        JCheckBox chkPreuz = new JCheckBox();
        panel.add(chkPreuz);
        
        panel.add(new JLabel("Prioritetno Vraćanje:"));
        JCheckBox chkVrac = new JCheckBox();
        panel.add(chkVrac);
        
        panel.add(new JLabel("Produženo Zadržavanje (dani):"));
        JTextField txtProduzeno = new JTextField("0");
        panel.add(txtProduzeno);
        
        JButton btnRezerv = new JButton("Rezerviši");
        btnRezerv.addActionListener(e -> {
            try {
                int knjigaId = Integer.parseInt(txtKnjigaId.getText());
                String datum = txtDatum.getText();
                boolean preuz = chkPreuz.isSelected();
                boolean vrac = chkVrac.isSelected();
                int produzeno = Integer.parseInt(txtProduzeno.getText());
                
                String rezId = "R" + (rm.getRezervacije().size() + 1);
                Rezervacija rez = rm.dodajRezervaciju(rezId, knjigaId, korisnickoIme,
                    "NA_CEKANJU", datum, preuz, vrac, produzeno);
                rez.obracunajCenu(cvm);
                
                JOptionPane.showMessageDialog(this, 
                    String.format("Rezervacija kreirana! ID: %s\nCena: %.2f RSD", 
                    rezId, rez.getCenaUsluga()));
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
            }
        });
        
        panel.add(btnRezerv);
        add(panel);
    }
}
