package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;


class IzdavanjeForma extends JFrame {
    private RezervacijaManager rm;
    private KnjigaManager km;
    private ClanManager cm;
    private CenovnikManager cvm;
    
    public IzdavanjeForma(RezervacijaManager rm, KnjigaManager km, ClanManager cm, CenovnikManager cvm) {
        this.rm = rm;
        this.km = km;
        this.cm = cm;
        this.cvm = cvm;
        
        setTitle("Izdavanje Knjiga");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
    }
    
    private void inicijalizujKomponente() {
        JPanel panel = new JPanel(new GridLayout(8, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(new JLabel("ID Rezervacije:"));
        JTextField txtRezervacijaId = new JTextField();
        panel.add(txtRezervacijaId);
        
        panel.add(new JLabel("Prioritetno Preuzimanje:"));
        JCheckBox chkPrioritetnoPreuzimanje = new JCheckBox();
        panel.add(chkPrioritetnoPreuzimanje);
        
        panel.add(new JLabel("Prioritetno Vraćanje:"));
        JCheckBox chkPrioritetnoVracanje = new JCheckBox();
        panel.add(chkPrioritetnoVracanje);
        
        panel.add(new JLabel("Produženo Zadržavanje (dani):"));
        JTextField txtProduzeno = new JTextField("0");
        panel.add(txtProduzeno);
        
        JButton btnUcitaj = new JButton("Učitaj Rezervaciju");
        btnUcitaj.addActionListener(e -> {
            String rezId = txtRezervacijaId.getText().trim();
            Rezervacija rez = rm.nadjiRezervaciju(rezId);
            
            if (rez != null) {
                // POPUNI polja sa postojećim vrednostima
                chkPrioritetnoPreuzimanje.setSelected(rez.getPrioritetnoPreuzimanje());
                chkPrioritetnoVracanje.setSelected(rez.getPrioritetnoVracanje());
                txtProduzeno.setText(String.valueOf(rez.getProduzenoZadrzavanje()));
                
                // Prikaži trenutnu cenu
                JOptionPane.showMessageDialog(this, 
                    String.format("Trenutna cena usluga: %.2f RSD", rez.getCenaUsluga()));
            } else {
                JOptionPane.showMessageDialog(this, "Rezervacija ne postoji!");
            }
        });
        panel.add(btnUcitaj);
        
        
        JButton btnIzdaj = new JButton("Izdaj Knjigu");
        btnIzdaj.addActionListener(e -> {
            try {
                String rezId = txtRezervacijaId.getText().trim();
                boolean priPreuz = chkPrioritetnoPreuzimanje.isSelected();
                boolean priVrac = chkPrioritetnoVracanje.isSelected();
                int produzeno = Integer.parseInt(txtProduzeno.getText().trim());
                
                Rezervacija rez = rm.nadjiRezervaciju(rezId);
                if (rez == null) {
                    JOptionPane.showMessageDialog(this, "Rezervacija ne postoji!");
                    return;
                }
                
                if (rez.getStatus() != Rezervacija.StatusRezervacije.POTVRDJENA) {
                    JOptionPane.showMessageDialog(this, "Rezervacija nije potvrđena!");
                    return;
                }
                
               
                rm.dodajDodatneUsluge(rezId, priPreuz, priVrac, produzeno, cvm);
                
                
                km.izdajKnjigu(rez.getKnjigaId());
                
                JOptionPane.showMessageDialog(this, 
                    String.format("Knjiga izdata! Ukupna cena usluga: %.2f RSD", rez.getCenaUsluga()));
                
                txtRezervacijaId.setText("");
                chkPrioritetnoPreuzimanje.setSelected(false);
                chkPrioritetnoVracanje.setSelected(false);
                txtProduzeno.setText("0");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Greška: " + ex.getMessage());
            }
        });
        
        panel.add(btnIzdaj);
        add(panel);
    }
}