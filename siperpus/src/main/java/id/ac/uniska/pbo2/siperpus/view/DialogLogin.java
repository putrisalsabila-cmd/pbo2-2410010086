package id.ac.uniska.pbo2.siperpus.view;

import com.formdev.flatlaf.FlatLaf;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.KeyEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

/**
 * Form login petugas.
 * CATATAN: initComponents() ditulis manual; buat ulang lewat GUI Builder agar .form terbentuk.
 */
public class DialogLogin extends JDialog {

    private JLabel judulLabel;
    private JLabel keteranganLabel;
    private JTextField usernameField;
    private JPasswordField kataSandiField;
    private JLabel pesanLabel;
    private JButton batalButton;
    private JButton masukButton;

    /** Membuat dialog login. */
    public DialogLogin() {
        super((Window) null, ModalityType.APPLICATION_MODAL);
        initComponents();
        // Kode tambahan yang tidak tersedia di jendela Properties
        judulLabel.putClientProperty("FlatLaf.styleClass", "h2");
        keteranganLabel.putClientProperty("FlatLaf.style", "foreground: $Label.disabledForeground");
        kataSandiField.putClientProperty("JPasswordField.showRevealButton", true);
        pesanLabel.putClientProperty("FlatLaf.styleClass", "small");
        pesanLabel.setForeground(FlatLaf.isLafDark() ? new Color(0xFF8A80) : new Color(0xC62828));
        getRootPane().setDefaultButton(masukButton);
        pack();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setTitle("Masuk ke SiPerpus");
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        judulLabel = new JLabel("SiPerpus");
        keteranganLabel = new JLabel("Masuk dengan akun petugas perpustakaan");
        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setDisplayedMnemonic(KeyEvent.VK_U);
        usernameField = new JTextField(22);
        usernameLabel.setLabelFor(usernameField);
        JLabel kataSandiLabel = new JLabel("Kata sandi");
        kataSandiLabel.setDisplayedMnemonic(KeyEvent.VK_K);
        kataSandiField = new JPasswordField();
        kataSandiLabel.setLabelFor(kataSandiField);
        pesanLabel = new JLabel(" ");
        batalButton = new JButton("Batal");
        masukButton = new JButton("Masuk");

        JPanel isiPanel = new JPanel(new GridLayout(0, 1, 0, 6));
        isiPanel.setBorder(BorderFactory.createEmptyBorder(24, 28, 8, 28));
        isiPanel.add(judulLabel);
        isiPanel.add(keteranganLabel);
        isiPanel.add(usernameLabel);
        isiPanel.add(usernameField);
        isiPanel.add(kataSandiLabel);
        isiPanel.add(kataSandiField);
        isiPanel.add(pesanLabel);

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombolPanel.setBorder(BorderFactory.createEmptyBorder(8, 28, 24, 28));
        tombolPanel.add(batalButton);
        tombolPanel.add(masukButton);

        batalButton.addActionListener(e -> batalButtonActionPerformed());

        add(isiPanel, BorderLayout.CENTER);
        add(tombolPanel, BorderLayout.SOUTH);
    }

    private void batalButtonActionPerformed() {
        dispose();
    }

    // Listener tombol Masuk dipasang oleh LoginController melalui getter berikut
    public JButton getMasukButton() {
        return masukButton;
    }

    public String getUsername() {
        return usernameField.getText();
    }

    /** Kata sandi sebagai char[] agar dapat dihapus dari memori setelah dipakai. */
    public char[] getKataSandi() {
        return kataSandiField.getPassword();
    }

    public void tampilkanPesan(String pesan) {
        pesanLabel.setText(pesan);
    }

    public void kosongkanKataSandi() {
        kataSandiField.setText("");
        kataSandiField.requestFocusInWindow();
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Masuk", JOptionPane.ERROR_MESSAGE);
    }
}
