package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Kehadiran;
import model.PendaftaranItem;

public class KehadiranDAO {

    public List<PendaftaranItem> getDaftarPendaftaran() throws SQLException {
        List<PendaftaranItem> list = new ArrayList<>();
        String sql = "SELECT p.id_pendaftaran, ps.nama AS nama_peserta, k.nama_kelas " +
                     "FROM pendaftaran p " +
                     "JOIN peserta ps ON p.id_peserta = ps.id_peserta " +
                     "JOIN kelas k ON p.id_kelas = k.id_kelas " +
                     "ORDER BY p.id_pendaftaran ASC";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id_pendaftaran");
                String label = "REG-" + String.format("%03d", id) + " | " +
                               rs.getString("nama_peserta") + " (" + rs.getString("nama_kelas") + ")";
                list.add(new PendaftaranItem(id, label));
            }
        }
        return list;
    }

    public List<PendaftaranItem> getDaftarKelas() throws SQLException {
        List<PendaftaranItem> list = new ArrayList<>();
        String sql = "SELECT id_kelas, nama_kelas FROM kelas ORDER BY nama_kelas ASC";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new PendaftaranItem(rs.getInt("id_kelas"), rs.getString("nama_kelas")));
            }
        }
        return list;
    }

    public List<PendaftaranItem> getPesertaByKelas(int idKelas) throws SQLException {
        List<PendaftaranItem> list = new ArrayList<>();
        String sql = "SELECT p.id_pendaftaran, ps.nama AS nama_peserta " +
                     "FROM pendaftaran p " +
                     "JOIN peserta ps ON p.id_peserta = ps.id_peserta " +
                     "WHERE p.id_kelas = ? ORDER BY ps.nama ASC";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idKelas);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new PendaftaranItem(rs.getInt("id_pendaftaran"), rs.getString("nama_peserta")));
                }
            }
        }
        return list;
    }

    public double hitungPersentaseHadir(int idPendaftaran) throws SQLException {
        String sql = "SELECT COUNT(*) AS total, " +
                     "SUM(CASE WHEN status = 'Hadir' THEN 1 ELSE 0 END) AS total_hadir " +
                     "FROM kehadiran WHERE id_pendaftaran = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPendaftaran);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total");
                    int hadir = rs.getInt("total_hadir");
                    return total == 0 ? 0.0 : (hadir * 100.0) / total;
                }
            }
        }
        return 0.0;
    }

    public List<Kehadiran> findAll(String keyword) throws SQLException {
        List<Kehadiran> list = new ArrayList<>();
        String sql = "SELECT kh.*, ps.nama AS nama_peserta, k.nama_kelas " +
                     "FROM kehadiran kh " +
                     "JOIN pendaftaran p ON kh.id_pendaftaran = p.id_pendaftaran " +
                     "JOIN peserta ps ON p.id_peserta = ps.id_peserta " +
                     "JOIN kelas k ON p.id_kelas = k.id_kelas " +
                     "WHERE ps.nama LIKE ? OR k.nama_kelas LIKE ? OR kh.status LIKE ? OR CAST(kh.pertemuan AS CHAR) LIKE ? " +
                     "ORDER BY kh.tanggal DESC, kh.id_kehadiran DESC";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + (keyword == null ? "" : keyword.trim()) + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            ps.setString(4, key);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Kehadiran kh = new Kehadiran();
                    kh.setIdKehadiran(rs.getInt("id_kehadiran"));
                    kh.setIdPendaftaran(rs.getInt("id_pendaftaran"));
                    kh.setPertemuan(rs.getInt("pertemuan"));
                    kh.setTanggal(rs.getDate("tanggal"));
                    kh.setStatus(rs.getString("status"));
                    kh.setKeterangan(rs.getString("keterangan"));
                    kh.setNamaPeserta(rs.getString("nama_peserta"));
                    kh.setNamaKelas(rs.getString("nama_kelas"));
                    kh.setInfoPendaftaran("REG-" + String.format("%03d", kh.getIdPendaftaran()) +
                                          " - " + kh.getNamaPeserta() + " (" + kh.getNamaKelas() + ")");
                    list.add(kh);
                }
            }
        }
        return list;
    }

    public boolean isDuplikatPertemuan(int idPendaftaran, int pertemuan, int excludeIdKehadiran) throws SQLException {
        String sql = "SELECT COUNT(*) FROM kehadiran WHERE id_pendaftaran = ? AND pertemuan = ? AND id_kehadiran <> ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idPendaftaran);
            ps.setInt(2, pertemuan);
            ps.setInt(3, excludeIdKehadiran);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    public boolean insert(Kehadiran kh) throws SQLException {
        String sql = "INSERT INTO kehadiran (id_pendaftaran, pertemuan, tanggal, status, keterangan) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kh.getIdPendaftaran());
            ps.setInt(2, kh.getPertemuan());
            ps.setDate(3, kh.getTanggal());
            ps.setString(4, kh.getStatus());
            ps.setString(5, kh.getKeterangan());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Kehadiran kh) throws SQLException {
        String sql = "UPDATE kehadiran SET id_pendaftaran = ?, pertemuan = ?, tanggal = ?, status = ?, keterangan = ? WHERE id_kehadiran = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, kh.getIdPendaftaran());
            ps.setInt(2, kh.getPertemuan());
            ps.setDate(3, kh.getTanggal());
            ps.setString(4, kh.getStatus());
            ps.setString(5, kh.getKeterangan());
            ps.setInt(6, kh.getIdKehadiran());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int idKehadiran) throws SQLException {
        String sql = "DELETE FROM kehadiran WHERE id_kehadiran = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idKehadiran);
            return ps.executeUpdate() > 0;
        }
    }
}