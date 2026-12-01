package dao;

import config.Database;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import util.PasswordUtil;

public class UserDAO {

    public User authenticate(String username, char[] password) throws SQLException {
        User user = findByUsername(username);
        if (user == null) {
            return null;
        }
        if (user.getStatusAkun() != null && !user.getStatusAkun().equalsIgnoreCase("AKTIF")) {
            return null;
        }
        if (!PasswordUtil.verify(password, user.getPasswordHash())) {
            return null;
        }
        return user;
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username = ? LIMIT 1";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public boolean updateProfil(User user) throws SQLException {
        String sql = "UPDATE users SET nama_lengkap = ?, email = ?, no_hp = ?, foto_profil = ? WHERE username = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getNamaLengkap());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getNoHp());
            ps.setString(4, user.getFotoProfil());
            ps.setString(5, user.getUsername());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updatePassword(String username, String newPasswordHash) throws SQLException {
        String sql = "UPDATE users SET password_hash = ? WHERE username = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newPasswordHash);
            ps.setString(2, username);
            return ps.executeUpdate() > 0;
        }
    }

    private User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        try {
            u.setId(rs.getInt("id"));
        } catch (SQLException ignored) {
            try { u.setId(rs.getInt("id_user")); } catch (SQLException ignored2) {}
        }
        u.setUsername(rs.getString("username"));
        try {
            u.setPassword(rs.getString("password_hash"));
        } catch (SQLException ignored) {
            u.setPassword(rs.getString("password"));
        }
        u.setRole(rs.getString("role"));
        try { u.setNamaLengkap(rs.getString("nama_lengkap")); } catch (SQLException ignored) {}
        try { u.setEmail(rs.getString("email")); } catch (SQLException ignored) {}
        try { u.setNoHp(rs.getString("no_hp")); } catch (SQLException ignored) {}
        try {
            String status = rs.getString("status_akun");
            u.setStatusAkun(status != null ? status : "AKTIF");
        } catch (SQLException ignored) {
            u.setStatusAkun("AKTIF");
        }
        try { u.setFotoProfil(rs.getString("foto_profil")); } catch (SQLException ignored) {}
        return u;
    }
}