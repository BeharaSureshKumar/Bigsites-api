-- MySQL dump 10.13  Distrib 8.0.30, for macos12 (x86_64)
--
-- Host: localhost    Database: securohr
-- ------------------------------------------------------
-- Server version	8.0.30

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

create database if not exists `securohr`;

USE `securohr`;

--
-- Table structure for table `agent_tab`
--

DROP TABLE IF EXISTS `agent_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `agent_tab` (
  `agent_id` int NOT NULL AUTO_INCREMENT,
  `agent_code` varchar(15) DEFAULT NULL,
  `agent_name` varchar(40) NOT NULL,
  `agent_mobile` varchar(13) NOT NULL,
  `agent_user_id` int NOT NULL,
  `agent_address` varchar(255) NOT NULL,
  `agent_district` varchar(45) NOT NULL,
  `agent_state` varchar(45) NOT NULL,
  `agent_pin` varchar(15) NOT NULL,
  `agent_upi_id` varchar(45) NOT NULL,
  `agent_bank_name` varchar(45) DEFAULT NULL,
  `agent_bank_acct` varchar(45) DEFAULT NULL,
  `agent_ifsc_code` varchar(45) DEFAULT NULL,
  `agent_create_date` datetime NOT NULL DEFAULT (now()),
  `agent_approve_flag` char(1) NOT NULL DEFAULT 'N',
  `agent_mod_on` datetime DEFAULT NULL,
  `agent_del_flag` char(1) NOT NULL DEFAULT 'N',
  PRIMARY KEY (`agent_id`),
  UNIQUE KEY `agent_user_UNIQUE` (`agent_user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `agent_tab`
--

