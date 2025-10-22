package projekat_kt2_sv_44_2024.GUI;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;

class MojeRezervacijeForma extends JFrame {
    public MojeRezervacijeForma(RezervacijaManager rm, KnjigaManager km, 
                                ClanManager cm, String korisnickoIme) {
        setTitle("Moje Rezervacije");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        String[] kolone = {"ID", "Knjiga", "Datum Od", "Datum Do", "Status", "Cena", "Kazna"};
        DefaultTableModel model = new DefaultTableModel(kolone, 0);
        JTable table = new JTable(model);
        
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        for (Rezervacija r : rm.rezervacijeClana(korisnickoIme)) {
            Knjiga k = km.nadjiKnjiguPoId(r.getKnjigaId());
            String naslov = k != null ? k.getNaslov() : "N/A";
            model.addRow(new Object[]{
                r.getId(), naslov, r.getDatumPocetka().format(fmt),
                r.getDatumKraja().format(fmt), r.getStatus().name(),
                String.format("%.2f", r.getCenaUsluga()),
                String.format("%.2f", r.getKazna())
            });
        }
        
        add(new JScrollPane(table), BorderLayout.CENTER);
        
        JPanel btnPanel = new JPanel();
        JButton btnOtkazi = new JButton("Otkaži Izabranu");
        btnOtkazi.addActionListener(e -> {
            int sel = table.getSelectedRow();
            if (sel >= 0) {
                String rezId = model.getValueAt(sel, 0).toString();
                if (rm.otkaziRezervaciju(rezId, cm)) {
                    JOptionPane.showMessageDialog(this, "Rezervacija otkazana! Ne možete rezervisati narednih 24h.");
                    dispose();
                }
            }
        });
        btnPanel.add(btnOtkazi);
        add(btnPanel, BorderLayout.SOUTH);
    }
}
