/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import java.time.LocalDate;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
/**
 *
 * @author USER
 */
public class PanelPeminjaman extends javax.swing.JPanel {
private final BarisLaporanTableModel model = new BarisLaporanTableModel();
    /**
     * Creates new form PanelPinjaman
     */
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
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        atasPanel = new javax.swing.JPanel();
        peminjamanBaruLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        anggotaLabel = new javax.swing.JLabel();
        tanggalPinjamLabel = new javax.swing.JLabel();
        bukuLabel = new javax.swing.JLabel();
        anggotaCombo = new javax.swing.JComboBox<>();
        tanggalPinjamField = new javax.swing.JTextField();
        bukuCombo = new javax.swing.JComboBox<>();
        pinjamButton = new javax.swing.JButton();
        tengahPanel = new javax.swing.JPanel();
        belumKembaliLabel = new javax.swing.JLabel();
        peminjamanScrollPane = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        kembaliPanel = new javax.swing.JPanel();
        tanggalKembaliLabel = new javax.swing.JLabel();
        tanggalKembaliField = new javax.swing.JTextField();
        kembalikanButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 16));

        atasPanel.setLayout(new java.awt.BorderLayout(0, 6));

        peminjamanBaruLabel.setText("Peminjaman baru");
        atasPanel.add(peminjamanBaruLabel, java.awt.BorderLayout.NORTH);

        formPanel.setLayout(new java.awt.GridBagLayout());

        anggotaLabel.setText("Anggota");
        formPanel.add(anggotaLabel, new java.awt.GridBagConstraints());

        tanggalPinjamLabel.setText("Tanggal pinjam");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        formPanel.add(tanggalPinjamLabel, gridBagConstraints);

        bukuLabel.setText("Buku");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        formPanel.add(bukuLabel, gridBagConstraints);

        anggotaCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        formPanel.add(anggotaCombo, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        formPanel.add(tanggalPinjamField, gridBagConstraints);

        bukuCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        formPanel.add(bukuCombo, gridBagConstraints);

        pinjamButton.setText("Pinjam");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        formPanel.add(pinjamButton, gridBagConstraints);

        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);

        add(atasPanel, java.awt.BorderLayout.CENTER);

        tengahPanel.setEnabled(false);
        tengahPanel.setLayout(new java.awt.BorderLayout(0, 8));

        belumKembaliLabel.setText("Buku yang belum dikembalikan");
        tengahPanel.add(belumKembaliLabel, java.awt.BorderLayout.NORTH);

        peminjamanTable.setModel(model);
        peminjamanScrollPane.setViewportView(peminjamanTable);

        tengahPanel.add(peminjamanScrollPane, java.awt.BorderLayout.CENTER);

        bawahPanel.setLayout(new java.awt.BorderLayout());

        kembaliPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        tanggalKembaliLabel.setText("Tanggal Kembali");
        kembaliPanel.add(tanggalKembaliLabel);

        tanggalKembaliField.addActionListener(this::tanggalKembaliFieldActionPerformed);
        kembaliPanel.add(tanggalKembaliField);

        kembalikanButton.setText("Kembalikan");
        kembalikanButton.setEnabled(false);
        kembaliPanel.add(kembalikanButton);

        bawahPanel.add(kembaliPanel, java.awt.BorderLayout.CENTER);

        statusLabel.setText("  ");
        bawahPanel.add(statusLabel, java.awt.BorderLayout.SOUTH);

        tengahPanel.add(bawahPanel, java.awt.BorderLayout.SOUTH);

        add(tengahPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void tanggalKembaliFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tanggalKembaliFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tanggalKembaliFieldActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Anggota> anggotaCombo;
    private javax.swing.JLabel anggotaLabel;
    private javax.swing.JPanel atasPanel;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JLabel belumKembaliLabel;
    private javax.swing.JComboBox<Buku> bukuCombo;
    private javax.swing.JLabel bukuLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel kembaliPanel;
    private javax.swing.JButton kembalikanButton;
    private javax.swing.JLabel peminjamanBaruLabel;
    private javax.swing.JScrollPane peminjamanScrollPane;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JButton pinjamButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JTextField tanggalKembaliField;
    private javax.swing.JLabel tanggalKembaliLabel;
    private javax.swing.JTextField tanggalPinjamField;
    private javax.swing.JLabel tanggalPinjamLabel;
    private javax.swing.JPanel tengahPanel;
    // End of variables declaration//GEN-END:variables
}


