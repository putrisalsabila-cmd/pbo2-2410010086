// Nama : Putri Sal Sabila
// NPM  : 2410010086
package id.ac.uniska.pbo2.uts;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.table.AbstractTableModel;

public class BarangTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "Nama Barang", "Kategori", "Harga", "Jumlah", "Subtotal"
    };
    private static final long BATAS_DISKON = 100_000;

    private final List<Barang> daftar = new ArrayList<>();

    @Override
    public int getRowCount() {
        return daftar.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        Barang barang = daftar.get(baris);
        return switch (kolom) {
            case 0 -> barang.nama();
            case 1 -> barang.kategori();
            case 2 -> rupiah(barang.harga());
            case 3 -> barang.jumlah();
            default -> rupiah(barang.subtotal());
        };
    }

    public void tambah(Barang barang) {
        daftar.add(barang);
        int baris = daftar.size() - 1;
        fireTableRowsInserted(baris, baris);
    }

    public boolean sudahAda(String nama) {
        for (Barang barang : daftar) {
            if (barang.nama().equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    public long total() {
        long total = 0;
        for (Barang barang : daftar) {
            total += barang.subtotal();
        }
        return total;
    }

    public long diskon() {
        // pembagian bilangan bulat otomatis membulatkan ke bawah
        return total() >= BATAS_DISKON ? total() / 10 : 0;
    }

    public long bayar() {
        return total() - diskon();
    }

    public static String rupiah(long nilai) {
        NumberFormat format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));
        format.setMaximumFractionDigits(0);
        return format.format(nilai);
    }
}
