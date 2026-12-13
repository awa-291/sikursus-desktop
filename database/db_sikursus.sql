-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 13, 2026 at 09:37 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `db_sikursus`
--

-- --------------------------------------------------------

--
-- Table structure for table `instruktur`
--

CREATE TABLE `instruktur` (
  `id_instruktur` int(11) NOT NULL,
  `nim` varchar(30) DEFAULT NULL,
  `nama` varchar(100) NOT NULL,
  `keahlian` varchar(100) DEFAULT NULL,
  `no_hp` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `instruktur`
--

INSERT INTO `instruktur` (`id_instruktur`, `nim`, `nama`, `keahlian`, `no_hp`, `email`) VALUES
(1, '2924021', 'Awa Aimasugira', 'Java Desktop & Database', '081234567890', 'aimasugiraawa@gmail.com'),
(2, '2924001', 'Annisa Miftahul Jannah', 'Data Science & Machine Learning', '081298765432', 'miftahannisa05@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `kehadiran`
--

CREATE TABLE `kehadiran` (
  `id_kehadiran` int(11) NOT NULL,
  `id_pendaftaran` int(11) NOT NULL,
  `pertemuan` int(11) NOT NULL,
  `tanggal` date NOT NULL,
  `status` enum('Hadir','Izin','Sakit','Alpha') NOT NULL DEFAULT 'Hadir',
  `keterangan` varchar(255) DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kehadiran`
--

INSERT INTO `kehadiran` (`id_kehadiran`, `id_pendaftaran`, `pertemuan`, `tanggal`, `status`, `keterangan`, `created_at`) VALUES
(1, 1, 1, '2026-10-05', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(2, 1, 2, '2026-10-12', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(3, 1, 3, '2026-10-19', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(4, 1, 4, '2026-10-26', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(5, 1, 5, '2026-11-02', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(6, 1, 6, '2026-11-09', 'Izin', 'Izin urusan keluarga', '2026-12-13 05:17:34'),
(7, 1, 7, '2026-11-16', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(8, 1, 8, '2026-11-23', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(9, 1, 9, '2026-11-30', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(10, 1, 10, '2026-12-07', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(11, 2, 1, '2026-10-05', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(12, 2, 2, '2026-10-12', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(13, 2, 3, '2026-10-19', 'Alpha', 'Tanpa keterangan', '2026-12-13 05:17:34'),
(14, 2, 4, '2026-10-26', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(15, 2, 5, '2026-11-02', 'Sakit', 'Surat keterangan dokter', '2026-12-13 05:17:34'),
(16, 2, 6, '2026-11-09', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(17, 2, 7, '2026-11-16', 'Alpha', 'Tanpa keterangan', '2026-12-13 05:17:34'),
(18, 2, 8, '2026-11-23', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(19, 2, 9, '2026-11-30', 'Izin', 'Izin kegiatan kampus', '2026-12-13 05:17:34'),
(20, 2, 10, '2026-12-07', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(21, 3, 1, '2026-10-05', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(22, 3, 2, '2026-10-12', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(23, 3, 3, '2026-10-19', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(24, 3, 4, '2026-10-26', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(25, 3, 5, '2026-11-02', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(26, 3, 6, '2026-11-09', 'Izin', 'Izin urusan keluarga', '2026-12-13 05:17:34'),
(27, 3, 7, '2026-11-16', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(28, 3, 8, '2026-11-23', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(29, 3, 9, '2026-11-30', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34'),
(30, 3, 10, '2026-12-07', 'Hadir', 'Hadir tepat waktu', '2026-12-13 05:17:34');

-- --------------------------------------------------------

--
-- Table structure for table `kelas`
--

CREATE TABLE `kelas` (
  `id_kelas` int(11) NOT NULL,
  `nama_kelas` varchar(50) NOT NULL,
  `id_kursus` int(11) NOT NULL,
  `id_instruktur` int(11) NOT NULL,
  `jadwal` varchar(100) DEFAULT NULL,
  `kuota` int(11) DEFAULT 30
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kelas`
--

INSERT INTO `kelas` (`id_kelas`, `nama_kelas`, `id_kursus`, `id_instruktur`, `jadwal`, `kuota`) VALUES
(1, 'Java-A', 1, 1, 'Senin & Rabu 09:00', 25),
(2, 'DS-B', 2, 2, 'Selasa & Kamis 13:00', 25);

-- --------------------------------------------------------

--
-- Table structure for table `kursus`
--

CREATE TABLE `kursus` (
  `id_kursus` int(11) NOT NULL,
  `kode_kursus` varchar(20) NOT NULL,
  `nama_kursus` varchar(100) NOT NULL,
  `level` varchar(30) DEFAULT NULL,
  `biaya` decimal(12,2) NOT NULL DEFAULT 0.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `kursus`
--

INSERT INTO `kursus` (`id_kursus`, `kode_kursus`, `nama_kursus`, `level`, `biaya`) VALUES
(1, 'KRS-01', 'Java Desktop Fundamental', 'Menengah', 350000.00),
(2, 'KRS-02', 'Data Science dengan Python', 'Lanjutan', 450000.00);

-- --------------------------------------------------------

--
-- Table structure for table `pembayaran`
--

CREATE TABLE `pembayaran` (
  `id_pembayaran` int(11) NOT NULL,
  `id_pendaftaran` int(11) NOT NULL,
  `tanggal_bayar` date NOT NULL,
  `nominal` decimal(12,2) NOT NULL,
  `metode` varchar(30) NOT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'LUNAS'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pembayaran`
--

INSERT INTO `pembayaran` (`id_pembayaran`, `id_pendaftaran`, `tanggal_bayar`, `nominal`, `metode`, `status`) VALUES
(2, 2, '2026-11-15', 450000.00, 'QRIS', 'LUNAS'),
(3, 1, '2026-12-08', 350000.00, 'QRIS', 'LUNAS'),
(4, 3, '2026-12-08', 400000.00, 'Tunai', 'BELUM LUNAS');

-- --------------------------------------------------------

--
-- Table structure for table `pendaftaran`
--

CREATE TABLE `pendaftaran` (
  `id_pendaftaran` int(11) NOT NULL,
  `id_peserta` int(11) NOT NULL,
  `id_kelas` int(11) NOT NULL,
  `tanggal_daftar` date NOT NULL,
  `status` varchar(20) NOT NULL DEFAULT 'AKTIF'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `pendaftaran`
--

INSERT INTO `pendaftaran` (`id_pendaftaran`, `id_peserta`, `id_kelas`, `tanggal_daftar`, `status`) VALUES
(1, 1, 1, '2026-11-01', 'AKTIF'),
(2, 2, 2, '2026-11-10', 'AKTIF'),
(3, 3, 2, '2026-11-21', 'SELESAI');

-- --------------------------------------------------------

--
-- Table structure for table `peserta`
--

CREATE TABLE `peserta` (
  `id_peserta` int(11) NOT NULL,
  `nim` varchar(20) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `jenis_kelamin` enum('L','P') NOT NULL,
  `prodi` varchar(50) NOT NULL,
  `no_hp` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `peserta`
--

INSERT INTO `peserta` (`id_peserta`, `nim`, `nama`, `jenis_kelamin`, `prodi`, `no_hp`, `email`) VALUES
(1, '2924021', 'Awa Aimasugira', 'P', 'Informatika', '081234567890', 'aimasugiraawa@gmail.com'),
(2, '2924001', 'Annisa Miftahul Jannah', 'P', 'Informatika', '081298765432', 'miftahannisa05@gmail.com'),
(3, '2924006', 'Elvi Yanti Tanjung', 'P', 'Informatika', '081345678901', 'elpiyantitanjung@gmail.com'),
(4, '2924026', 'Joyce Setrya Febryana', 'P', 'Informatika', '081367890123', 'joycesetrya@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id_user` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `nama_lengkap` varchar(100) DEFAULT NULL,
  `password_hash` varchar(255) NOT NULL,
  `role` enum('ADMIN','OPERATOR') NOT NULL DEFAULT 'OPERATOR',
  `email` varchar(100) DEFAULT NULL,
  `no_hp` varchar(20) DEFAULT NULL,
  `status_akun` varchar(20) NOT NULL DEFAULT 'AKTIF',
  `foto_profil` varchar(255) DEFAULT NULL,
  `aktif` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id_user`, `username`, `nama_lengkap`, `password_hash`, `role`, `email`, `no_hp`, `status_akun`, `foto_profil`, `aktif`) VALUES
(1, 'admin', 'Awa Aimasugira', '120000:1pF6NZNbvF9zWnPkJNmAjg==:XmAPgX3WT/b6jK1H+WscEVW44Fc0MBcCEglkz2Y2kEo=', 'ADMIN', 'aimasugiraawa@gmail.com', '081234567890', 'AKTIF', NULL, 1),
(2, 'operator', 'awa', '120000:bk16UzTDRZkC3lMSvTxeMg==:szs45Htq/AjhKrzgqgJb+pWzYiClWPlP7KntbtsBnM4=', 'OPERATOR', 'operator@gmail.com', '08123456789', 'AKTIF', 'C:\\Users\\ACER\\Downloads\\1115415032727790852.jpg', 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `instruktur`
--
ALTER TABLE `instruktur`
  ADD PRIMARY KEY (`id_instruktur`);

--
-- Indexes for table `kehadiran`
--
ALTER TABLE `kehadiran`
  ADD PRIMARY KEY (`id_kehadiran`),
  ADD KEY `fk_kehadiran_pendaftaran` (`id_pendaftaran`);

--
-- Indexes for table `kelas`
--
ALTER TABLE `kelas`
  ADD PRIMARY KEY (`id_kelas`),
  ADD KEY `fk_kelas_kursus` (`id_kursus`),
  ADD KEY `fk_kelas_instruktur` (`id_instruktur`);

--
-- Indexes for table `kursus`
--
ALTER TABLE `kursus`
  ADD PRIMARY KEY (`id_kursus`);

--
-- Indexes for table `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD PRIMARY KEY (`id_pembayaran`),
  ADD KEY `fk_pembayaran_pendaftaran` (`id_pendaftaran`);

--
-- Indexes for table `pendaftaran`
--
ALTER TABLE `pendaftaran`
  ADD PRIMARY KEY (`id_pendaftaran`),
  ADD KEY `fk_pendaftaran_peserta` (`id_peserta`),
  ADD KEY `fk_pendaftaran_kelas` (`id_kelas`);

--
-- Indexes for table `peserta`
--
ALTER TABLE `peserta`
  ADD PRIMARY KEY (`id_peserta`),
  ADD UNIQUE KEY `nim` (`nim`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id_user`),
  ADD UNIQUE KEY `username` (`username`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `instruktur`
--
ALTER TABLE `instruktur`
  MODIFY `id_instruktur` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `kehadiran`
--
ALTER TABLE `kehadiran`
  MODIFY `id_kehadiran` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=32;

--
-- AUTO_INCREMENT for table `kelas`
--
ALTER TABLE `kelas`
  MODIFY `id_kelas` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `kursus`
--
ALTER TABLE `kursus`
  MODIFY `id_kursus` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `pembayaran`
--
ALTER TABLE `pembayaran`
  MODIFY `id_pembayaran` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `pendaftaran`
--
ALTER TABLE `pendaftaran`
  MODIFY `id_pendaftaran` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `peserta`
--
ALTER TABLE `peserta`
  MODIFY `id_peserta` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id_user` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `kehadiran`
--
ALTER TABLE `kehadiran`
  ADD CONSTRAINT `fk_kehadiran_pendaftaran` FOREIGN KEY (`id_pendaftaran`) REFERENCES `pendaftaran` (`id_pendaftaran`) ON UPDATE CASCADE;

--
-- Constraints for table `kelas`
--
ALTER TABLE `kelas`
  ADD CONSTRAINT `fk_kelas_instruktur` FOREIGN KEY (`id_instruktur`) REFERENCES `instruktur` (`id_instruktur`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_kelas_kursus` FOREIGN KEY (`id_kursus`) REFERENCES `kursus` (`id_kursus`) ON UPDATE CASCADE;

--
-- Constraints for table `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD CONSTRAINT `fk_pembayaran_pendaftaran` FOREIGN KEY (`id_pendaftaran`) REFERENCES `pendaftaran` (`id_pendaftaran`) ON UPDATE CASCADE;

--
-- Constraints for table `pendaftaran`
--
ALTER TABLE `pendaftaran`
  ADD CONSTRAINT `fk_pendaftaran_kelas` FOREIGN KEY (`id_kelas`) REFERENCES `kelas` (`id_kelas`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_pendaftaran_peserta` FOREIGN KEY (`id_peserta`) REFERENCES `peserta` (`id_peserta`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
