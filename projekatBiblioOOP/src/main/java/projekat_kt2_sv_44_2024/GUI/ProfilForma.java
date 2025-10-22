package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

class ProfilForma extends JFrame {
    public ProfilForma(ClanManager cm, String korisnickoIme) {
        setTitle("Moj Profil");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        Clan clan = cm.nadjiClana(korisnickoIme);
        if (clan == null) return;
        
        JPanel panel = new JPanel(new GridLayout(10, 2, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        panel.add(new JLabel("Ime:"));
        panel.add(new JLabel(clan.getIme()));
        
        panel.add(new JLabel("Prezime:"));
        panel.add(new JLabel(clan.getPrezime()));
        
        panel.add(new JLabel("Email:"));
        panel.add(new JLabel(clan.getKorisnickoIme()));
        
        panel.add(new JLabel("Telefon:"));
        panel.add(new JLabel(clan.getTelefon()));
        
        panel.add(new JLabel("Kategorija:"));
        panel.add(new JLabel(clan.getKategorija()));
        
        panel.add(new JLabel("Tip Članarine:"));
        panel.add(new JLabel(clan.getClanarina().getTip().name()));
        
        panel.add(new JLabel("Važenje:"));
        panel.add(new JLabel(clan.getClanarina().isVazeca() ? "Važeća" : "Istekla"));
        
        panel.add(new JLabel("Broj Kašnjenja:"));
        panel.add(new JLabel(String.valueOf(clan.getBrojKasnjenja())));
        
        add(panel);
    }
}
