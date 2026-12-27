package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.print.PrinterException;
import java.io.File;
import java.nio.file.Path;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.TableModel;

/**
 * Halaman laporan: daftar peminjaman dengan penyaring, dan rekap per buku.
 * CATATAN: initComponents() ditulis manual; buat ulang lewat GUI Builder agar .form terbentuk.
 */
public class PanelLaporan extends JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model kedua JTable
    private final BarisLaporanTableModel peminjamanModel = new BarisLaporanTableModel();
    private final RekapBukuTableModel rekapModel = new RekapBukuTableModel();

    private JTextField dariField;
    private JTextField sampaiField;
    private JComboBox<StatusPeminjaman> statusCombo;
    private JButton tampilkanButton;
    private JTabbedPane jenisLaporanTab;
    private JTable peminjamanTable;
    private JTable rekapTable;
    private JLabel ringkasanLabel;
    private JButton eksporButton;
    private JButton cetakButton;

    public PanelLaporan() {
        initComponents();
        dariField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        sampaiField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(200);
        rekapTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        rekapTable.getColumnModel().getColumn(1).setPreferredWidth(280);
    }

    private void initComponents() {
        dariField = new JTextField(8);
        sampaiField = new JTextField(8);
        statusCombo = new JComboBox<>(new DefaultComboBoxModel<>(StatusPeminjaman.values()));
        tampilkanButton = new JButton("Tampilkan");
        peminjamanTable = new JTable(peminjamanModel);
        rekapTable = new JTable(rekapModel);
        jenisLaporanTab = new JTabbedPane();
        jenisLaporanTab.addTab("Daftar Peminjaman", new JScrollPane(peminjamanTable));
        jenisLaporanTab.addTab("Rekap per Buku", new JScrollPane(rekapTable));
        ringkasanLabel = new JLabel(" ");
        eksporButton = new JButton("Ekspor CSV");
        cetakButton = new JButton("Cetak");

        JPanel penyaringPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        penyaringPanel.add(new JLabel("Tanggal pinjam dari"));
        penyaringPanel.add(dariField);
        penyaringPanel.add(new JLabel("sampai"));
        penyaringPanel.add(sampaiField);
        penyaringPanel.add(new JLabel("Status"));
        penyaringPanel.add(statusCombo);
        penyaringPanel.add(tampilkanButton);

        JPanel tombolPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        tombolPanel.add(eksporButton);
        tombolPanel.add(cetakButton);
        JPanel bawahPanel = new JPanel(new BorderLayout());
        bawahPanel.add(ringkasanLabel, BorderLayout.WEST);
        bawahPanel.add(tombolPanel, BorderLayout.EAST);

        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new BorderLayout(0, 8));
        add(penyaringPanel, BorderLayout.NORTH);
        add(jenisLaporanTab, BorderLayout.CENTER);
        add(bawahPanel, BorderLayout.SOUTH);
    }

    public JButton getTampilkanButton() {
        return tampilkanButton;
    }

    public JButton getEksporButton() {
        return eksporButton;
    }

    public JButton getCetakButton() {
        return cetakButton;
    }

    public void setRentang(String dari, String sampai) {
        dariField.setText(dari);
        sampaiField.setText(sampai);
    }

    public String getDari() {
        return dariField.getText();
    }

    public String getSampai() {
        return sampaiField.getText();
    }

    public StatusPeminjaman getStatus() {
        return (StatusPeminjaman) statusCombo.getSelectedItem();
    }

    public void tampilkanLaporan(List<BarisLaporan> peminjaman, List<RekapBuku> rekap,
            LocalDate acuan) {
        peminjamanModel.setData(peminjaman, acuan);
        rekapModel.setData(rekap);
    }

    public void tampilkanRingkasan(String teks) {
        ringkasanLabel.setText(teks);
    }

    /** Judul tab yang sedang dibuka, dipakai untuk nama file dan judul cetakan. */
    public String getJudulLaporanAktif() {
        return jenisLaporanTab.getTitleAt(jenisLaporanTab.getSelectedIndex());
    }

    /** Model tabel pada tab yang sedang dibuka, dipakai untuk ekspor CSV. */
    public TableModel getModelAktif() {
        return jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanModel : rekapModel;
    }

    /** Meminta pengguna memilih lokasi file CSV. Mengembalikan null jika dibatalkan. */
    public Path pilihFileCsv(String namaAwal) {
        JFileChooser pemilih = new JFileChooser();
        pemilih.setSelectedFile(new File(namaAwal));
        pemilih.setFileFilter(new FileNameExtensionFilter("File CSV (*.csv)", "csv"));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return null;
        }
        File file = pemilih.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getParentFile(), file.getName() + ".csv");
        }
        return file.toPath();
    }

    /** Mencetak tabel pada tab aktif. Mengembalikan false jika pengguna membatalkan. */
    public boolean cetakTabelAktif(String judul) throws PrinterException {
        JTable tabel = jenisLaporanTab.getSelectedIndex() == 0 ? peminjamanTable : rekapTable;
        return tabel.print(JTable.PrintMode.FIT_WIDTH, new MessageFormat(judul),
                new MessageFormat("Halaman {0}"));
    }

    public void tampilkanInfo(String pesan) {
        ringkasanLabel.setText(pesan);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Periksa Kembali", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Tidak Dapat Diproses", JOptionPane.ERROR_MESSAGE);
    }
}
