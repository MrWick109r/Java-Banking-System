-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: May 26, 2026 at 07:29 PM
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
-- Database: `nigbank`
--

-- --------------------------------------------------------

--
-- Table structure for table `accounts`
--

CREATE TABLE `accounts` (
  `ACCOUNT_NO` int(11) NOT NULL,
  `TYPE` varchar(20) NOT NULL,
  `FEE` int(11) NOT NULL,
  `NAME` varchar(50) NOT NULL,
  `EMAIL` varchar(100) NOT NULL,
  `CELL` int(11) NOT NULL,
  `CASH` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `accounts`
--

INSERT INTO `accounts` (`ACCOUNT_NO`, `TYPE`, `FEE`, `NAME`, `EMAIL`, `CELL`, `CASH`) VALUES
(1, 'Credit', 20, 'Ngando Graca Ndaya', 'ndaya@gmail.com', 123456789, 9000.00),
(2, 'Credit', 20, 'Ntandoyenkosi Nxumalo', 'nxumalo@gmail.com', 123459876, 3000.00),
(3, 'Credit', 20, 'Mpho Mhlabi', 'mhlabi@gmail.com', 123457698, 5000.00),
(4, 'Credit', 20, 'Larry June', 'larry@gmail.com', 123457564, 8000.00),
(5, 'Credit', 20, 'Vin Diesel', 'diesel@gmail.com', 123459365, 7000.00),
(6, 'Debit', 40, 'John Cena', 'cena@gmail.com', 123456153, 43500.00),
(7, 'Debit', 40, 'Two Chainz', 'chainz@gmail.com', 123458156, 90500.00),
(8, 'Debit', 40, 'Greg Black', 'black@gmail.com', 123451452, 86000.00),
(9, 'Debit', 40, 'Tom Harry', 'harry@gmail.com', 123457147, 73000.00),
(10, 'Debit', 40, 'Sam Redd', 'redd@gmail.com', 123459947, 58000.00);

-- --------------------------------------------------------

--
-- Table structure for table `employees`
--

CREATE TABLE `employees` (
  `EMPLOYEE_ID` int(11) NOT NULL,
  `NAME` varchar(50) NOT NULL,
  `ROLE` varchar(20) NOT NULL,
  `EMAIL` varchar(100) NOT NULL,
  `CELL` int(11) NOT NULL,
  `KEYCODE` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `employees`
--

INSERT INTO `employees` (`EMPLOYEE_ID`, `NAME`, `ROLE`, `EMAIL`, `CELL`, `KEYCODE`) VALUES
(1, 'Sarah Black', 'Bank Teller', 'sblack@gmail.com', 123455637, 9921),
(2, 'Jane Fox', 'Universal Banker', 'fox@gmail.com', 123459123, 6015),
(3, 'Lee Smith', 'Bank Teller', 'smith@gmail.com', 123459154, 7427);

-- --------------------------------------------------------

--
-- Table structure for table `loans`
--

CREATE TABLE `loans` (
  `LOAN_ID` int(11) NOT NULL,
  `ACCOUNT_NO` int(11) NOT NULL,
  `NAME` varchar(50) NOT NULL,
  `CASH` decimal(10,2) DEFAULT NULL,
  `INTEREST` decimal(10,1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `loans`
--

INSERT INTO `loans` (`LOAN_ID`, `ACCOUNT_NO`, `NAME`, `CASH`, `INTEREST`) VALUES
(21, 1, 'Ngando Graca Ndaya', 9000.00, 25.0),
(47, 2, 'Ntandoyenkosi Nxumalo', 7000.00, 25.0),
(52, 3, 'Mpho Mhlabi', 5000.00, 10.0),
(83, 4, 'Larry June', 8000.00, 25.0),
(94, 5, 'Vin Diesel', 7000.00, 25.0);

-- --------------------------------------------------------

--
-- Table structure for table `transactions`
--

CREATE TABLE `transactions` (
  `TRANS_ID` int(11) NOT NULL,
  `ACCOUNT_NO` int(11) NOT NULL,
  `TYPE` varchar(20) NOT NULL,
  `NAME` varchar(50) NOT NULL,
  `CASH` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `transactions`
--

INSERT INTO `transactions` (`TRANS_ID`, `ACCOUNT_NO`, `TYPE`, `NAME`, `CASH`) VALUES
(45, 6, 'Withdrawal', 'John Cena', -150.00),
(73, 9, 'Deposit', 'Tom Harry', 100.00),
(81, 10, 'Withdrawal', 'Sam Redd', -700.00),
(82, 8, 'Online Payment', 'Greg Black', -350.00),
(95, 7, 'Deposit', 'Two Chainz', 1000.00);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `ACCOUNT_NO` int(11) NOT NULL,
  `ID` int(11) NOT NULL,
  `NAME` varchar(50) NOT NULL,
  `EMAIL` varchar(100) NOT NULL,
  `CELL` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`ACCOUNT_NO`, `ID`, `NAME`, `EMAIL`, `CELL`) VALUES
(1, 71234, 'Ngando Graca Ndaya', 'ndaya@gmail.com', 123456789),
(2, 70847, 'Ntandoyenkosi Nxumalo', 'nxumalo@gmail.com', 123459876),
(3, 77565, 'Mpho Mhlabi', 'mhlabi@gmail.com', 123457698),
(4, 78567, 'Larry June', 'larry@gmail.com', 123457564),
(5, 70853, 'Vin Diesel', 'diesel@gmail.com', 123459365),
(6, 79057, 'John Cena', 'cena@gmail.com', 123456153),
(7, 77539, 'Two Chainz', 'chainz@gmail.com', 123458156),
(8, 70964, 'Greg Black', 'black@gmail.com', 123451452),
(9, 76835, 'Tom Harry', 'harry@gmail.com', 123457147),
(10, 70812, 'Sam Redd', 'redd@gmail.com', 123459947);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `accounts`
--
ALTER TABLE `accounts`
  ADD PRIMARY KEY (`ACCOUNT_NO`);

--
-- Indexes for table `employees`
--
ALTER TABLE `employees`
  ADD PRIMARY KEY (`EMPLOYEE_ID`);

--
-- Indexes for table `loans`
--
ALTER TABLE `loans`
  ADD PRIMARY KEY (`LOAN_ID`),
  ADD UNIQUE KEY `ACCOUNT_NO` (`ACCOUNT_NO`);

--
-- Indexes for table `transactions`
--
ALTER TABLE `transactions`
  ADD PRIMARY KEY (`TRANS_ID`),
  ADD UNIQUE KEY `ACCOUNT_NO` (`ACCOUNT_NO`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`ACCOUNT_NO`),
  ADD UNIQUE KEY `ID` (`ID`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `employees`
--
ALTER TABLE `employees`
  MODIFY `EMPLOYEE_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `loans`
--
ALTER TABLE `loans`
  MODIFY `LOAN_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=95;

--
-- AUTO_INCREMENT for table `transactions`
--
ALTER TABLE `transactions`
  MODIFY `TRANS_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=96;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `ACCOUNT_NO` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `accounts`
--
ALTER TABLE `accounts`
  ADD CONSTRAINT `accounts_ibfk_1` FOREIGN KEY (`ACCOUNT_NO`) REFERENCES `users` (`ACCOUNT_NO`);

--
-- Constraints for table `loans`
--
ALTER TABLE `loans`
  ADD CONSTRAINT `loans_ibfk_1` FOREIGN KEY (`ACCOUNT_NO`) REFERENCES `users` (`ACCOUNT_NO`);

--
-- Constraints for table `transactions`
--
ALTER TABLE `transactions`
  ADD CONSTRAINT `transactions_ibfk_1` FOREIGN KEY (`ACCOUNT_NO`) REFERENCES `users` (`ACCOUNT_NO`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
