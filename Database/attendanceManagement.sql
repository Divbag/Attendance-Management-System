-- MySQL Administrator dump 1.4
--
-- ------------------------------------------------------
-- Server version	5.1.33-community


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;


--
-- Create schema attendance_management
--

CREATE DATABASE /*!32312 IF NOT EXISTS*/ attendance_management;
USE attendance_management;

--
-- Table structure for table `attendance_management`.`attendance_tbl`
--

DROP TABLE IF EXISTS `attendance_tbl`;
CREATE TABLE `attendance_tbl` (
  `Admission_No` varchar(50) DEFAULT NULL,
  `Name` varchar(50) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `Grade` varchar(10) DEFAULT NULL,
  `Section` varchar(10) DEFAULT NULL,
  `Status` varchar(10) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Dumping data for table `attendance_management`.`attendance_tbl`
--

/*!40000 ALTER TABLE `attendance_tbl` DISABLE KEYS */;
INSERT INTO `attendance_tbl` (`Admission_No`,`Name`,`date`,`Grade`,`Section`,`Status`) VALUES 
 ('52','a','2022-11-18','Nursery','A','P');
/*!40000 ALTER TABLE `attendance_tbl` ENABLE KEYS */;


--
-- Table structure for table `attendance_management`.`login_tbl`
--

DROP TABLE IF EXISTS `login_tbl`;
CREATE TABLE `login_tbl` (
  `Uname` varchar(50) NOT NULL,
  `Password` varchar(50) DEFAULT NULL,
  `Category` varchar(50) DEFAULT NULL,
  `fname` varchar(50) DEFAULT NULL,
  `lname` varchar(50) DEFAULT NULL,
  `grade` varchar(10) DEFAULT NULL,
  `section` varchar(10) DEFAULT NULL,
  `Teacher_id` int(11) NOT NULL AUTO_INCREMENT,
  PRIMARY KEY (`Teacher_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `attendance_management`.`login_tbl`
--

/*!40000 ALTER TABLE `login_tbl` DISABLE KEYS */;
INSERT INTO `login_tbl` (`Uname`,`Password`,`Category`,`fname`,`lname`,`grade`,`section`,`Teacher_id`) VALUES 
 ('admin','admin','Admin','Divyansh','Bagla',NULL,NULL,1),
 ('zz','zz','Teacher','VANDANA','z','Nursery','A',2);
/*!40000 ALTER TABLE `login_tbl` ENABLE KEYS */;


--
-- Table structure for table `attendance_management`.`student_details`
--

DROP TABLE IF EXISTS `student_details`;
CREATE TABLE `student_details` (
  `admission_no` int(11) NOT NULL AUTO_INCREMENT,
  `Studen_Name` varchar(50) DEFAULT NULL,
  `Father_Name` varchar(10) DEFAULT NULL,
  `Father_Phone` varchar(10) DEFAULT NULL,
  `mother_Name` varchar(10) DEFAULT NULL,
  `mother_Phone` varchar(10) DEFAULT NULL,
  `Blood_Group` varchar(10) DEFAULT NULL,
  `Residential_Adress` varchar(300) DEFAULT NULL,
  `School_Transport` varchar(5) DEFAULT NULL,
  `grade` varchar(50) DEFAULT NULL,
  `section` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`admission_no`)
) ENGINE=InnoDB AUTO_INCREMENT=691 DEFAULT CHARSET=latin1;

--
-- Dumping data for table `attendance_management`.`student_details`
--

/*!40000 ALTER TABLE `student_details` DISABLE KEYS */;
INSERT INTO `student_details` (`admission_no`,`Studen_Name`,`Father_Name`,`Father_Phone`,`mother_Name`,`mother_Phone`,`Blood_Group`,`Residential_Adress`,`School_Transport`,`grade`,`section`) VALUES 
 (52,'cs','de','ded','ded','d','ss','dd','Yes','Nursery','A'),
 (665,'csc','cwc','wc','wcss','null','ss','ssx','Yes','Nursery','A'),
 (690,'csc','cwc','wc','wcss','null','ss','ssx','Yes','Nursery','A');
/*!40000 ALTER TABLE `student_details` ENABLE KEYS */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
