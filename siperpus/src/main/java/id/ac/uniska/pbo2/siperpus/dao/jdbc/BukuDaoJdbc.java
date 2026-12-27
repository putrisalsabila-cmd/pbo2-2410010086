package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Implementasi BukuDao dengan MySQL. */
public class BukuDaoJdbc implements BukuDao {

    private static final String SELECT = "SELECT id, kode, judul, penulis, tahun, stok FROM buku ";

    @Override
    public List<Buku> semua() {
        return daftar(SELECT + "ORDER BY kode", null);
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        return daftar(SELECT + "WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ? ORDER BY kode",
                "%" + kataKunci + "%");
    }

    @Override
    public Buku cariId(int id) {
        return satu(SELECT + "WHERE id = ?", String.valueOf(id), true);
    }

    @Override
    public Buku cariKode(String kode) {
        return satu(SELECT + "WHERE kode = ?", kode, false);
    }

    @Override
    public Buku tambah(Buku b) {
        String sql = "INSERT INTO buku (kode, judul, penulis, tahun, stok) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, b.kode());
            ps.setString(2, b.judul());
            ps.setString(3, b.penulis());
            ps.setInt(4, b.tahun());
            ps.setInt(5, b.stok());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return b.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Buku gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Buku b) {
        String sql = "UPDATE buku SET kode = ?, judul = ?, penulis = ?, tahun = ?, stok = ? WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, b.kode());
            ps.setString(2, b.judul());
            ps.setString(3, b.penulis());
            ps.setInt(4, b.tahun());
            ps.setInt(5, b.stok());
            ps.setInt(6, b.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Buku gagal diperbarui.", e);
        }
    }

    @Override
    public void hapus(int id) {
        String sql = "DELETE FROM buku WHERE id = ?";
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Buku gagal dihapus. "
                    + "Buku yang sudah pernah dipinjam tidak dapat dihapus.", e);
        }
    }

    private List<Buku> daftar(String sql, String pola) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (pola != null) {
                ps.setString(1, pola);
                ps.setString(2, pola);
                ps.setString(3, pola);
            }
            try (ResultSet rs = ps.executeQuery()) {
                List<Buku> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(baca(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Daftar buku gagal dibaca.", e);
        }
    }

    private Buku satu(String sql, String nilai, boolean angka) {
        try (Connection conn = Database.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (angka) {
                ps.setInt(1, Integer.parseInt(nilai));
            } else {
                ps.setString(1, nilai);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? baca(rs) : null;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal dibaca.", e);
        }
    }

    private Buku baca(ResultSet rs) throws SQLException {
        return new Buku(rs.getInt("id"), rs.getString("kode"), rs.getString("judul"),
                rs.getString("penulis"), rs.getInt("tahun"), rs.getInt("stok"));
    }
}
