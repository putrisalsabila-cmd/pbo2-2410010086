package id.ac.uniska.pbo2.siperpus.view;

import java.awt.BorderLayout;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.KeyStroke;
import javax.swing.WindowConstants;

/**
 * Jendela utama bertab dengan menu File dan Bantuan.
 * CATATAN: initComponents() ditulis manual; buat ulang lewat GUI Builder agar .form terbentuk.
 */
public class JendelaUtama extends JFrame {

    private final List<Runnable> aksiSaatDibuka = new ArrayList<>();

    private JTabbedPane halamanTab;
    private JMenuItem keluarItem;
    private JMenuItem tentangItem;

    public JendelaUtama(String judul) {
        initComponents();
        setTitle(judul);
        setSize(1100, 640);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        halamanTab = new JTabbedPane();
        halamanTab.addChangeListener(e -> halamanTabStateChanged());
        add(halamanTab, BorderLayout.CENTER);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        fileMenu.setMnemonic(KeyEvent.VK_F);
        keluarItem = new JMenuItem("Keluar");
        keluarItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q,
                Toolkit.getDefaultToolkit().getMenuShortcutKeyMaskEx()));
        keluarItem.addActionListener(e -> keluarItemActionPerformed());
        fileMenu.add(keluarItem);
        JMenu bantuanMenu = new JMenu("Bantuan");
        bantuanMenu.setMnemonic(KeyEvent.VK_B);
        tentangItem = new JMenuItem("Tentang");
        tentangItem.addActionListener(e -> tentangItemActionPerformed());
        bantuanMenu.add(tentangItem);
        menuBar.add(fileMenu);
        menuBar.add(bantuanMenu);
        setJMenuBar(menuBar);
    }

    private void halamanTabStateChanged() {
        // Data dimuat ulang setiap tab dibuka, misalnya stok buku setelah ada peminjaman
        int indeks = halamanTab.getSelectedIndex();
        if (indeks >= 0 && indeks < aksiSaatDibuka.size()) {
            aksiSaatDibuka.get(indeks).run();
        }
    }

    private void keluarItemActionPerformed() {
        dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
    }

    private void tentangItemActionPerformed() {
        JOptionPane.showMessageDialog(this,
                "SiPerpus\nContoh proyek Pemrograman Berbasis Objek 2\nUNISKA Banjarmasin",
                "Tentang", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tambahHalaman(String judul, JPanel panel, Runnable saatDibuka) {
        aksiSaatDibuka.add(saatDibuka);
        halamanTab.addTab(judul, panel);
    }
}
