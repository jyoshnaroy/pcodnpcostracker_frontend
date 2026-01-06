-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jan 03, 2026 at 09:13 AM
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
-- Database: `pcos_tracker`
--

-- --------------------------------------------------------

--
-- Table structure for table `appointments`
--

CREATE TABLE `appointments` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `doctor_name` varchar(255) NOT NULL,
  `appointment_date` datetime NOT NULL,
  `notes` text DEFAULT NULL,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `appointments`
--

INSERT INTO `appointments` (`id`, `user_id`, `doctor_name`, `appointment_date`, `notes`, `created_at`) VALUES
(1, 1, 'Dr. Smith', '2025-12-15 10:30:00', 'First consultation for PCOS monitoring', '2025-12-08 10:25:32'),
(8, 1, 'Dr. Smith', '2025-12-15 10:30:00', 'First consultation for PCOS monitoring', '2025-12-08 10:39:33'),
(9, 1, 'Dr. Smith', '2025-12-15 10:30:00', 'First consultation for PCOS monitoring', '2025-12-08 13:58:29');

-- --------------------------------------------------------

--
-- Table structure for table `medicines`
--

CREATE TABLE `medicines` (
  `id` int(11) NOT NULL,
  `name` varchar(255) NOT NULL,
  `description` text DEFAULT NULL,
  `price` decimal(10,2) NOT NULL,
  `stock` int(11) NOT NULL DEFAULT 0,
  `created_at` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `medicines`
--

INSERT INTO `medicines` (`id`, `name`, `description`, `price`, `stock`, `created_at`) VALUES
(1, 'Metformin 500mg', 'Used for PCOS management', 250.00, 50, '2025-12-08 10:44:46'),
(2, 'Clomiphene 50mg', 'Fertility medication', 450.00, 24, '2025-12-08 10:44:46'),
(3, 'Spironolactone 100mg', 'Hormonal treatment for PCOS', 350.00, 20, '2025-12-08 10:44:46');

-- --------------------------------------------------------

--
-- Table structure for table `orders`
--

CREATE TABLE `orders` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `medicine_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL,
  `total_price` decimal(10,2) NOT NULL,
  `status` varchar(50) DEFAULT 'Pending',
  `order_date` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `orders`
--

INSERT INTO `orders` (`id`, `user_id`, `medicine_id`, `quantity`, `total_price`, `status`, `order_date`) VALUES
(1, 1, 2, 2, 900.00, 'Paid', '2025-12-08 10:49:17'),
(2, 1, 2, 2, 900.00, 'Paid', '2025-12-08 10:53:30'),
(3, 1, 2, 2, 900.00, 'Pending', '2025-12-08 13:58:44'),
(4, 1, 2, 2, 900.00, 'Pending', '2025-12-08 13:59:01');

-- --------------------------------------------------------

--
-- Table structure for table `payments`
--

CREATE TABLE `payments` (
  `id` int(11) NOT NULL,
  `order_id` int(11) NOT NULL,
  `amount` decimal(10,2) NOT NULL,
  `payment_method` varchar(50) NOT NULL,
  `payment_status` varchar(50) DEFAULT 'Pending',
  `payment_date` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payments`
--

INSERT INTO `payments` (`id`, `order_id`, `amount`, `payment_method`, `payment_status`, `payment_date`) VALUES
(1, 1, 900.00, 'Credit Card', 'Completed', '2025-12-08 10:54:19'),
(2, 2, 900.00, 'Credit Card', 'Completed', '2025-12-08 13:59:20');

-- --------------------------------------------------------

--
-- Table structure for table `periods`
--

CREATE TABLE `periods` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `period_date` date NOT NULL,
  `flow_level` varchar(50) DEFAULT NULL,
  `pain_level` varchar(50) DEFAULT NULL,
  `notes` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `periods`
--

INSERT INTO `periods` (`id`, `user_id`, `period_date`, `flow_level`, `pain_level`, `notes`, `created_at`) VALUES
(1, 1, '2025-12-06', 'Medium', 'High', 'Severe cramps on first day', '2025-12-06 07:55:04'),
(2, 1, '2025-12-06', 'Medium', 'High', 'Severe cramps on first day', '2025-12-08 04:15:15'),
(3, 1, '2025-12-06', 'Medium', 'High', 'Severe cramps on first day', '2025-12-08 08:28:05');

-- --------------------------------------------------------

--
-- Table structure for table `predictions`
--

CREATE TABLE `predictions` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `risk_level` varchar(50) NOT NULL,
  `prediction_details` text NOT NULL,
  `date_predicted` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `predictions`
--

INSERT INTO `predictions` (`id`, `user_id`, `risk_level`, `prediction_details`, `date_predicted`) VALUES
(1, 1, 'Moderate', '{\"symptoms\":[{\"symptom\":\"headache\",\"severity\":\"mild\"},{\"symptom\":\"irregular period\",\"severity\":\"severe\"}],\"risk_score\":6}', '2025-12-08 09:56:41');

-- --------------------------------------------------------

--
-- Table structure for table `predict_cycle`
--

CREATE TABLE `predict_cycle` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `last_period_date` date NOT NULL,
  `cycle_length` int(3) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `predict_cycle`
--

INSERT INTO `predict_cycle` (`id`, `user_id`, `last_period_date`, `cycle_length`, `created_at`) VALUES
(1, 1, '2025-12-01', 28, '2025-12-06 08:42:07'),
(2, 1, '2025-12-01', 28, '2025-12-08 08:28:14');

-- --------------------------------------------------------

--
-- Table structure for table `risk_scores`
--

CREATE TABLE `risk_scores` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `risk_score` int(11) NOT NULL,
  `risk_level` varchar(50) NOT NULL,
  `details` text DEFAULT NULL,
  `date_calculated` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `risk_scores`
--

INSERT INTO `risk_scores` (`id`, `user_id`, `risk_score`, `risk_level`, `details`, `date_calculated`) VALUES
(1, 1, 6, 'Moderate', '[{\"symptom\":\"headache\",\"severity\":\"mild\"},{\"symptom\":\"irregular period\",\"severity\":\"severe\"}]', '2025-12-08 10:08:11'),
(2, 1, 12, 'High', '[{\"symptom\":\"headache\",\"severity\":\"mild\"},{\"symptom\":\"irregular period\",\"severity\":\"severe\"},{\"symptom\":\"headache\",\"severity\":\"mild\"},{\"symptom\":\"irregular period\",\"severity\":\"severe\"}]', '2025-12-08 13:58:25');

-- --------------------------------------------------------

--
-- Table structure for table `symptoms`
--

CREATE TABLE `symptoms` (
  `id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `symptom` varchar(255) NOT NULL,
  `severity` varchar(50) NOT NULL,
  `notes` text DEFAULT NULL,
  `date_recorded` datetime DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `symptoms`
--

INSERT INTO `symptoms` (`id`, `user_id`, `symptom`, `severity`, `notes`, `date_recorded`) VALUES
(1, 1, 'Headache', 'Mild', 'Occurs in the morning', '2025-12-08 09:38:55'),
(2, 1, 'Irregular Period', 'Severe', 'Delayed by 10 days', '2025-12-08 09:38:55'),
(3, 1, 'Headache', 'Mild', 'Occurs in the morning', '2025-12-08 13:57:43'),
(4, 1, 'Irregular Period', 'Severe', 'Delayed by 10 days', '2025-12-08 13:57:43');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `name` varchar(255) NOT NULL,
  `email` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `name`, `email`, `password`, `created_at`) VALUES
(1, 'bhumi', 'bhumi@gmail.com', '$2y$10$v.KRF63urWZRp8JyGjR52uwtPNliMhJfufKLBhfIMKcMKhjfsQz.e', '2025-12-06 03:13:08'),
(4, 'bhumi2', 'bhumi2@gmail.com', '$2y$10$exampleHashedPasswordHere', '2025-12-06 03:54:14'),
(5, 'Jyothsna', 'jyothsna@example.com', 'mypassword', '2025-12-08 04:14:36'),
(6, 'Anita Sharma', 'anita@example.com', '$2y$10$exampleHashedPasswordHere', '2025-12-08 05:03:25'),
(7, 'Rajesh Kumar', 'rajesh@example.com', '$2y$10$exampleHashedPasswordHere', '2025-12-08 05:03:25'),
(8, 'Jyothsna', '@example.com', 'mypassword', '2025-12-08 06:56:34'),
(9, 'Jyothsna', 'jo', 'mypassword', '2025-12-08 06:57:42');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `appointments`
--
ALTER TABLE `appointments`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `medicines`
--
ALTER TABLE `medicines`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `orders`
--
ALTER TABLE `orders`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`),
  ADD KEY `medicine_id` (`medicine_id`);

--
-- Indexes for table `payments`
--
ALTER TABLE `payments`
  ADD PRIMARY KEY (`id`),
  ADD KEY `order_id` (`order_id`);

--
-- Indexes for table `periods`
--
ALTER TABLE `periods`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `predictions`
--
ALTER TABLE `predictions`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `predict_cycle`
--
ALTER TABLE `predict_cycle`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `risk_scores`
--
ALTER TABLE `risk_scores`
  ADD PRIMARY KEY (`id`),
  ADD KEY `user_id` (`user_id`);

--
-- Indexes for table `symptoms`
--
ALTER TABLE `symptoms`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `appointments`
--
ALTER TABLE `appointments`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `medicines`
--
ALTER TABLE `medicines`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `orders`
--
ALTER TABLE `orders`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `payments`
--
ALTER TABLE `payments`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `periods`
--
ALTER TABLE `periods`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT for table `predictions`
--
ALTER TABLE `predictions`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT for table `predict_cycle`
--
ALTER TABLE `predict_cycle`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `risk_scores`
--
ALTER TABLE `risk_scores`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT for table `symptoms`
--
ALTER TABLE `symptoms`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `appointments`
--
ALTER TABLE `appointments`
  ADD CONSTRAINT `appointments_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `orders`
--
ALTER TABLE `orders`
  ADD CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE,
  ADD CONSTRAINT `orders_ibfk_2` FOREIGN KEY (`medicine_id`) REFERENCES `medicines` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `payments`
--
ALTER TABLE `payments`
  ADD CONSTRAINT `payments_ibfk_1` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `periods`
--
ALTER TABLE `periods`
  ADD CONSTRAINT `periods_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `predictions`
--
ALTER TABLE `predictions`
  ADD CONSTRAINT `predictions_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `predict_cycle`
--
ALTER TABLE `predict_cycle`
  ADD CONSTRAINT `predict_cycle_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;

--
-- Constraints for table `risk_scores`
--
ALTER TABLE `risk_scores`
  ADD CONSTRAINT `risk_scores_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
