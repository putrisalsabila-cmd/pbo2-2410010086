// Nama : Putri Sal Sabila
// NPM  : 2410010086
package id.ac.uniska.pbo2.uts;

public record Barang(String nama, Kategori kategori, long harga, int jumlah) {

    public long subtotal() {
        return harga * jumlah;
    }
}
