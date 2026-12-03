-- phpMyAdmin SQL Dump
-- version 5.1.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 03, 2026 at 08:55 PM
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
(81, 21, 'Ebisu', 1),
(82, 21, 'Genma Shiranui', 0),
(83, 21, 'Kotetsu Hagane', 0),
(84, 21, 'Raido Namiashi', 0),
(85, 22, 'Akamaru', 0),
(86, 22, 'Pakkun', 1),
(87, 22, 'Kuromaru', 0),
(88, 22, 'Shiba', 0),
(89, 23, 'Matsuri', 0),
(90, 23, 'Moegi', 1),
(91, 23, 'Ino Yamanaka', 0),
(92, 23, 'Samui', 0),
(93, 24, 'Tsubaki', 0),
(94, 24, 'okisuke', 0),
(95, 24, 'Mifune', 1),
(96, 24, 'urakaku', 0),
(97, 25, 'Chojuro', 1),
(98, 25, 'Shikamaru Nara', 0),
(99, 25, 'Aoba', 0),
(100, 25, 'Danzo', 0),
(101, 26, 'Jirobo', 1),
(102, 26, 'kidomaro', 0),
(103, 26, 'sakon', 0),
(104, 26, 'Tayuya', 0),
(105, 27, 'isobu', 1),
(106, 27, 'Gyuki', 0),
(107, 27, 'Chomei', 0),
(108, 27, 'Manda', 0),
(109, 28, 'Juzo Biwa', 1),
(110, 28, 'Sasori', 0),
(111, 28, 'Yagura', 0),
(112, 28, 'Deidara', 0),
(113, 29, 'Uzumaki mito', 1),
(114, 29, 'Uzumaki Karin', 0),
(115, 29, 'Uzumaki kurotsuchi', 0),
(116, 29, 'Senju kirina', 0),
(117, 30, 'Uchiha Kagami ', 1),
(118, 30, 'Uchiha Fugaku ', 0),
(119, 30, 'Uchiha Shin', 0),
(120, 30, 'Uchiha Shihsui', 0),
(121, 31, 'Shepherd', 1),
(122, 31, 'Smoker', 0),
(123, 31, 'Hina', 0),
(124, 31, 'Momonga', 0),
(125, 32, 'Gura Gura no Mi', 0),
(126, 32, 'Hito Hito no Mi, Model: Daibutsu', 1),
(127, 32, 'Pika Pika no Mi', 0),
(128, 32, 'Nikyu Nikyu no Mi', 0),
(129, 33, 'Charlotte Lola', 1),
(130, 33, 'Charlotte Lala', 0),
(131, 33, 'Charlotte Bruuile', 0),
(132, 33, 'Pizarro', 0),
(133, 34, 'Dr. Hogback', 1),
(134, 34, 'Dr. Kurenai', 0),
(135, 34, 'Dr. Kureha', 0),
(136, 34, 'Dr. Kenneth Atmadjaya', 0),
(137, 35, 'Orochi', 1),
(138, 35, 'oden', 0),
(139, 35, 'Kaidou', 0),
(140, 35, 'momonosuke', 0),
(141, 36, 'Membebaskan Tahanan Lantai 6 untuk jadi bawahan', 1),
(142, 36, 'Bertarung dengan magellan ', 0),
(143, 36, 'Membalas Luka yang diberikan Ace', 0),
(144, 36, 'Menjadi shichibukai', 0),
(145, 37, 'TOM', 1),
(146, 37, 'Crocus', 0),
(147, 37, 'gaban', 0),
(148, 37, 'kokoro', 0),
(149, 38, 'Charlotte Linlin', 1),
(150, 38, 'Angie', 0),
(151, 38, 'Charlotte brulei', 0),
(152, 38, 'Charlotte Kirina', 0),
(153, 39, 'Edison', 1),
(154, 39, 'Atlas', 0),
(155, 39, 'pythagoras', 0),
(156, 39, 'Brook', 0),
(157, 40, 'Condoriano ', 1),
(158, 40, 'Shepherd', 0),
(159, 40, 'Smoker', 0),
(160, 40, 'Kizaru', 0),
(161, 41, 'Kyojuro Rengoku', 0),
(162, 41, 'Tengen Uzui', 0),
(163, 41, 'Gyomei Himejima', 1),
(164, 41, 'Sabito', 0),
(165, 42, 'Urokodaki', 1),
(166, 42, 'Zenitsu', 0),
(167, 42, 'Tomioka Giyuu', 0),
(168, 42, 'Muichiro Tokito', 0),
(169, 43, 'Katana', 0),
(170, 43, 'Keris', 1),
(171, 43, 'Cambuk', 0),
(172, 43, 'Karambit', 0),
(173, 44, 'Bunuh diri dengan cara meledakan mansion', 1),
(174, 44, 'Diamankan di Kuil ', 0),
(175, 44, 'Sedang dirawat oleh tabib karena sakit', 0),
(176, 44, 'Meracik racun untuk membasmi muzan', 0),
(177, 45, 'iblis bulan atas 5', 1),
(178, 45, 'iblis bulan atas peringkat 4', 0),
(179, 45, 'iblis bulan bawah peringkat 1', 0),
(180, 45, 'iblis bulan bawah peringkat 2', 0),
(181, 46, 'Inosuke Hashibira', 1),
(182, 46, 'Zenitsu Agatsuma', 0),
(183, 46, 'Kamado Kie', 0),
(184, 46, 'Yoriichi', 0),
(185, 47, 'Air', 1),
(186, 47, 'Api', 0),
(187, 47, 'Angin', 0),
(188, 47, 'Petir', 0),
(189, 48, 'Mikamo', 0),
(190, 48, 'Makomo', 1),
(191, 48, 'Suma', 0),
(192, 48, 'Midori', 0),
(193, 49, 'Mikami', 0),
(194, 49, 'Suma', 0),
(195, 49, 'Hinatsuru', 1),
(196, 49, 'Midori', 0),
(197, 50, 'Minum darah dari douma', 0),
(198, 50, 'Diberi darah oleh Muzan', 0),
(199, 50, 'Ditransmusi paksa jadi iblis', 0),
(200, 50, 'Minum darah dari kokushibu', 1);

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
(6, 'Kuis Shinobi & Tokoh Naruto', 'Naruto', 'Easy', 'naruto (1).jpeg'),
(7, 'Kuis Dunia Bajak Laut One Piece', 'One Piece', 'Easy', 'one_piece (1).jpeg'),
(8, 'Kuis Korps Pembasmi Iblis Demon Slayer', 'Demon Slayer', 'Easy', 'demon_slayer (2).jpeg'),
(18, 'Kuis Naruto Medium', 'Naruto', 'Medium', 'naruto.jpg'),
(19, 'Kuis Naruto Hard', 'Naruto', 'Hard', 'naruto.jpg'),
(20, 'Kuis One Piece Medium', 'One Piece', 'Medium', 'one_piece.png'),
(21, 'Kuis One Piece Hard', 'One Piece', 'Hard', 'one_piece.png'),
(22, 'Kuis Demon Slayer Medium', 'Demon Slayer', 'Medium', 'demon_slayer.jpg'),
(23, 'Kuis Demon Slayer Hard', 'Demon Slayer', 'Hard', 'demon_slayer.jpg');

