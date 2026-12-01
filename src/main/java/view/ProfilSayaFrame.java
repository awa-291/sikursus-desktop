package view;

import dao.UserDAO;
import model.User;
import util.PasswordUtil;
import util.UserSession;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Insets;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ProfilSayaFrame extends JFrame {

    // ===== SKEMA WARNA & FONT KONSISTEN DENGAN SIKURSUS =====
    private final Color warnaHeaderBar   = new Color(13, 71, 161);
    private final Color warnaHeaderTeks  = Color.WHITE;
    private final Color warnaBgForm      = new Color(255, 253, 231);
    private final Color warnaPanelBiru   = new Color(227, 242, 253);
    private final Color warnaReadOnly    = new Color(238, 242, 246);
    private final Color warnaBorder      = new Color(144, 202, 249);
    private final Color warnaTeksDongker = new Color(10, 25, 47);

    private final Color btnSimpanColor   = new Color(25, 118, 210);
    private final Color btnPasswordColor = new Color(0, 137, 123);
    private final Color btnFotoColor     = new Color(84, 110, 122);
    private final Color btnKembaliColor  = new Color(211, 47, 47);

    private final Font fontJudul  = new Font("Poppins", Font.BOLD, 18);
    private final Font fontSub    = new Font("Poppins", Font.BOLD, 13);
    private final Font fontLabel  = new Font("Poppins", Font.PLAIN, 13);
    private final Font fontTombol = new Font("Poppins", Font.BOLD, 12);

    // Komponen Bagian A: Data Akun & Edit Profil
    private JLabel lblFotoPreview;
    private JTextField txtUsername, txtRole, txtStatusAkun;
    private JTextField txtNamaLengkap, txtEmail, txtNoHp;
    private JButton btnPilihFoto, btnSimpanProfil;
    private String pathFotoTerpilih = "";

    // Komponen Bagian B: Ganti Password
    private JPasswordField txtPassLama, txtPassBaru, txtKonfirmasiPass;
    private JButton btnGantiPassword, btnKembaliDashboard;

    private final UserDAO userDAO = new UserDAO();
    private User currentUser;

    public ProfilSayaFrame() {
        initComponents();
        loadProfilDariSession();

        setSize(980, 660);
        setMinimumSize(new Dimension(900, 610));
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Profil Saya - SIKURSUS Desktop");

        JPanel panelUtama = new JPanel(new BorderLayout());
        panelUtama.setBackground(warnaBgForm);

        // Header Bar
        JPanel panelHeader = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelHeader.setBackground(warnaHeaderBar);
        panelHeader.setPreferredSize(new Dimension(100, 48));

        JLabel lblHeader = new JLabel("Profil Saya & Pengaturan Akun");
        lblHeader.setFont(fontJudul);
        lblHeader.setForeground(warnaHeaderTeks);
        panelHeader.add(lblHeader);

        // Body 2 Kolom (Kiri: Edit Profil, Kanan: Ganti Password)
        JPanel panelBody = new JPanel(new GridLayout(1, 2, 16, 0));
        panelBody.setBackground(warnaBgForm);
        panelBody.setBorder(new EmptyBorder(15, 18, 10, 18));

        // ================= BAGIAN A: EDIT PROFIL =================
        JPanel panelKiri = new JPanel(new BorderLayout(0, 10));
        panelKiri.setBackground(warnaBgForm);
        panelKiri.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(warnaBorder, 1),
                "Bagian A - Informasi Akun & Edit Profil",
                TitledBorder.LEFT, TitledBorder.TOP,
                fontSub, warnaTeksDongker));

        // Panel Foto Profil di Atas Form Kiri
        JPanel panelFoto = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        panelFoto.setBackground(warnaPanelBiru);
        panelFoto.setBorder(new EmptyBorder(4, 8, 4, 8));

        lblFotoPreview = new JLabel("Foto Profil", SwingConstants.CENTER);
        lblFotoPreview.setPreferredSize(new Dimension(86, 86));
        lblFotoPreview.setOpaque(true);
        lblFotoPreview.setBackground(Color.WHITE);
        lblFotoPreview.setForeground(warnaTeksDongker);
        lblFotoPreview.setFont(new Font("Poppins", Font.PLAIN, 11));
        lblFotoPreview.setBorder(BorderFactory.createLineBorder(warnaHeaderBar, 1));

        JPanel panelFotoInfo = new JPanel();
        panelFotoInfo.setLayout(new BoxLayout(panelFotoInfo, BoxLayout.Y_AXIS));
        panelFotoInfo.setBackground(warnaPanelBiru);

        JLabel lblFotoHint = new JLabel("Foto Profil Pengguna (JPG / PNG)");
        lblFotoHint.setFont(fontLabel);
        lblFotoHint.setForeground(warnaTeksDongker);

        btnPilihFoto = createStyledButton("Pilih Foto...", btnFotoColor, 130);
        panelFotoInfo.add(lblFotoHint);
        panelFotoInfo.add(Box.createVerticalStrut(6));
        panelFotoInfo.add(btnPilihFoto);

        panelFoto.add(lblFotoPreview);
        panelFoto.add(panelFotoInfo);

        // Form Field Bagian A
        JPanel formProfil = new JPanel(new GridBagLayout());
        formProfil.setBackground(warnaBgForm);

        txtUsername    = createReadOnlyField();
        txtRole        = createReadOnlyField();
        txtStatusAkun  = createReadOnlyField();
        txtNamaLengkap = createEditableField();
        txtEmail       = createEditableField();
        txtNoHp        = createEditableField();

        addGridRow(formProfil, 0, new JLabel("Username"), txtUsername);
        addGridRow(formProfil, 1, new JLabel("Role"), txtRole);
        addGridRow(formProfil, 2, new JLabel("Status Akun"), txtStatusAkun);
        addGridRow(formProfil, 3, new JLabel("Nama Lengkap"), txtNamaLengkap);
        addGridRow(formProfil, 4, new JLabel("Email"), txtEmail);
        addGridRow(formProfil, 5, new JLabel("Nomor HP"), txtNoHp);

        btnSimpanProfil = createStyledButton("Simpan Perubahan", btnSimpanColor, 175);
        JPanel panelBtnKiri = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        panelBtnKiri.setBackground(warnaBgForm);
        panelBtnKiri.add(btnSimpanProfil);

        panelKiri.add(panelFoto, BorderLayout.NORTH);
        panelKiri.add(formProfil, BorderLayout.CENTER);
        panelKiri.add(panelBtnKiri, BorderLayout.SOUTH);

        // ================= BAGIAN B: GANTI PASSWORD =================
        JPanel panelKanan = new JPanel(new BorderLayout(0, 10));
        panelKanan.setBackground(warnaPanelBiru);
        panelKanan.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(warnaBorder, 1),
                "Bagian B - Keamanan & Ganti Password",
                TitledBorder.LEFT, TitledBorder.TOP,
                fontSub, warnaTeksDongker));

        JPanel formPassword = new JPanel(new GridBagLayout());
        formPassword.setBackground(warnaPanelBiru);

        txtPassLama       = new JPasswordField(14);
        txtPassBaru       = new JPasswordField(14);
        txtKonfirmasiPass = new JPasswordField(14);

        txtPassLama.setFont(fontLabel);
        txtPassBaru.setFont(fontLabel);
        txtKonfirmasiPass.setFont(fontLabel);

        addGridRow(formPassword, 0, new JLabel("Password Lama"), createPasswordWithEye(txtPassLama));
        addGridRow(formPassword, 1, new JLabel("Password Baru"), createPasswordWithEye(txtPassBaru));
        addGridRow(formPassword, 2, new JLabel("Konfirmasi Password Baru"), createPasswordWithEye(txtKonfirmasiPass));

        JLabel lblInfoKeamanan = new JLabel("<html><i>* Klik tombol 'Lihat' untuk menampilkan sandi.<br>* Password disimpan terenkripsi (PBKDF2 hash).<br>* Password baru harus berbeda dari password lama.</i></html>");
        lblInfoKeamanan.setFont(new Font("Poppins", Font.PLAIN, 11));
        lblInfoKeamanan.setForeground(warnaTeksDongker);

        GridBagConstraints cInfo = new GridBagConstraints();
        cInfo.gridx = 0; cInfo.gridy = 3;
        cInfo.gridwidth = 2;
        cInfo.anchor = GridBagConstraints.WEST;
        cInfo.insets = new Insets(12, 10, 4, 10);
        formPassword.add(lblInfoKeamanan, cInfo);

        btnGantiPassword = createStyledButton("Ubah Password", btnPasswordColor, 165);
        JPanel panelBtnKanan = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 8));
        panelBtnKanan.setBackground(warnaPanelBiru);
        panelBtnKanan.add(btnGantiPassword);

        panelKanan.add(formPassword, BorderLayout.NORTH);
        panelKanan.add(panelBtnKanan, BorderLayout.SOUTH);

        panelBody.add(panelKiri);
        panelBody.add(panelKanan);

        // ================= FOOTER: TOMBOL KELUAR KE DASHBOARD =================
        JPanel panelFooter = new JPanel(new FlowLayout(FlowLayout.RIGHT, 18, 10));
        panelFooter.setBackground(warnaBgForm);
        panelFooter.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, warnaBorder));

        btnKembaliDashboard = createStyledButton("Kembali ke Dashboard", btnKembaliColor, 195);
        panelFooter.add(btnKembaliDashboard);

        panelUtama.add(panelHeader, BorderLayout.NORTH);
        panelUtama.add(panelBody, BorderLayout.CENTER);
        panelUtama.add(panelFooter, BorderLayout.SOUTH);
        setContentPane(panelUtama);

        // Events
        btnPilihFoto.addActionListener(e -> pilihFotoProfil());
        btnSimpanProfil.addActionListener(e -> simpanPerubahanProfil());
        btnGantiPassword.addActionListener(e -> prosesGantiPassword());
        btnKembaliDashboard.addActionListener(e -> kembaliKeDashboard());
    }

    // Membungkus JPasswordField dengan tombol toggle "Lihat / Tutup"
    private JPanel createPasswordWithEye(JPasswordField passField) {
        JPanel wrapper = new JPanel(new BorderLayout(4, 0));
        wrapper.setOpaque(false);

        char defaultEcho = passField.getEchoChar();

        JToggleButton btnEye = new JToggleButton("Lihat");
        btnEye.setFont(new Font("Poppins", Font.BOLD, 11));
        btnEye.setForeground(warnaTeksDongker);
        btnEye.setBackground(Color.WHITE);
        btnEye.setFocusPainted(false);
        btnEye.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnEye.setPreferredSize(new Dimension(62, 26));

        btnEye.addActionListener(e -> {
            if (btnEye.isSelected()) {
                passField.setEchoChar((char) 0);
                btnEye.setText("Tutup");
            } else {
                passField.setEchoChar(defaultEcho);
                btnEye.setText("Lihat");
            }
        });

        wrapper.add(passField, BorderLayout.CENTER);
        wrapper.add(btnEye, BorderLayout.EAST);
        return wrapper;
    }

    private JTextField createReadOnlyField() {
        JTextField tf = new JTextField(18);
        tf.setFont(fontLabel);
        tf.setEditable(false);
        tf.setBackground(warnaReadOnly);
        tf.setForeground(warnaTeksDongker);
        return tf;
    }

    private JTextField createEditableField() {
        JTextField tf = new JTextField(18);
        tf.setFont(fontLabel);
        tf.setBackground(Color.WHITE);
        tf.setForeground(warnaTeksDongker);
        return tf;
    }

    private JButton createStyledButton(String text, Color bg, int width) {
        JButton btn = new JButton(text);
        btn.setFont(fontTombol);
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(width, 34));
        return btn;
    }

    private void addGridRow(JPanel panel, int row, JLabel label, Component comp) {
        label.setFont(fontLabel);
        label.setForeground(warnaTeksDongker);

        GridBagConstraints cLabel = new GridBagConstraints();
        cLabel.gridx = 0; cLabel.gridy = row;
        cLabel.anchor = GridBagConstraints.WEST;
        cLabel.insets = new Insets(6, 10, 6, 10);
        panel.add(label, cLabel);

        GridBagConstraints cComp = new GridBagConstraints();
        cComp.gridx = 1; cComp.gridy = row;
        cComp.fill = GridBagConstraints.HORIZONTAL;
        cComp.weightx = 1.0;
        cComp.insets = new Insets(6, 0, 6, 10);
        panel.add(comp, cComp);
    }

    // ===== AMBIL DATA LANGSUNG DARI SESSION USER LOGIN =====
    private void loadProfilDariSession() {
        currentUser = UserSession.getCurrentUser();
        if (currentUser == null) {
            JOptionPane.showMessageDialog(this, "Session user tidak ditemukan. Silakan login terlebih dahulu!");
            return;
        }

        try {
            User freshUser = userDAO.findByUsername(currentUser.getUsername());
            if (freshUser != null) {
                currentUser = freshUser;
                UserSession.setCurrentUser(freshUser);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        txtUsername.setText(currentUser.getUsername());
        txtRole.setText(currentUser.getRole());
        txtStatusAkun.setText(currentUser.getStatusAkun() != null ? currentUser.getStatusAkun() : "AKTIF");
        txtNamaLengkap.setText(currentUser.getNamaLengkap() != null ? currentUser.getNamaLengkap() : "");
        txtEmail.setText(currentUser.getEmail() != null ? currentUser.getEmail() : "");
        txtNoHp.setText(currentUser.getNoHp() != null ? currentUser.getNoHp() : "");

        pathFotoTerpilih = currentUser.getFotoProfil() != null ? currentUser.getFotoProfil() : "";
        tampilkanFoto(pathFotoTerpilih);
    }

    private void pilihFotoProfil() {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Pilih Foto Profil");
        chooser.setFileFilter(new FileNameExtensionFilter("File Gambar (JPG, PNG)", "jpg", "jpeg", "png"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            pathFotoTerpilih = file.getAbsolutePath();
            tampilkanFoto(pathFotoTerpilih);
        }
    }

    private void tampilkanFoto(String path) {
        if (path == null || path.trim().isEmpty()) {
            lblFotoPreview.setIcon(null);
            lblFotoPreview.setText("No Photo");
            return;
        }
        File file = new File(path);
        if (file.exists()) {
            ImageIcon rawIcon = new ImageIcon(path);
            Image scaled = rawIcon.getImage().getScaledInstance(84, 84, Image.SCALE_SMOOTH);
            lblFotoPreview.setText("");
            lblFotoPreview.setIcon(new ImageIcon(scaled));
        } else {
            lblFotoPreview.setIcon(null);
            lblFotoPreview.setText("No Photo");
        }
    }

    // ===== BAGIAN A: SIMPAN PERUBAHAN PROFIL =====
    private void simpanPerubahanProfil() {
        if (currentUser == null) return;

        String nama  = txtNamaLengkap.getText().trim();
        String email = txtEmail.getText().trim();
        String noHp  = txtNoHp.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama lengkap tidak boleh kosong!");
            return;
        }

        currentUser.setNamaLengkap(nama);
        currentUser.setEmail(email);
        currentUser.setNoHp(noHp);
        currentUser.setFotoProfil(pathFotoTerpilih);

        try {
            if (userDAO.updateProfil(currentUser)) {
                UserSession.setCurrentUser(currentUser);
                JOptionPane.showMessageDialog(this, "Perubahan profil berhasil disimpan ke database.");
            } else {
                JOptionPane.showMessageDialog(this, "Gagal memperbarui profil.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error database: " + ex.getMessage());
        }
    }

    // ===== BAGIAN B: VALIDASI & GANTI PASSWORD =====
    private void prosesGantiPassword() {
        if (currentUser == null) return;

        String passLama       = new String(txtPassLama.getPassword());
        String passBaru       = new String(txtPassBaru.getPassword());
        String konfirmasiPass = new String(txtKonfirmasiPass.getPassword());

        // 1. Cek password lama
        if (passLama.isEmpty() || !PasswordUtil.verify(passLama, currentUser.getPasswordHash())) {
            JOptionPane.showMessageDialog(this, "Password lama salah!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 2. Cek password baru kosong
        if (passBaru.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Password baru tidak boleh kosong!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 3. Cek konfirmasi password baru sama
        if (!passBaru.equals(konfirmasiPass)) {
            JOptionPane.showMessageDialog(this, "Konfirmasi password baru tidak sama!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 4. Cek password baru tidak boleh sama dengan password lama
        if (passBaru.equals(passLama)) {
            JOptionPane.showMessageDialog(this, "Password baru tidak boleh sama dengan password lama!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // 5. Hash password baru & simpan ke database
        try {
            String hashedBaru = PasswordUtil.hash(passBaru);
            if (userDAO.updatePassword(currentUser.getUsername(), hashedBaru)) {
                currentUser.setPasswordHash(hashedBaru);
                UserSession.setCurrentUser(currentUser);

                txtPassLama.setText("");
                txtPassBaru.setText("");
                txtKonfirmasiPass.setText("");

                JOptionPane.showMessageDialog(this, "Password berhasil diubah! Silakan gunakan password baru saat login berikutnya.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah password: " + ex.getMessage());
        }
    }

    // ===== KEMBALI KE DASHBOARD =====
    private void kembaliKeDashboard() {
        boolean dashboardAda = false;
        for (Frame frame : Frame.getFrames()) {
            if (frame instanceof DashboardFrame && frame.isDisplayable()) {
                frame.setVisible(true);
                frame.toFront();
                dashboardAda = true;
                break;
            }
        }
        if (!dashboardAda) {
            new DashboardFrame().setVisible(true);
        }
        dispose();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new ProfilSayaFrame().setVisible(true));
    }
}