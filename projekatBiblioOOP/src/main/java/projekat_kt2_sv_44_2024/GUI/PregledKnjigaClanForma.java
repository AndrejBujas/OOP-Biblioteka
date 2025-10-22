package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import projekat_kt2_sv_44_2024.Managers.*;
import projekat_kt2_sv_44_2024.Entiteti.*;
class PregledKnjigaClanForma extends JFrame {
    private KnjigaManager km;
    private RezervacijaManager rm;
    
    public PregledKnjigaClanForma(KnjigaManager km, RezervacijaManager rm) {
        this.km = km;
        this.rm = rm;
        
        setTitle("Pregled Dostupnih Knjiga");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        String[] kolone = {"ID", "Naslov", "Autor", "Žanr", "Status"};
        DefaultTableModel model = new DefaultTableModel(kolone, 0);
        JTable table = new JTable(model);
        
        for (Knjiga k : km.getKnjige()) {
            model.addRow(new Object[]{
                k.getId(), k.getNaslov(), k.getAutor(), 
                k.getZanr().getNaziv(), k.getStatus().name()
            });
        }
        
        add(new JScrollPane(table));
    }
}
