package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import projekat_kt2_sv_44_2024.Managers.KnjigaManager;
import projekat_kt2_sv_44_2024.Entiteti.*;

public class KnjigeForma extends JFrame {
    private KnjigaManager km;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNaslov, txtAutor, txtZanr, txtId;
    private JComboBox<Knjiga.StatusKnjige> cmbStatus;
    private JTextField txtFilterNaslov, txtFilterAutor, txtFilterZanr;
    
    public KnjigeForma(KnjigaManager km) {
        this.km = km;
        
        setTitle("Upravljanje Knjigama");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
        ucitajPodatke();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
        
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBorder(BorderFactory.createTitledBorder("Filtriranje"));
        
        filterPanel.add(new JLabel("Naslov:"));
        txtFilterNaslov = new JTextField(15);
        filterPanel.add(txtFilterNaslov);
        
        filterPanel.add(new JLabel("Autor:"));
        txtFilterAutor = new JTextField(15);
        filterPanel.add(txtFilterAutor);
        
        filterPanel.add(new JLabel("Žanr:"));
        txtFilterZanr = new JTextField(10);
        filterPanel.add(txtFilterZanr);
        
        JButton btnFiltriraj = new JButton("Filtriraj");
        btnFiltriraj.addActionListener(e -> filtrirajKnjige());
        filterPanel.add(btnFiltriraj);
        
        JButton btnResetuj = new JButton("Resetuj");
        btnResetuj.addActionListener(e -> {
            txtFilterNaslov.setText("");
            txtFilterAutor.setText("");
            txtFilterZanr.setText("");
            ucitajPodatke();
        });
        filterPanel.add(btnResetuj);
        
        add(filterPanel, BorderLayout.NORTH);
        
        
        String[] kolone = {"ID", "Naslov", "Autor", "Status", "Žanr"};
        tableModel = new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
        
       
        JPanel formaPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formaPanel.setBorder(BorderFactory.createTitledBorder("Detalji knjige"));
        
        formaPanel.add(new JLabel("ID:"));
        txtId = new JTextField();
        formaPanel.add(txtId);
        
        formaPanel.add(new JLabel("Naslov:"));
        txtNaslov = new JTextField();
        formaPanel.add(txtNaslov);
        
        formaPanel.add(new JLabel("Autor:"));
        txtAutor = new JTextField();
        formaPanel.add(txtAutor);
        
        formaPanel.add(new JLabel("Status:"));
        cmbStatus = new JComboBox<>(Knjiga.StatusKnjige.values());
        formaPanel.add(cmbStatus);
        
        formaPanel.add(new JLabel("Žanr:"));
        txtZanr = new JTextField();
        formaPanel.add(txtZanr);
        
        
        JPanel dugmadPanel = new JPanel(new FlowLayout());
        JButton btnDodaj = new JButton("Dodaj");
        JButton btnIzmeni = new JButton("Izmeni");
        JButton btnObrisi = new JButton("Obriši");
        JButton btnOcisti = new JButton("Očisti");
        
        btnDodaj.addActionListener(e -> dodajKnjigu());
        btnIzmeni.addActionListener(e -> izmeniKnjigu());
        btnObrisi.addActionListener(e -> obrisiKnjigu());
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
                txtId.setText(tableModel.getValueAt(red, 0).toString());
                txtNaslov.setText(tableModel.getValueAt(red, 1).toString());
                txtAutor.setText(tableModel.getValueAt(red, 2).toString());
                cmbStatus.setSelectedItem(Knjiga.StatusKnjige.valueOf(tableModel.getValueAt(red, 3).toString()));
                txtZanr.setText(tableModel.getValueAt(red, 4).toString());
            }
        });
    }
    
    private void ucitajPodatke() {
        tableModel.setRowCount(0);
        for (Knjiga k : km.getKnjige()) {
            Object[] red = {
                k.getId(),
                k.getNaslov(),
                k.getAutor(),
                k.getStatus().name(),
                k.getZanr().getNaziv()
            };
            tableModel.addRow(red);
        }
    }
    
    private void filtrirajKnjige() {
        String naslov = txtFilterNaslov.getText().trim();
        String autor = txtFilterAutor.getText().trim();
        String zanr = txtFilterZanr.getText().trim();
        
        ArrayList<Knjiga> filtrirane = km.filtrirajKnjige(naslov, autor, zanr, null, null, null);
        
        tableModel.setRowCount(0);
        for (Knjiga k : filtrirane) {
            Object[] red = {
                k.getId(),
                k.getNaslov(),
                k.getAutor(),
                k.getStatus().name(),
                k.getZanr().getNaziv()
            };
            tableModel.addRow(red);
        }
    }
    
    private void dodajKnjigu() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String naslov = txtNaslov.getText().trim();
            String autor = txtAutor.getText().trim();
            Knjiga.StatusKnjige status = (Knjiga.StatusKnjige) cmbStatus.getSelectedItem();
            String zanr = txtZanr.getText().trim();
            
            if (naslov.isEmpty() || autor.isEmpty() || zanr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sva polja moraju biti popunjena!");
                return;
            }
            
            km.dodajKnjigu(id, naslov, autor,  new Zanr(zanr),status);
            ucitajPodatke();
            ocistiPolja();
            JOptionPane.showMessageDialog(this, "Knjiga uspešno dodata!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID mora biti broj!");
        }
    }
    
    private void izmeniKnjigu() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String naslov = txtNaslov.getText().trim();
            String autor = txtAutor.getText().trim();
            Knjiga.StatusKnjige status = (Knjiga.StatusKnjige) cmbStatus.getSelectedItem();
            String zanr = txtZanr.getText().trim();
            
            if (naslov.isEmpty() || autor.isEmpty() || zanr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Sva polja moraju biti popunjena!");
                return;
            }
            
            km.izmeniKnjigu(id, naslov, autor,  new Zanr(zanr),status);
            ucitajPodatke();
            ocistiPolja();
            JOptionPane.showMessageDialog(this, "Knjiga uspešno izmenjena!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID mora biti broj!");
        }
    }
    
    private void obrisiKnjigu() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            int potvrda = JOptionPane.showConfirmDialog(this, 
                "Da li ste sigurni da želite obrisati ovu knjigu?",
                "Potvrda brisanja", JOptionPane.YES_NO_OPTION);
            
            if (potvrda == JOptionPane.YES_OPTION) {
                km.obrisiKnjigu(id);
                ucitajPodatke();
                ocistiPolja();
                JOptionPane.showMessageDialog(this, "Knjiga uspešno obrisana!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "ID mora biti broj!");
        }
    }
    
    private void ocistiPolja() {
        txtId.setText("");
        txtNaslov.setText("");
        txtAutor.setText("");
        txtZanr.setText("");
        cmbStatus.setSelectedIndex(0);
        table.clearSelection();
    }
}