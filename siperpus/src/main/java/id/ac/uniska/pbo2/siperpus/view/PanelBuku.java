package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;

/**
 * Halaman data buku. Hanya menyusun komponen dan menampilkan data.
 * CATATAN: initComponents() ditulis manual; buat ulang lewat GUI Builder agar .form terbentuk.
 */
public class PanelBuku extends JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final BukuTableModel model = new BukuTableModel();

    private JButton tambahButton;
    private JButton ubahButton;
    private JButton hapusButton;
    private JTextField cariField;
    private JButton cariButton;
    private JTable bukuTable;
    private JLabel statusLabel;

    public PanelBuku() {
        initComponents();
        cariField.putClientProperty("JTextField.placeholderText", "Kode, judul, atau penulis");
        bukuTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        bukuTable.getColumnModel().getColumn(1).setPreferredWidth(260);
        bukuTable.getColumnModel().getColumn(2).setPreferredWidth(160);
        bukuTable.getSelectionModel().addListSelectionListener(e -> perbaruiTombol());
        perbaruiTombol();
    }

    private void initComponents() {
        JPanel atasPanel = new JPanel(new BorderLayout());
        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JPanel cariPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tambahButton = new JButton("Tambah");
        ubahButton = new JButton("Ubah");
        hapusButton = new JButton("Hapus");
        cariField = new JTextField(18);
        cariButton = new JButton("Cari");
        bukuTable = new JTable(model);
        statusLabel = new JLabel(" ");

        tombolPanel.add(tambahButton);
        tombolPanel.add(ubahButton);
        tombolPanel.add(hapusButton);
        cariPanel.add(cariField);
        cariPanel.add(cariButton);
        atasPanel.add(tombolPanel, BorderLayout.WEST);
        atasPanel.add(cariPanel, BorderLayout.EAST);

        bukuTable.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2 && bukuTable.getSelectedRow() >= 0) {
                    ubahButton.doClick();
                }
            }
        });

        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new BorderLayout(0, 8));
        add(atasPanel, BorderLayout.NORTH);
        add(new JScrollPane(bukuTable), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    public JButton getTambahButton() {
        return tambahButton;
    }

    public JButton getUbahButton() {
        return ubahButton;
    }

    public JButton getHapusButton() {
        return hapusButton;
    }

    public JButton getCariButton() {
        return cariButton;
    }

    public JTextField getCariField() {
        return cariField;
    }

    public String getKataKunci() {
        return cariField.getText().trim();
    }

    public void tampilkanData(List<Buku> data) {
        model.setData(data);
        statusLabel.setText("Menampilkan " + data.size() + " buku");
        perbaruiTombol();
    }

    /** Buku pada baris yang dipilih, atau null jika belum ada yang dipilih. */
    public Buku getBukuTerpilih() {
        int baris = bukuTable.getSelectedRow();
        return baris < 0 ? null : model.get(bukuTable.convertRowIndexToModel(baris));
    }

    /** Membuka form buku. Mengembalikan null jika pengguna membatalkan. */
    public Buku tampilkanDialog(String judul, Buku awal) {
        return new DialogBuku(SwingUtilities.getWindowAncestor(this), judul, awal).tampilkan();
    }

    public void tampilkanInfo(String pesan) {
        statusLabel.setText(pesan);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }

    private void perbaruiTombol() {
        boolean adaPilihan = bukuTable.getSelectedRow() >= 0;
        ubahButton.setEnabled(adaPilihan);
        hapusButton.setEnabled(adaPilihan);
    }
}
