// Nama : Putri Sal Sabila
// NPM  : 2410010086
package id.ac.uniska.pbo2.uts;

public enum Kategori {
    // urutannya harus sama dengan isi JComboBox di tab Design
    ALAT_TULIS("Alat Tulis"),
    MAKANAN("Makanan"),
    MINUMAN("Minuman"),
    LAINNYA("Lainnya");

    private final String label;

    Kategori(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
