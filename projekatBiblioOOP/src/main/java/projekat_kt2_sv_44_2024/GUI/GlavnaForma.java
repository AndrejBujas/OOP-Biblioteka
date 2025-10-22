package projekat_kt2_sv_44_2024.GUI;

import javax.swing.*;
import java.awt.*;
import projekat_kt2_sv_44_2024.Managers.*;

public class GlavnaForma extends JFrame {
    private String uloga;
    private String korisnickoIme;
    
    private AdministratorManager am;
    private BibliotekarManager bm;
    private ClanManager cm;
    private KnjigaManager km;
    private RezervacijaManager rm;
    private CenovnikManager cvm;
    private ClanskaKartaManager ckm;
    //private DodatnaUslugaManager dum;
    private UslugaManager um;
    
    public GlavnaForma(String uloga, String korisnickoIme,
                      AdministratorManager am, BibliotekarManager bm, ClanManager cm,
                      KnjigaManager km, RezervacijaManager rm, CenovnikManager cvm,
                      ClanskaKartaManager ckm, UslugaManager um) {
        this.uloga = uloga;
        this.korisnickoIme = korisnickoIme;
        this.am = am;
        this.bm = bm;
        this.cm = cm;
        this.km = km;
        this.rm = rm;
        this.cvm = cvm;
        this.ckm = ckm;
        this.um = um;
        
        setTitle("Bibliotekarski Sistem - " + uloga);
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        inicijalizujKomponente();
    }
    
    private void inicijalizujKomponente() {
        setLayout(new BorderLayout(10, 10));
        
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        headerPanel.setBackground(new Color(52, 73, 94));
        
        JLabel lblNaslov = new JLabel("Biblioteka A");
        lblNaslov.setFont(new Font("Arial", Font.BOLD, 20));
        lblNaslov.setForeground(Color.WHITE);
        
        JLabel lblKorisnik = new JLabel("Prijavljeni: " + korisnickoIme + " (" + uloga + ")");
        lblKorisnik.setForeground(Color.WHITE);
        
        headerPanel.add(lblNaslov, BorderLayout.WEST);
        headerPanel.add(lblKorisnik, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
        
        
        JPanel menuPanel = kreirajMeniPanel();
        add(menuPanel, BorderLayout.CENTER);
        
        
        JPanel footerPanel = new JPanel();
        JButton btnOdjava = new JButton("Odjavi se");
        btnOdjava.addActionListener(e -> odjava());
        footerPanel.add(btnOdjava);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    private JPanel kreirajMeniPanel() {
        JPanel panel = new JPanel(new GridLayout(0, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        if (uloga.equals("Administrator")) {
            panel.add(kreirajMeniDugme("Upravljanje Zaposlenim", 
                e -> new ZaposleniForma(am, bm).setVisible(true)));
            panel.add(kreirajMeniDugme("Upravljanje Članovima", 
                e -> new ClanoviForma(cm, ckm, cvm).setVisible(true)));
            panel.add(kreirajMeniDugme("Upravljanje Knjigama", 
                e -> new KnjigeForma(km).setVisible(true)));
            panel.add(kreirajMeniDugme("Upravljanje Rezervacijama", 
                e -> new RezervacijeForma(rm, km, cm, cvm, uloga, korisnickoIme).setVisible(true)));
            panel.add(kreirajMeniDugme("Cenovnik", 
                e -> new CenovnikForma(cvm,um).setVisible(true)));
            panel.add(kreirajMeniDugme("Izveštaji", 
                e -> new IzvestajiForma(am, bm, cm, km, rm, cvm).setVisible(true)));
            panel.add(kreirajMeniDugme("Chart-ovi", 
                e -> new ChartForma(am, bm, cm, km, rm, cvm).setVisible(true)));
        } else if (uloga.equals("Bibliotekar")) {
            panel.add(kreirajMeniDugme("Učlanjenje Članova", 
                e -> new ClanoviForma(cm, ckm, cvm).setVisible(true)));
            panel.add(kreirajMeniDugme("Pregled Knjiga", 
                e -> new KnjigeForma(km).setVisible(true)));
            panel.add(kreirajMeniDugme("Upravljanje Rezervacijama", 
                e -> new RezervacijeForma(rm, km, cm, cvm, uloga, korisnickoIme).setVisible(true)));
            panel.add(kreirajMeniDugme("Izdavanje Knjiga", 
                e -> new IzdavanjeForma(rm, km, cm, cvm).setVisible(true)));
            panel.add(kreirajMeniDugme("Vraćanje Knjiga", 
                e -> new VracanjeForma(rm, km, cm, cvm).setVisible(true)));
            panel.add(kreirajMeniDugme("Produžavanje Članarina", 
                e -> new ProduzavanjeClanarineForma(cm, cvm).setVisible(true)));
        } else if (uloga.equals("Clan")) {
            panel.add(kreirajMeniDugme("Pregled Knjiga", 
                e -> new PregledKnjigaClanForma(km, rm).setVisible(true)));
            panel.add(kreirajMeniDugme("Moje Rezervacije", 
                e -> new MojeRezervacijeForma(rm, km, cm, korisnickoIme).setVisible(true)));
            panel.add(kreirajMeniDugme("Nova Rezervacija", 
                e -> new NovaRezervacijaClanForma(rm, km, cm, cvm, korisnickoIme).setVisible(true)));
            panel.add(kreirajMeniDugme("Moj Profil", 
                e -> new ProfilForma(cm, korisnickoIme).setVisible(true)));
        }
        
        return panel;
    }
    
    private JButton kreirajMeniDugme(String tekst, java.awt.event.ActionListener akcija) {
        JButton btn = new JButton(tekst);
        btn.setPreferredSize(new Dimension(200, 80));
        btn.setFont(new Font("Arial", Font.PLAIN, 14));
        btn.addActionListener(akcija);
        return btn;
    }
    
    private void odjava() {
        
        am.sacuvaj();
        bm.sacuvaj();
        cm.sacuvaj();
        km.sacuvaj();
        rm.sacuvaj();
        cvm.sacuvaj();
        ckm.sacuvaj();
        um.sacuvaj();
        
        dispose();
        SwingUtilities.invokeLater(() -> {
            LoginForma login = new LoginForma(am, bm, cm, km, rm, cvm, ckm, um);
            login.setVisible(true);
        });
    }
}