-- --------------------------------------------------------

--
-- Table structure for table `soal`
--

CREATE TABLE `soal` (
  `id` int(11) NOT NULL,
  `quiz_id` int(11) NOT NULL,
  `soal` text NOT NULL,
  `image` varchar(250) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `soal`
--

INSERT INTO `soal` (`id`, `quiz_id`, `soal`, `image`) VALUES
(21, 6, 'Bro merupakan guru yang sempat menggantikan kakashi untuk mengajari naruto sipakah dia?', 'naruto (1).jpeg'),
(22, 6, 'Siapakah nama anjing ninja milik Kakashi pada gambar ini?', 'naruto (3).jpeg'),
(23, 6, 'Dia merupakan salah satu sahabat konohamaru dari kecil, siapakah dia?', 'naruto (4).jpeg'),
(24, 6, 'Karakter ini merupakan pemimpin samurai dari desa besi siapakah dia?', 'naruto (4).webp'),
(25, 6, 'Siapa karakter pengguna hiramekarei pada gambar ini?', 'naruto (2).jpeg'),
(26, 6, 'Karakter ini menjadi lawan choji pada arc misi penyelamatan sasuke', 'naruto (1).webp'),
(27, 6, 'Biju ekor 3 ini bernama', 'naruto (5).webp'),
(28, 6, 'Anggota tim pertama itachi di akatsuki bernama', 'naruto (6).webp'),
(29, 6, 'Istri dari Hokage 1 dan jinchuriki kyuubi sebelum kushina adalah', 'naruto (2).webp'),
(30, 6, 'Satu-satunya anggota clan uchiha di tim milik tobirama adalah', 'naruto (3).webp'),
(31, 7, 'Siapakah perwira Angkatan Laut berjas putih dan berkacamata hitam pada gambar ini?', 'one_piece (1).jpeg'),
(32, 7, 'Buah Iblis apakah yang dimakan oleh Sengoku', 'one_piece (2).webp'),
(33, 7, 'Bayangan siapakah yang ditaruh didalam zombie babi hutan pink ini', 'one_piece (4).webp'),
(34, 7, 'Dia merupakan karakter yang menjadi jahat setelah orang yang dicintainya meninggal, siapkah dia?', 'one_piece (2).jpeg'),
(35, 7, 'shogun yang menggantikan Kozuki Sukiyaki bernama', 'one_piece (3).jpeg'),
(36, 7, 'Apa yang mau dilakukan karakter saat berada di impel down', 'one_piece (1).webp'),
(37, 7, 'Siapakah nama dari manusia ikan yang membangun Oro Jackson', 'one_piece (3).webp'),
(38, 7, 'Siapakah ibu-ibu segede gaban ini', 'one_piece (4).jpeg'),
(39, 7, 'Salah satu satelite dari dr.vegapunk ini bernama', 'one_piece (5).jpeg'),
(40, 7, 'Karakter ini difitnah oleh usopp dengan  nama apa', 'one_piece (1).jpeg'),
(41, 8, 'Nama hashira terkuat dimasa tanjiro', 'demon_slayer (2).jpeg'),
(42, 8, 'Guru yang melatih tanjiro membasmi iblis bernama', 'demon_slayer (5).jpeg'),
(43, 8, 'Senjata yang dimiliki oleh hashira ini berbentuk seperti?', 'demon_slayer (1).jpeg'),
(44, 8, 'Apa yang terjadi dengan keluarga karakter ini?', 'demon_slayer (6).jpeg'),
(45, 8, 'Nakime menjadi iblis bulan peringkat berapa?', 'demon_slayer (2).webp'),
(46, 8, 'Siapakah bayi yang dipegang oleh karakter ini?', 'demon_slayer (3).webp'),
(47, 8, 'Karakter ini menggunakan pernafasan jenis apa?', 'demon_slayer (3).jpeg'),
(48, 8, 'Karakter dengan hiasan/topeng pada gambar ini bernama ', 'demon_slayer (4).jpeg'),
(49, 8, 'Siapa nama karakter yang menjadi istri tengen uzui pada gambar ini', 'demon_slayer (4).webp'),
(50, 8, 'Kaigaku menjadi iblis dengan cara apa', 'demon_slayer (5).webp');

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
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=561;

--
-- AUTO_INCREMENT for table `quiz`
--
ALTER TABLE `quiz`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT for table `soal`
--
ALTER TABLE `soal`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=341;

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
