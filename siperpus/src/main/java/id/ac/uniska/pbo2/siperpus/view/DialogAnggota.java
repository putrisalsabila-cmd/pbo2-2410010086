package id.ac.uniska.pbo2.siperpus.view;

import com.formdev.flatlaf.FlatLaf;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.util.Validator;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

/** Form tambah/ubah anggota. CATATAN: initComponents() ditulis manual (tanpa .form). */
public class DialogAnggota extends JDialog {

    private final int id;
    private Anggota hasil; // tetap null jika dibatalkan

    private JTextField npmField;
    private JTextField namaField;
    private JTextField prodiField;
    private JTextField emailField;
    private JLabel pesanLabel;
    private JButton batalButton;
    private JButton simpanButton;

    public DialogAnggota(Window pemilik, String judul, Anggota awal) {
        super(pemilik, judul, ModalityType.APPLICATION_MODAL);
        initComponents();
        id = awal == null ? 0 : awal.id();
        if (awal != null) {
            npmField.setText(awal.npm());
            namaField.setText(awal.nama());
            prodiField.setText(awal.prodi());
            emailField.setText(awal.email() == null ? "" : awal.email());
        }
        npmField.putClientProperty("JTextField.placeholderText", "10 digit angka");
        emailField.putClientProperty("JTextField.placeholderText", "Boleh dikosongkan");
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark() ? new Color(0xFF8A80) : new Color(0xC62828));
        getRootPane().setDefaultButton(simpanButton);
        pack();
        setLocationRelativeTo(pemilik);
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        npmField = new JTextField(24);
        namaField = new JTextField();
        prodiField = new JTextField();
        emailField = new JTextField();
        pesanLabel = new JLabel(" ");
        batalButton = new JButton("Batal");
        simpanButton = new JButton("Simpan");

        JPanel labelPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        JPanel isianPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        String[] teks = {"NPM", "Nama", "Prodi", "Email"};
        java.awt.Component[] isian = {npmField, namaField, prodiField, emailField};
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
        String pesan = Validator.npm(npmField.getText());
        if (pesan != null) {
            tandai(npmField, pesan);
            return;
        }
        pesan = Validator.wajibDiisi(namaField.getText(), "Nama");
        if (pesan != null) {
            tandai(namaField, pesan);
            return;
        }
        pesan = Validator.wajibDiisi(prodiField.getText(), "Prodi");
        if (pesan != null) {
            tandai(prodiField, pesan);
            return;
        }
        pesan = Validator.email(emailField.getText());
        if (pesan != null) {
            tandai(emailField, pesan);
            return;
        }
        String email = emailField.getText().isBlank() ? null : emailField.getText().trim();
        hasil = new Anggota(id, npmField.getText().trim(), namaField.getText().trim(),
                prodiField.getText().trim(), email);
        dispose();
    }

    private void tandai(JTextField field, String pesan) {
        pesanLabel.setText(pesan);
        field.requestFocusInWindow();
    }

    /** Menampilkan dialog dan menunggu sampai ditutup. */
    public Anggota tampilkan() {
        setVisible(true);
        return hasil;
    }
}
