package id.ac.uniska.pbo2.siperpus.dao;

/**
 * Kegagalan teknis saat mengakses data, misalnya MySQL mati. Dibuat unchecked karena
 * jarang dapat diperbaiki di tempat pemanggilan; controller menampilkan pesannya.
 */
public class DataAksesException extends RuntimeException {

    public DataAksesException(String pesan) {
        super(pesan);
    }

    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
