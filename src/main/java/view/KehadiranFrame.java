package view;

import dao.KehadiranDAO;
import model.Kehadiran;
import model.PendaftaranItem;
import report.ReportService;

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
import java.awt.Insets;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Date;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class KehadiranFrame extends JFrame {

    private final Color warnaHeaderBar   = new Color(13, 71, 161);    // #0D47A1 Biru Tua
    private final Color warnaHeaderTeks  = Color.WHITE;
    private final Color warnaBgForm      = new Color(255, 253, 231);  // #FFFDE7 Kuning Lembut
    private final Color warnaPanelBiru   = new Color(227, 242, 253);  // #E3F2FD Biru Lembut
    private final Color warnaBorder      = new Color(144, 202, 249);  // #90CAF9 Border Biru
    private final Color warnaTeksDongker = new Color(10, 25, 47);     // #0A192F Teks Dongker

    private final Color borderSimpan     = new Color(25, 118, 210);
    private final Color borderUbah       = new Color(0, 137, 123);
    private final Color borderHapus      = new Color(211, 47, 47);
    private final Color borderReset      = new Color(120, 144, 156);

    private final Font fontJudul  = new Font("Poppins", Font.BOLD, 18);
    private final Font fontSub    = new Font("Poppins", Font.BOLD, 13);
    private final Font fontLabel  = new Font("Poppins", Font.PLAIN, 13);
    private final Font fontTombol = new Font("Poppins", Font.BOLD, 12);

    private JComboBox<PendaftaranItem> cbPendaftaran;
    private JSpinner spPertemuan;
    private JTextField txtTanggal;
    private JComboBox<String> cbStatus;
    private JTextField txtKeterangan;
    private JLabel lblKelayakan;

    private JButton btnSimpan, btnUbah, btnHapus, btnReset, btnCetakLaporan, btnKembali;

    private JComboBox<String> cbFilterPeserta;
    private JComboBox<String> cbFilterStatus;
    private JTextField txtCari;
    private JTable tblKehadiran;
    private DefaultTableModel tableModel;
    private JLabel lblStatistik;

    private final KehadiranDAO kehadiranDAO = new KehadiranDAO();
    private int selectedIdKehadiran = -1;

    public KehadiranFrame() {
        initComponents();
        loadComboPendaftaran();
        loadDataTabel();
        resetForm();

        setSize(1140, 680);
        setMinimumSize(new Dimension(1000, 620));
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Modul Kehadiran Peserta - SIKURSUS Desktop");

        JPanel panelUtama = new JPanel(new BorderLayout());
        panelUtama.setBackground(warnaBgForm);

        // ===== HEADER BAR BIRU TUA (#0D47A1) =====
        JPanel panelHeader = new JPanel(new BorderLayout());
        panelHeader.setBackground(warnaHeaderBar);
        panelHeader.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel lblHeader = new JLabel("Manajemen Kehadiran Peserta Kursus");
        lblHeader.setFont(fontJudul);
        lblHeader.setForeground(warnaHeaderTeks);

        JPanel headerActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        headerActions.setOpaque(false);

        btnCetakLaporan = createStyledButton("Cetak Laporan", borderSimpan, 145);
        btnKembali      = createStyledButton("Kembali ke Dashboard", borderHapus, 180);

        headerActions.add(btnCetakLaporan);
        headerActions.add(btnKembali);

        panelHeader.add(lblHeader, BorderLayout.WEST);
        panelHeader.add(headerActions, BorderLayout.EAST);

        // ===== BODY SPLIT =====
        JPanel panelBody = new JPanel(new BorderLayout(16, 0));
        panelBody.setBackground(warnaBgForm);
        panelBody.setBorder(new EmptyBorder(15, 18, 15, 18));

        // --- PANEL KIRI: FORM KEHADIRAN ---
        JPanel panelKiri = new JPanel(new BorderLayout(0, 10));
        panelKiri.setBackground(warnaBgForm);
        panelKiri.setPreferredSize(new Dimension(400, 100));
        panelKiri.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(warnaBorder, 1),
                "Form Input Kehadiran",
                TitledBorder.LEFT, TitledBorder.TOP,
                fontSub, warnaTeksDongker));

        JPanel formGrid = new JPanel(new GridBagLayout());
        formGrid.setBackground(warnaBgForm);

        cbPendaftaran = new JComboBox<>();
        cbPendaftaran.setFont(fontLabel);
        cbPendaftaran.setBackground(Color.WHITE);

        spPertemuan = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
        spPertemuan.setFont(fontLabel);

        txtTanggal = new JTextField(LocalDate.now().toString());
        txtTanggal.setFont(fontLabel);
        txtTanggal.setBackground(Color.WHITE);

        cbStatus = new JComboBox<>(new String[]{"Hadir", "Izin", "Sakit", "Alpha"});
        cbStatus.setFont(fontLabel);
        cbStatus.setBackground(Color.WHITE);

        txtKeterangan = new JTextField();
        txtKeterangan.setFont(fontLabel);
        txtKeterangan.setBackground(Color.WHITE);

        addGridRow(formGrid, 0, new JLabel("Peserta / Pendaftaran"), cbPendaftaran);
        addGridRow(formGrid, 1, new JLabel("Pertemuan Ke-"), spPertemuan);
        addGridRow(formGrid, 2, new JLabel("Tanggal (YYYY-MM-DD)"), txtTanggal);
        addGridRow(formGrid, 3, new JLabel("Status Kehadiran"), cbStatus);
        addGridRow(formGrid, 4, new JLabel("Keterangan"), txtKeterangan);

        JPanel panelKelayakan = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        panelKelayakan.setBackground(warnaPanelBiru);
        panelKelayakan.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, warnaBorder));
        lblKelayakan = new JLabel("Persentase Hadir: - | Status Sertifikat: -");
        lblKelayakan.setFont(new Font("Poppins", Font.BOLD, 12));
        lblKelayakan.setForeground(warnaTeksDongker);
        panelKelayakan.add(lblKelayakan);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        panelTombol.setBackground(warnaBgForm);

        btnSimpan = createStyledButton("Simpan", borderSimpan, 84);
        btnUbah   = createStyledButton("Ubah", borderUbah, 82);
        btnHapus  = createStyledButton("Hapus", borderHapus, 82);
        btnReset  = createStyledButton("Reset", borderReset, 82);

        panelTombol.add(btnSimpan);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        JPanel panelBawahKiri = new JPanel(new BorderLayout());
        panelBawahKiri.add(panelKelayakan, BorderLayout.NORTH);
        panelBawahKiri.add(panelTombol, BorderLayout.SOUTH);

        panelKiri.add(formGrid, BorderLayout.NORTH);
        panelKiri.add(panelBawahKiri, BorderLayout.SOUTH);

        // --- PANEL KANAN: RIWAYAT KEHADIRAN & FILTER PER PESERTA ---
        JPanel panelKanan = new JPanel(new BorderLayout(0, 10));
        panelKanan.setBackground(warnaPanelBiru);
        panelKanan.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(warnaBorder, 1),
                "Daftar Riwayat Kehadiran Peserta (Klik Judul Kolom untuk Urutkan)",
                TitledBorder.LEFT, TitledBorder.TOP,
                fontSub, warnaTeksDongker));

        JPanel panelCari = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        panelCari.setBackground(warnaPanelBiru);

        JLabel lblFilterPeserta = new JLabel("Peserta:");
        lblFilterPeserta.setFont(fontSub);
        lblFilterPeserta.setForeground(warnaTeksDongker);

        cbFilterPeserta = new JComboBox<>(new String[]{"Semua Peserta"});
        cbFilterPeserta.setFont(fontLabel);
        cbFilterPeserta.setBackground(Color.WHITE);
        cbFilterPeserta.setPreferredSize(new Dimension(185, 28));

        JLabel lblFilterStatus = new JLabel("Status:");
        lblFilterStatus.setFont(fontSub);
        lblFilterStatus.setForeground(warnaTeksDongker);

        cbFilterStatus = new JComboBox<>(new String[]{"Semua", "Hadir", "Izin", "Sakit", "Alpha"});
        cbFilterStatus.setFont(fontLabel);
        cbFilterStatus.setBackground(Color.WHITE);

        JLabel lblCari = new JLabel("Cari:");
        lblCari.setFont(fontSub);
        lblCari.setForeground(warnaTeksDongker);

        txtCari = new JTextField(11);
        txtCari.setFont(fontLabel);
        txtCari.setBackground(Color.WHITE);

        panelCari.add(lblFilterPeserta);
        panelCari.add(cbFilterPeserta);
        panelCari.add(lblFilterStatus);
        panelCari.add(cbFilterStatus);
        panelCari.add(lblCari);
        panelCari.add(txtCari);

        String[] kolom = {"ID", "No. Reg", "Peserta", "Kelas", "Pertemuan", "Tanggal", "Status", "Keterangan"};
        tableModel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 0) {
                    return Integer.class;
                }
                return String.class;
            }
        };

        tblKehadiran = new JTable(tableModel);
        tblKehadiran.setFont(fontLabel);
        tblKehadiran.setRowHeight(26);
        tblKehadiran.setForeground(warnaTeksDongker);
        tblKehadiran.getTableHeader().setFont(fontSub);
        tblKehadiran.getTableHeader().setForeground(warnaTeksDongker);
        tblKehadiran.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(tableModel);
        sorter.setComparator(4, (String a, String b) -> {
            int numA = Integer.parseInt(a.replaceAll("\\D+", ""));
            int numB = Integer.parseInt(b.replaceAll("\\D+", ""));
            return Integer.compare(numA, numB);
        });
        tblKehadiran.setRowSorter(sorter);

        tblKehadiran.getColumnModel().getColumn(0).setPreferredWidth(42);
        tblKehadiran.getColumnModel().getColumn(1).setPreferredWidth(75);
        tblKehadiran.getColumnModel().getColumn(2).setPreferredWidth(155);
        tblKehadiran.getColumnModel().getColumn(3).setPreferredWidth(95);
        tblKehadiran.getColumnModel().getColumn(4).setPreferredWidth(95);
        tblKehadiran.getColumnModel().getColumn(5).setPreferredWidth(95);
        tblKehadiran.getColumnModel().getColumn(6).setPreferredWidth(65);
        tblKehadiran.getColumnModel().getColumn(7).setPreferredWidth(145);

        JScrollPane scrollPane = new JScrollPane(tblKehadiran);

        JPanel panelStat = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        panelStat.setBackground(warnaBgForm);
        panelStat.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, warnaBorder));
        lblStatistik = new JLabel("Rekapitulasi: Total 0 | Hadir: 0 | Izin: 0 | Sakit: 0 | Alpha: 0");
        lblStatistik.setFont(fontSub);
        lblStatistik.setForeground(warnaTeksDongker);
        panelStat.add(lblStatistik);

        panelKanan.add(panelCari, BorderLayout.NORTH);
        panelKanan.add(scrollPane, BorderLayout.CENTER);
        panelKanan.add(panelStat, BorderLayout.SOUTH);

        panelBody.add(panelKiri, BorderLayout.WEST);
        panelBody.add(panelKanan, BorderLayout.CENTER);

        panelUtama.add(panelHeader, BorderLayout.NORTH);
        panelUtama.add(panelBody, BorderLayout.CENTER);
        setContentPane(panelUtama);

        // ===== EVENT LISTENERS =====
        btnSimpan.addActionListener(e -> simpanData());
        btnUbah.addActionListener(e -> ubahData());
        btnHapus.addActionListener(e -> hapusData());
        btnReset.addActionListener(e -> resetForm());
        btnKembali.addActionListener(e -> kembaliKeDashboard());

        btnCetakLaporan.addActionListener(e -> {
            String peserta = cbFilterPeserta.getSelectedItem() != null
                    ? cbFilterPeserta.getSelectedItem().toString() : "Semua Peserta";
            String status = cbFilterStatus.getSelectedItem() != null
                    ? cbFilterStatus.getSelectedItem().toString() : "Semua";
            ReportService.tampilkanLaporanKehadiran(peserta, status);
        });

        cbPendaftaran.addActionListener(e -> updateInfoKelayakan());
        cbFilterPeserta.addActionListener(e -> loadDataTabel());
        cbFilterStatus.addActionListener(e -> loadDataTabel());

        txtCari.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                loadDataTabel();
            }
        });

        tblKehadiran.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                pilihBarisTabel();
            }
        });
    }

    private JButton createStyledButton(String text, Color borderColor, int width) {
        JButton btn = new JButton(text);
        btn.setFont(fontTombol);
        btn.setBackground(new Color(235, 238, 242));
        btn.setForeground(warnaTeksDongker);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createLineBorder(borderColor, 1));
        btn.setPreferredSize(new Dimension(width, 32));
        return btn;
    }

    private void addGridRow(JPanel panel, int row, JLabel label, Component comp) {
        label.setFont(fontLabel);
        label.setForeground(warnaTeksDongker);

        GridBagConstraints cLabel = new GridBagConstraints();
        cLabel.gridx = 0; cLabel.gridy = row;
        cLabel.anchor = GridBagConstraints.WEST;
        cLabel.insets = new Insets(8, 12, 4, 12);
        panel.add(label, cLabel);

        GridBagConstraints cComp = new GridBagConstraints();
        cComp.gridx = 0; cComp.gridy = row;
        cComp.anchor = GridBagConstraints.EAST;
        cComp.fill = GridBagConstraints.HORIZONTAL;
        cComp.weightx = 1.0;
        cComp.insets = new Insets(8, 160, 4, 12);
        panel.add(comp, cComp);
    }

    private void loadComboPendaftaran() {
        cbPendaftaran.removeAllItems();
        cbFilterPeserta.removeAllItems();
        cbFilterPeserta.addItem("Semua Peserta");

        Set<String> namaUnik = new LinkedHashSet<>();
        try {
            List<PendaftaranItem> items = kehadiranDAO.getDaftarPendaftaran();
            for (PendaftaranItem item : items) {
                cbPendaftaran.addItem(item);
                String label = item.getLabel();
                if (label.contains("|") && label.contains("(")) {
                    String nama = label.substring(label.indexOf("|") + 1, label.lastIndexOf("(")).trim();
                    namaUnik.add(nama);
                }
            }
            for (String nama : namaUnik) {
                cbFilterPeserta.addItem(nama);
            }
            updateInfoKelayakan();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data pendaftaran: " + e.getMessage());
        }
    }

    private void updateInfoKelayakan() {
        PendaftaranItem item = (PendaftaranItem) cbPendaftaran.getSelectedItem();
        if (item == null) {
            lblKelayakan.setText("Persentase Hadir: - | Status Sertifikat: -");
            return;
        }
        try {
            double persen = kehadiranDAO.hitungPersentaseHadir(item.getIdPendaftaran());
            String statusSertifikat = persen >= 75.0 ? "LAYAK SERTIFIKAT" : "BELUM LAYAK (<75%)";
            lblKelayakan.setText(String.format("Hadir: %.0f%%  |  Sertifikat: %s", persen, statusSertifikat));
            lblKelayakan.setForeground(persen >= 75.0 ? new Color(0, 121, 107) : new Color(198, 40, 40));
        } catch (Exception ignored) {
        }
    }

    private void loadDataTabel() {
        tableModel.setRowCount(0);
        int hadir = 0, izin = 0, sakit = 0, alpha = 0;

        String keyword = txtCari.getText();
        String filterPeserta = cbFilterPeserta.getSelectedItem() != null
                ? cbFilterPeserta.getSelectedItem().toString() : "Semua Peserta";
        String filterStatus = cbFilterStatus.getSelectedItem() != null
                ? cbFilterStatus.getSelectedItem().toString() : "Semua";

        try {
            List<Kehadiran> list = kehadiranDAO.findAll(keyword);
            for (Kehadiran kh : list) {
                if (!filterPeserta.equals("Semua Peserta")
                        && !kh.getNamaPeserta().equalsIgnoreCase(filterPeserta)) {
                    continue;
                }
                if (!filterStatus.equals("Semua")
                        && !kh.getStatus().equalsIgnoreCase(filterStatus)) {
                    continue;
                }

                tableModel.addRow(new Object[]{
                    kh.getIdKehadiran(),
                    "REG-" + String.format("%03d", kh.getIdPendaftaran()),
                    kh.getNamaPeserta(),
                    kh.getNamaKelas(),
                    "Pertemuan " + kh.getPertemuan(),
                    kh.getTanggal().toString(),
                    kh.getStatus(),
                    kh.getKeterangan() != null ? kh.getKeterangan() : "-"
                });

                switch (kh.getStatus()) {
                    case "Hadir": hadir++; break;
                    case "Izin":  izin++;  break;
                    case "Sakit": sakit++; break;
                    case "Alpha": alpha++; break;
                }
            }
            lblStatistik.setText(String.format(
                "Rekapitulasi (%s): Total %d  |  Hadir: %d  |  Izin: %d  |  Sakit: %d  |  Alpha: %d",
                filterPeserta, tableModel.getRowCount(), hadir, izin, sakit, alpha
            ));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat tabel kehadiran: " + e.getMessage());
        }
    }

    private Kehadiran ambilInputForm() {
        PendaftaranItem selectedItem = (PendaftaranItem) cbPendaftaran.getSelectedItem();
        if (selectedItem == null) {
            JOptionPane.showMessageDialog(this, "Silakan pilih Peserta / Pendaftaran terlebih dahulu!");
            return null;
        }

        Date tanggalSql;
        try {
            tanggalSql = Date.valueOf(txtTanggal.getText().trim());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format tanggal salah! Gunakan format YYYY-MM-DD (contoh: 2026-12-13).");
            return null;
        }

        Kehadiran kh = new Kehadiran();
        kh.setIdKehadiran(selectedIdKehadiran);
        kh.setIdPendaftaran(selectedItem.getIdPendaftaran());
        kh.setPertemuan((Integer) spPertemuan.getValue());
        kh.setTanggal(tanggalSql);
        kh.setStatus((String) cbStatus.getSelectedItem());
        kh.setKeterangan(txtKeterangan.getText().trim());
        return kh;
    }

    private void simpanData() {
        Kehadiran kh = ambilInputForm();
        if (kh == null) return;

        try {
            if (kehadiranDAO.isDuplikatPertemuan(kh.getIdPendaftaran(), kh.getPertemuan(), -1)) {
                JOptionPane.showMessageDialog(this,
                        "Kehadiran peserta ini untuk Pertemuan ke-" + kh.getPertemuan() + " sudah tercatat!",
                        "Validasi Duplikasi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (kehadiranDAO.insert(kh)) {
                JOptionPane.showMessageDialog(this, "Data kehadiran berhasil disimpan.");
                loadDataTabel();
                updateInfoKelayakan();
                resetForm();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage());
        }
    }

    private void ubahData() {
        if (selectedIdKehadiran == -1) {
            JOptionPane.showMessageDialog(this, "Pilih salah satu baris data pada tabel terlebih dahulu!");
            return;
        }

        Kehadiran kh = ambilInputForm();
        if (kh == null) return;

        try {
            if (kehadiranDAO.isDuplikatPertemuan(kh.getIdPendaftaran(), kh.getPertemuan(), selectedIdKehadiran)) {
                JOptionPane.showMessageDialog(this,
                        "Kehadiran peserta ini untuk Pertemuan ke-" + kh.getPertemuan() + " sudah ada di baris lain!",
                        "Validasi Duplikasi", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (kehadiranDAO.update(kh)) {
                JOptionPane.showMessageDialog(this, "Data kehadiran berhasil diperbarui.");
                loadDataTabel();
                updateInfoKelayakan();
                resetForm();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal mengubah data: " + e.getMessage());
        }
    }

    private void hapusData() {
        if (selectedIdKehadiran == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data kehadiran yang ingin dihapus dari tabel!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus data kehadiran ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (konfirmasi == JOptionPane.YES_OPTION) {
            try {
                if (kehadiranDAO.delete(selectedIdKehadiran)) {
                    JOptionPane.showMessageDialog(this, "Data kehadiran berhasil dihapus.");
                    loadDataTabel();
                    updateInfoKelayakan();
                    resetForm();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + e.getMessage());
            }
        }
    }

    private void resetForm() {
        selectedIdKehadiran = -1;
        if (cbPendaftaran.getItemCount() > 0) {
            cbPendaftaran.setSelectedIndex(0);
        }
        spPertemuan.setValue(1);
        txtTanggal.setText(LocalDate.now().toString());
        cbStatus.setSelectedIndex(0);
        txtKeterangan.setText("");
        tblKehadiran.clearSelection();

        btnSimpan.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
        updateInfoKelayakan();
    }

    private void pilihBarisTabel() {
        int viewRow = tblKehadiran.getSelectedRow();
        if (viewRow == -1) return;

        int row = tblKehadiran.convertRowIndexToModel(viewRow);

        selectedIdKehadiran = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        String regStr = tableModel.getValueAt(row, 1).toString().replace("REG-", "").trim();
        int idPendaftaran = Integer.parseInt(regStr);

        for (int i = 0; i < cbPendaftaran.getItemCount(); i++) {
            if (cbPendaftaran.getItemAt(i).getIdPendaftaran() == idPendaftaran) {
                cbPendaftaran.setSelectedIndex(i);
                break;
            }
        }

        String pertemuanStr = tableModel.getValueAt(row, 4).toString().replace("Pertemuan ", "").trim();
        spPertemuan.setValue(Integer.parseInt(pertemuanStr));
        txtTanggal.setText(tableModel.getValueAt(row, 5).toString());
        cbStatus.setSelectedItem(tableModel.getValueAt(row, 6).toString());

        String ket = tableModel.getValueAt(row, 7).toString();
        txtKeterangan.setText(ket.equals("-") ? "" : ket);

        btnSimpan.setEnabled(false);
        btnUbah.setEnabled(true);
        btnHapus.setEnabled(true);
    }

    private void kembaliKeDashboard() {
        for (Frame frame : Frame.getFrames()) {
            if (frame instanceof DashboardFrame && frame.isDisplayable()) {
                frame.setVisible(true);
                frame.toFront();
                break;
            }
        }
        dispose();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new KehadiranFrame().setVisible(true));
    }
}