LOCK TABLES `agent_tab` WRITE;
/*!40000 ALTER TABLE `agent_tab` DISABLE KEYS */;
INSERT INTO `agent_tab` VALUES (1,'AG76345','Krishna Varaprasad','8967878733',9,'25, Lloyds Road, Royapettah','Chengalpet','Tamilnadu','609451','kvp@ibl.com',NULL,NULL,NULL,'2025-05-24 00:00:00','N','2025-06-09 21:49:58','N');
/*!40000 ALTER TABLE `agent_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `appointment_tab`
--

DROP TABLE IF EXISTS `appointment_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `appointment_tab` (
  `appointment_id` int NOT NULL,
  `appointment_interview_select_id` int NOT NULL,
  `appointment_profile_id` int NOT NULL,
  `appointment_report_date` date NOT NULL,
  `appointment_report_time` varchar(45) NOT NULL,
  `appointment_report_location` mediumtext NOT NULL,
  `appointment_done_flg` varchar(1) NOT NULL DEFAULT 'N',
  `appointment_message` mediumtext NOT NULL,
  `appointment_date` date DEFAULT NULL,
  PRIMARY KEY (`appointment_id`),
  KEY `appointment_profile_NU` (`appointment_profile_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"appointment_tab"  holds "profiles_id" who have passed the selected (interview_select_tab) and opted to offert appointment.appointment_date is "null" date stamping will occur only when the profile_id reports at said time "appointment_report_time", "appointment_report_date" and "appointment_report_location" for final formality.  Once appointed appointment_date_flg becomes ""Y".';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `appointment_tab`
--

LOCK TABLES `appointment_tab` WRITE;
/*!40000 ALTER TABLE `appointment_tab` DISABLE KEYS */;
/*!40000 ALTER TABLE `appointment_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employee_tab`
--

DROP TABLE IF EXISTS `employee_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employee_tab` (
  `employee_id` int NOT NULL,
  `employee_employer_id` int NOT NULL,
  `employee_name` varchar(45) NOT NULL,
  `employee_designation` varchar(45) NOT NULL,
  `employee_create_date` datetime NOT NULL,
  PRIMARY KEY (`employee_id`),
  KEY `employer_id_NONUNIQUE` (`employee_employer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"employee_tab" containtains the employee/worker  detail with respective employer_id';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employee_tab`
--

LOCK TABLES `employee_tab` WRITE;
/*!40000 ALTER TABLE `employee_tab` DISABLE KEYS */;
/*!40000 ALTER TABLE `employee_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `employer_tab`
--

DROP TABLE IF EXISTS `employer_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `employer_tab` (
  `employer_id` int NOT NULL,
  `employer_code` varchar(45) NOT NULL,
  `employer_name` varchar(45) NOT NULL,
  `employer_address` varchar(100) NOT NULL,
  `employer_district` varchar(45) NOT NULL,
  `employer_state` varchar(45) NOT NULL,
  `employer_pin` varchar(6) NOT NULL,
  `employer_email` varchar(45) NOT NULL,
  `employer_phone` varchar(13) NOT NULL,
  `employer_incharge` varchar(45) NOT NULL,
  `employer_delete_flag` varchar(1) NOT NULL DEFAULT 'N',
  `employer_approval_flag` varchar(1) NOT NULL DEFAULT 'N',
  `employer_create_date` datetime NOT NULL,
  PRIMARY KEY (`employer_id`),
  UNIQUE KEY `employer_code_UNIQUE` (`employer_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"employer_tab" contains detail of employer name, contact etc, employers restricted by approvals based on mutual understanding.';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `employer_tab`
--

LOCK TABLES `employer_tab` WRITE;
/*!40000 ALTER TABLE `employer_tab` DISABLE KEYS */;
/*!40000 ALTER TABLE `employer_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `interview_select_tab`
--

DROP TABLE IF EXISTS `interview_select_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `interview_select_tab` (
  `interview_select_id` int NOT NULL,
  `interview_select_interview_id` int NOT NULL,
  `interview_select_employer_id` int NOT NULL,
  `interview_select_profile_id` int NOT NULL,
  `interview_select_status` varchar(45) NOT NULL DEFAULT 'Absent' COMMENT 'By default interview_select_status is ''Absent'', else Rejected/Hold/Selected.',
  `interview_select_remark` mediumtext NOT NULL,
  `interview_select_create_date` date NOT NULL,
  PRIMARY KEY (`interview_select_id`),
  UNIQUE KEY `idinterview_select_id_UNIQUE` (`interview_select_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"interview_select_tab" contains information of  profiles / job seekers(oppurtunity_select _tab) who have  answered well and selected for appointment, this table may not contain all profiles contained in "interview_tab" . IMPORTANT: interview_select_status by default is ABSENT (ABSENT/SELECTED/REJECTED)';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `interview_select_tab`
--

LOCK TABLES `interview_select_tab` WRITE;
/*!40000 ALTER TABLE `interview_select_tab` DISABLE KEYS */;
/*!40000 ALTER TABLE `interview_select_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `interview_tab`
--

DROP TABLE IF EXISTS `interview_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `interview_tab` (
  `interview_id` int NOT NULL,
  `interview_oppurtunity_select_id` int NOT NULL,
  `interview_date` date NOT NULL,
  `interview_time` varchar(45) NOT NULL,
  `interview_venue` varchar(100) NOT NULL,
  `interview_instruction` varchar(100) NOT NULL,
  `interview_last_date` date NOT NULL,
  `interview_confirm_date` date DEFAULT NULL,
  `interview_create_date` date NOT NULL,
  PRIMARY KEY (`interview_id`),
  KEY `interview_oppurtunity_NU` (`interview_oppurtunity_select_id`) /*!80000 INVISIBLE */
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"interview_tab" contains information of interview date and place where interview takes place for the job_description("oppurtunity_select_tab") selected on or before the last date mentioned in "oppurtunity_tab". column "interview_confirm_date" in this table is kept "null" since the interviewer has no idea till the profile(jobseeker) accepts the place and  date of interview.   ';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `interview_tab`
--

