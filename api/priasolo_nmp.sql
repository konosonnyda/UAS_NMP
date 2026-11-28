-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 28, 2026 at 03:09 PM
-- Server version: 10.4.20-MariaDB
-- PHP Version: 8.0.9

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `priasolo_nmp`
--
CREATE DATABASE IF NOT EXISTS `priasolo_nmp` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `priasolo_nmp`;

-- --------------------------------------------------------

--
-- Table structure for table `pilihan_jawaban`
--

CREATE TABLE `pilihan_jawaban` (
  `id` int(11) NOT NULL,
  `soal_id` int(11) NOT NULL,
  `pilihan` varchar(255) NOT NULL,
  `is_benar` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `pilihan_jawaban`
--

INSERT INTO `pilihan_jawaban` (`id`, `soal_id`, `pilihan`, `is_benar`) VALUES
(1, 1, 'Sasuke Uchiha', 0),
(2, 1, 'Naruto Uzumaki', 1),
(3, 1, 'Kakashi Hatake', 0),
(4, 1, 'Itachi Uchiha', 0),
(5, 2, 'Jiraiya', 0),
(6, 2, 'Orochimaru', 0),
(7, 2, 'Kakashi Hatake', 1),
(8, 2, 'Might Guy', 0),
(9, 3, 'Roronoa Zoro', 0),
(10, 3, 'Sanji', 0),
(11, 3, 'Monkey D. Luffy', 1),
(12, 3, 'Usopp', 0),
(13, 4, 'Thousand Sunny', 0),
(14, 4, 'Going Merry', 1),
(15, 4, 'Red Force', 0),
(16, 4, 'Oro Jackson', 0),
(17, 5, 'Kanao Tsuyuri', 0),
(18, 5, 'Shinobu Kocho', 0),
(19, 5, 'Nezuko Kamado', 1),
(20, 5, 'Mitsuri Kanroji', 0);

-- --------------------------------------------------------

--
-- Table structure for table `quiz`
--

CREATE TABLE `quiz` (
  `id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `category` varchar(100) NOT NULL,
  `difficulty` enum('Easy','Medium','Hard') NOT NULL,
  `image` varchar(250) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `quiz`
--

INSERT INTO `quiz` (`id`, `title`, `category`, `difficulty`, `image`) VALUES
(1, 'Kuis Naruto Easy', 'Naruto', 'Easy', 'naruto.jpg'),
(2, 'Kuis Naruto Medium', 'Naruto', 'Medium', 'naruto.jpg'),
(3, 'Kuis One Piece Easy', 'One Piece', 'Easy', 'one_piece.png'),
(4, 'Kuis One Piece Hard', 'One Piece', 'Hard', 'one_piece.png'),
(5, 'Kuis Demon Slayer Medium', 'Demon Slayer', 'Medium', 'demon_slayer.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `soal`
--

CREATE TABLE `soal` (
  `id` int(11) NOT NULL,
  `quiz_id` int(11) NOT NULL,
  `soal` text NOT NULL,
  `url_gambar` varchar(250) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `soal`
--

INSERT INTO `soal` (`id`, `quiz_id`, `soal`, `url_gambar`) VALUES
(1, 1, 'Siapa nama ninja dari desa Konoha yang menjadi Hokage ke-7?', NULL),
(2, 2, 'Siapa nama guru dari Tim 7?', NULL),
(3, 3, 'Siapa kapten kelompok Topi Jerami?', NULL),
(4, 4, 'Apa nama kapal pertama kelompok Topi Jerami?', NULL),
(5, 5, 'Siapa nama adik dari Tanjiro Kamado?', NULL);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `pilihan_jawaban`
--
ALTER TABLE `pilihan_jawaban`
  ADD PRIMARY KEY (`id`),
  ADD KEY `soal_id` (`soal_id`);

--
-- Indexes for table `quiz`
--
ALTER TABLE `quiz`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `soal`
--
ALTER TABLE `soal`
  ADD PRIMARY KEY (`id`),
  ADD KEY `quiz_id` (`quiz_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `pilihan_jawaban`
--
ALTER TABLE `pilihan_jawaban`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `quiz`
--
ALTER TABLE `quiz`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `soal`
--
ALTER TABLE `soal`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `pilihan_jawaban`
--
ALTER TABLE `pilihan_jawaban`
  ADD CONSTRAINT `pilihan_jawaban_ibfk_1` FOREIGN KEY (`soal_id`) REFERENCES `soal` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `soal`
--
ALTER TABLE `soal`
  ADD CONSTRAINT `soal_ibfk_1` FOREIGN KEY (`quiz_id`) REFERENCES `quiz` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
