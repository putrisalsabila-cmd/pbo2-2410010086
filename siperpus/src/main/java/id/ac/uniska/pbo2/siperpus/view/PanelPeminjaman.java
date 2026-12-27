package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * Halaman peminjaman dan pengembalian. Hanya menyusun komponen dan menampilkan data;
 * seluruh aturan ada di PeminjamanService.
 * CATATAN: initComponents() ditulis manual; buat ulang lewat GUI Builder agar .form terbentuk.
 */
public class PanelPeminjaman extends JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();

    private JLabel peminjamanBaruLabel;
    private JLabel anggotaLabel;
    private JComboBox<Anggota> anggotaCombo;
    private JLabel tanggalPinjamLabel;
    private JTextField tanggalPinjamField;
    private JLabel bukuLabel;
    private JComboBox<Buku> bukuCombo;
    private JButton pinjamButton;
    private JLabel belumKembaliLabel;
    private JTable peminjamanTable;
    private JLabel tanggalKembaliLabel;
    private JTextField tanggalKembaliField;
    private JButton kembalikanButton;
    private JLabel statusLabel;

    public PanelPeminjaman() {
        initComponents();
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
        // Tombol Kembalikan hanya aktif jika ada baris yang dipilih
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }

    private void initComponents() {
        peminjamanBaruLabel = new JLabel("Peminjaman baru");
        anggotaLabel = new JLabel("Anggota");
        anggotaCombo = new JComboBox<>(new DefaultComboBoxModel<Anggota>());
        tanggalPinjamLabel = new JLabel("Tanggal pinjam");
        tanggalPinjamField = new JTextField(10);
        bukuLabel = new JLabel("Buku");
        bukuCombo = new JComboBox<>(new DefaultComboBoxModel<Buku>());
        pinjamButton = new JButton("Pinjam");
        belumKembaliLabel = new JLabel("Buku yang belum dikembalikan");
        peminjamanTable = new JTable(model);
        tanggalKembaliLabel = new JLabel("Tanggal kembali");
        tanggalKembaliField = new JTextField(10);
        kembalikanButton = new JButton("Kembalikan");
        kembalikanButton.setEnabled(false);
        statusLabel = new JLabel(" ");

        // formPanel: Grid Bag Layout
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(2, 4, 2, 4);
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0;
        c.gridy = 0;
        formPanel.add(anggotaLabel, c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        formPanel.add(anggotaCombo, c);
        c.gridx = 2;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0;
        formPanel.add(tanggalPinjamLabel, c);
        c.gridx = 3;
        formPanel.add(tanggalPinjamField, c);
        c.gridx = 0;
        c.gridy = 1;
        formPanel.add(bukuLabel, c);
        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        formPanel.add(bukuCombo, c);
        c.gridx = 3;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 0;
        formPanel.add(pinjamButton, c);

        JPanel atasPanel = new JPanel(new BorderLayout(0, 6));
        atasPanel.add(peminjamanBaruLabel, BorderLayout.NORTH);
        atasPanel.add(formPanel, BorderLayout.CENTER);

        JPanel kembaliPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        kembaliPanel.add(tanggalKembaliLabel);
        kembaliPanel.add(tanggalKembaliField);
        kembaliPanel.add(kembalikanButton);
        JPanel bawahPanel = new JPanel(new BorderLayout(0, 8));
        bawahPanel.add(kembaliPanel, BorderLayout.CENTER);
        bawahPanel.add(statusLabel, BorderLayout.SOUTH);

        JPanel tengahPanel = new JPanel(new BorderLayout(0, 6));
        tengahPanel.add(belumKembaliLabel, BorderLayout.NORTH);
        tengahPanel.add(new JScrollPane(peminjamanTable), BorderLayout.CENTER);
        tengahPanel.add(bawahPanel, BorderLayout.SOUTH);

        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new BorderLayout(0, 16));
        add(atasPanel, BorderLayout.NORTH);
        add(tengahPanel, BorderLayout.CENTER);
    }

    public JButton getPinjamButton() {
        return pinjamButton;
    }

    public JButton getKembalikanButton() {
        return kembalikanButton;
    }

    /** Mengisi tanggal pinjam dan tanggal kembali dengan nilai awal, biasanya hari ini. */
    public void setTanggal(String teks) {
        tanggalPinjamField.setText(teks);
        tanggalKembaliField.setText(teks);
    }

    public String getTanggalPinjam() {
        return tanggalPinjamField.getText();
    }

    public String getTanggalKembali() {
        return tanggalKembaliField.getText();
    }

    public Anggota getAnggotaTerpilih() {
        return (Anggota) anggotaCombo.getSelectedItem();
    }

    public Buku getBukuTerpilih() {
        return (Buku) bukuCombo.getSelectedItem();
    }

    /** Peminjaman pada baris tabel yang dipilih, atau null jika belum ada yang dipilih. */
    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        return baris < 0 ? null : model.get(peminjamanTable.convertRowIndexToModel(baris));
    }

    /** Mengisi pilihan anggota dan buku. Pilihan sebelumnya dipertahankan jika masih ada. */
    public void tampilkanPilihan(List<Anggota> anggota, List<Buku> buku) {
        Anggota anggotaLama = getAnggotaTerpilih();
        Buku bukuLama = getBukuTerpilih();

        DefaultComboBoxModel<Anggota> modelAnggota = new DefaultComboBoxModel<>();
        // addElement (bukan addAll) agar elemen pertama otomatis terpilih
        anggota.forEach(modelAnggota::addElement);
        anggotaCombo.setModel(modelAnggota);
        if (anggotaLama != null) {
            anggota.stream().filter(a -> a.id() == anggotaLama.id()).findFirst()
                    .ifPresent(modelAnggota::setSelectedItem);
        }

        DefaultComboBoxModel<Buku> modelBuku = new DefaultComboBoxModel<>();
        buku.forEach(modelBuku::addElement);
        bukuCombo.setModel(modelBuku);
        if (bukuLama != null) {
            buku.stream().filter(b -> b.id() == bukuLama.id()).findFirst()
                    .ifPresent(modelBuku::setSelectedItem);
        }
    }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> data, LocalDate acuan) {
        model.setData(data, acuan);
        kembalikanButton.setEnabled(false);
    }

    public void tampilkanInfo(String pesan) {
        statusLabel.setText(pesan);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Periksa Kembali", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pertanyaan) {
        return JOptionPane.showConfirmDialog(this, pertanyaan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION;
    }

    /** Menampilkan Anggota dan Buku di Combo Box dengan teks yang mudah dibaca. */
    private static class PenampilPilihan extends DefaultListCellRenderer {

        @Override
        public Component getListCellRendererComponent(JList<?> list, Object nilai, int indeks,
                boolean dipilih, boolean fokus) {
            super.getListCellRendererComponent(list, nilai, indeks, dipilih, fokus);
            if (nilai instanceof Anggota a) {
                setText(a.npm() + "  " + a.nama());
            } else if (nilai instanceof Buku b) {
                setText(b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")");
            }
            return this;
        }
    }
}