LOCK TABLES `interview_tab` WRITE;
/*!40000 ALTER TABLE `interview_tab` DISABLE KEYS */;
/*!40000 ALTER TABLE `interview_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `oppurtunity_select_tab`
--

DROP TABLE IF EXISTS `oppurtunity_select_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `oppurtunity_select_tab` (
  `oppurtunity_select_id` int NOT NULL,
  `oppurtunity_select_oppurtunity_id` int NOT NULL,
  `oppurtunity_select_profile_id` int NOT NULL,
  `oppurtunity_select_create_date` date NOT NULL,
  PRIMARY KEY (`oppurtunity_select_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"oppurtunity_select_tab" contains profile(profile_tab) info who have selected the oppurtunity(oppurtunity_tab) published.';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `oppurtunity_select_tab`
--

LOCK TABLES `oppurtunity_select_tab` WRITE;
/*!40000 ALTER TABLE `oppurtunity_select_tab` DISABLE KEYS */;
/*!40000 ALTER TABLE `oppurtunity_select_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `oppurtunity_tab`
--

DROP TABLE IF EXISTS `oppurtunity_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `oppurtunity_tab` (
  `oppurtunity_id` int NOT NULL,
  `oppurtunity_code` varchar(45) NOT NULL,
  `oppurtunity_employer_id` int NOT NULL,
  `oppurtunity_location` tinytext NOT NULL,
  `oppurtunity_designation` varchar(45) NOT NULL,
  `oppurtunity_job_description` longtext NOT NULL,
  `oppurtunity_last_date` date NOT NULL,
  `oppurtunity_create_date` date NOT NULL,
  PRIMARY KEY (`oppurtunity_id`),
  KEY `oppurtunity_employee_id_NU` (`oppurtunity_employer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"oppurtunity_tab" contains designation offered with job descriptions by the employer(employer_tab) and last day to apply, which is created by the employee(employee_tab) of the employer(employer_tab)  ';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `oppurtunity_tab`
--

LOCK TABLES `oppurtunity_tab` WRITE;
/*!40000 ALTER TABLE `oppurtunity_tab` DISABLE KEYS */;
/*!40000 ALTER TABLE `oppurtunity_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `profile_tab`
--

DROP TABLE IF EXISTS `profile_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `profile_tab` (
  `profile_id` int NOT NULL AUTO_INCREMENT,
  `profile_code` varchar(15) DEFAULT NULL,
  `profile_name` varchar(40) NOT NULL,
  `profile_mobile` varchar(13) NOT NULL,
  `profile_dob` varchar(10) NOT NULL,
  `profile_gender` char(1) NOT NULL,
  `profile_education` varchar(45) DEFAULT NULL,
  `profile_experience` varchar(45) DEFAULT NULL,
  `profile_agent_id` int DEFAULT NULL,
  `profile_email` varchar(255) DEFAULT NULL,
  `profile_resume` longtext,
  `profile_user_id` int DEFAULT NULL,
  `profile_address` varchar(255) DEFAULT NULL,
  `profile_district` varchar(45) DEFAULT NULL,
  `profile_state` varchar(45) DEFAULT NULL,
  `profile_pin` varchar(15) DEFAULT NULL,
  `profile_apprv_flag` char(1) NOT NULL DEFAULT 'N',
  `profile_comm_flag` char(1) DEFAULT NULL,
  `profile_create_date` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `profile_mod_on` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `profile_del_flag` char(1) NOT NULL DEFAULT 'N',
  PRIMARY KEY (`profile_id`),
  KEY `profile_email_INDEX` (`profile_email`),
  KEY `profile_user_INDEX` (`profile_user_id`),
  KEY `profile_agent_INDEX` (`profile_agent_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='"Profile_tab" contains detail of profile/job seeker, this information is common for any employer.';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `profile_tab`
--

LOCK TABLES `profile_tab` WRITE;
/*!40000 ALTER TABLE `profile_tab` DISABLE KEYS */;
INSERT INTO `profile_tab` VALUES (1,'JS34499955','Sampath','9833342562','08-02-1994','T','BS','4 years',1,'sampath@gmail.com','Sampath Resume here',NULL,'2, Jubilee Hills, Gayathri Arcade','Salem','Tamilnadu','603133','Y','D','2025-05-29 21:38:18','2025-06-08 19:49:05','N'),(2,'JS34457855','Stacey','9846342562','18-02-1994','F','BS','3-1/2 years',1,'garner@gmail.com','Stacey Garner Resume here',NULL,'82-A, Venkatadri Hills, Bayview Apts','Hyderabad','Telangana','500033','N','D','2025-05-29 21:41:12','2025-06-08 19:49:05','N'),(3,'JS73534784','Sam David','9846342562','21-02-1994','M','MS','4 years 7 months',1,'samd@gmail.com','Lorem ipsum dolor sit amet. 33 similique provident et rerum minus qui sunt illo sit dolorem sint est odio consequuntur qui libero sint. Aut possimus similique et culpa cupiditate aut deleniti sapiente in inventore sequi. Quo velit sunt ea autem laborum est cupiditate asperiores ut eveniet nobis!Ex repudiandae fuga qui voluptate consequatur hic quod odio qui molestiae doloremque in totam quasi eum explicabo laborum est assumenda saepe. At aperiam possimus a debitis adipisci qui officiis voluptas quo saepe inventore et sequi omnis aut nihil reiciendis. Qui consequatur tenetur ut odit repellat et eligendi nostrum sit ratione nisi et consectetur totam ut culpa maiores. Et quia accusantium non iusto voluptas sit reiciendis perspiciatis est facere sunt ea omnis facilis sed quae eaque!Et veritatis galisum eum officiis illum est dolorem aliquam ut natus repudiandae eos dolores aliquam sed dignissimos provident. Non galisum sunt sed veritatis asperiores ut quia omnis? Aut porro provident et perspiciatis maiores ea odio repellendus 33 earum eaque.',NULL,'23A/1, Nampally Railway station','Hyderabad','Telangana','500054','Y','P','2025-05-29 21:42:47','2025-06-08 19:49:05','N'),(4,NULL,'Mahesh','9832973642','24-05-1978','M',NULL,NULL,1,'mahisha@corpx.com','At srichakra.com, you will learn how to make a website. They offer free tutorials in all web development technologies. \"Pack my box with five dozens of liquor jugs\" and \"The quick brown fox jumps over the lazy dog\" are the two meaningful sentences that has all the 26 English alphabets on it.',NULL,'42 Patel Street','Chattisgarh','Punjab','323819','N','D','2025-06-08 13:28:11','2025-06-09 20:45:53','N');
/*!40000 ALTER TABLE `profile_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user_tab`
--

DROP TABLE IF EXISTS `user_tab`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user_tab` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `user_email_address` varchar(100) NOT NULL,
  `user_password` varchar(255) NOT NULL,
  `user_type` char(1) DEFAULT NULL,
  `user_datetime` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `user_delete_flag` char(1) NOT NULL DEFAULT 'N',
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `user_email_UNIQUE` (`user_email_address`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user_tab`
--

LOCK TABLES `user_tab` WRITE;
/*!40000 ALTER TABLE `user_tab` DISABLE KEYS */;
INSERT INTO `user_tab` VALUES (1,'giridhareo@tmail.com','Z2lyaVBhc3M=','O','2025-02-08 22:32:00','N'),(2,'kvp123@xmail.com','TWFzVGVzRSUz','E','2025-02-08 22:35:10','N'),(3,'vkp231@dmail.com','Y2hpclBhc3M=','E','2025-02-08 22:49:14','N'),(4,'raki@fmail.com','cmFrcmkzMjQ=','P','2025-02-08 23:33:34','N'),(5,'priya@ymail.com','cHJpblRlczM1Ng==','P','2025-02-08 23:33:34','N'),(9,'agent@afcindia.com','MTIzNDU=','A','2025-03-10 22:42:18','N');
/*!40000 ALTER TABLE `user_tab` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Dumping events for database 'securohr'
--

--
-- Dumping routines for database 'securohr'
--
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-06-11  8:55:40
