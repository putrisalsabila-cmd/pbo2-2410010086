package id.ac.uniska.pbo2.siperpus.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.util.Validator;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.time.Year;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.WindowConstants;

/** Form tambah/ubah buku. CATATAN: initComponents() ditulis manual (tanpa .form). */
public class DialogBuku extends JDialog {

    private final int id;
    private Buku hasil; // tetap null jika dibatalkan

    private JTextField kodeField;
    private JTextField judulField;
    private JTextField penulisField;
    private JTextField tahunField;
    private JSpinner stokSpinner;
    private JLabel pesanLabel;
    private JButton batalButton;
    private JButton simpanButton;

    public DialogBuku(Window pemilik, String judul, Buku awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        initComponents();
        id = awal == null ? 0 : awal.id();
        if (awal != null) {
            kodeField.setText(awal.kode());
            judulField.setText(awal.judul());
            penulisField.setText(awal.penulis());
            tahunField.setText(String.valueOf(awal.tahun()));
            stokSpinner.setValue(awal.stok());
        }
        kodeField.putClientProperty("JTextField.placeholderText", "Contoh: PBO-001");
        tahunField.putClientProperty("JTextField.placeholderText", "Contoh: 2024");
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark() ? new Color(0xFF8A80) : new Color(0xC62828));
        getRootPane().setDefaultButton(simpanButton);
        pack();
        setLocationRelativeTo(pemilik);
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        kodeField = new JTextField(22);
        judulField = new JTextField();
        penulisField = new JTextField();
        tahunField = new JTextField();
        stokSpinner = new JSpinner(new SpinnerNumberModel(1, 0, 999, 1));
        pesanLabel = new JLabel(" ");
        batalButton = new JButton("Batal");
        simpanButton = new JButton("Simpan");

        JPanel labelPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        JPanel isianPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        String[] teks = {"Kode", "Judul", "Penulis", "Tahun terbit", "Stok"};
        java.awt.Component[] isian = {kodeField, judulField, penulisField, tahunField, stokSpinner};
        for (int i = 0; i < teks.length; i++) {
            JLabel label = new JLabel(teks[i]);
            label.setLabelFor(isian[i]);
            labelPanel.add(label);
            isianPanel.add(isian[i]);
        }
        JPanel formPanel = new JPanel(new BorderLayout(12, 0));
        formPanel.add(labelPanel, BorderLayout.WEST);
        formPanel.add(isianPanel, BorderLayout.CENTER);

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tombolPanel.add(batalButton);
        tombolPanel.add(simpanButton);
        JPanel bawahPanel = new JPanel(new BorderLayout(0, 8));
        bawahPanel.add(pesanLabel, BorderLayout.NORTH);
        bawahPanel.add(tombolPanel, BorderLayout.SOUTH);

        batalButton.addActionListener(e -> dispose());
        simpanButton.addActionListener(e -> simpan());

        JPanel isi = new JPanel(new BorderLayout(0, 12));
        isi.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        isi.add(formPanel, BorderLayout.CENTER);
        isi.add(bawahPanel, BorderLayout.SOUTH);
        setContentPane(isi);
    }

    private void simpan() {
        String pesan = Validator.kodeBuku(kodeField.getText());
        if (pesan != null) {
            tandai(kodeField, pesan);
            return;
        }
        pesan = Validator.wajibDiisi(judulField.getText(), "Judul");
        if (pesan != null) {
            tandai(judulField, pesan);
            return;
        }
        pesan = Validator.wajibDiisi(penulisField.getText(), "Penulis");
        if (pesan != null) {
            tandai(penulisField, pesan);
            return;
        }
        int tahunIni = Year.now().getValue();
        pesan = Validator.tahunTerbit(tahunField.getText(), tahunIni);
        if (pesan != null) {
            tandai(tahunField, pesan);
            return;
        }
        hasil = new Buku(id, kodeField.getText().trim().toUpperCase(), judulField.getText().trim(),
                penulisField.getText().trim(), Integer.parseInt(tahunField.getText().trim()),
                (Integer) stokSpinner.getValue());
        dispose();
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    /** Menampilkan dialog dan menunggu sampai ditutup. */
    public Buku tampilkan() {
        setVisible(true);
        return hasil;
    }
}
