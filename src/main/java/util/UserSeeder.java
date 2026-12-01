package util;

import config.Database;
import dao.UserDAO;
import java.sql.Connection;
import java.sql.PreparedStatement;

public final class UserSeeder {

    private UserSeeder() {}

    public static void seedDefaultUsers() {
        try {
            UserDAO dao = new UserDAO();
            dao.updatePassword("admin", PasswordUtil.hash("admin@123"));
            dao.updatePassword("operator", PasswordUtil.hash("operator@123"));

            // Pastikan status akun keduanya AKTIF
            String sql = "UPDATE users SET status_akun = 'AKTIF' WHERE username IN ('admin', 'operator')";
            try (Connection conn = Database.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.executeUpdate();
            }

            System.out.println("Berhasil! Sandi admin = admin@123 dan operator = operator@123");
        } catch (Exception e) {
            System.err.println("Gagal menjalankan UserSeeder: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        seedDefaultUsers();
    }
}