CREATE DATABASE  IF NOT EXISTS `talkforum` /*!40100 DEFAULT CHARACTER SET latin1 */;
USE `talkforum`;
-- MySQL dump 10.13  Distrib 5.7.17, for Win64 (x86_64)
--
-- Host: localhost    Database: talkforum
-- ------------------------------------------------------
-- Server version	5.1.48-community

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `answer`
--

DROP TABLE IF EXISTS `answer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `answer` (
  `id` bigint(19) unsigned NOT NULL,
  `Question_title` varchar(45) NOT NULL,
  `Answer` longtext NOT NULL,
  `Answer_date` date NOT NULL,
  `User_name` varchar(45) NOT NULL,
  `User_email` varchar(45) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `answer`
--

LOCK TABLES `answer` WRITE;
/*!40000 ALTER TABLE `answer` DISABLE KEYS */;
INSERT INTO `answer` VALUES (1,'Hello world with java','&#83ystem.out.print(&#34;Hello, World&#34;);','2019-07-07','Adapter','adapter@gmail.com'),(2,'What is swift','I don\'t know yet.','2019-07-07','Adapter','adapter@gmail.com'),(3,'Insert method in SQL','insert into table (column) values(?);','2019-07-07','Adapter','adapter@gmail.com');
/*!40000 ALTER TABLE `answer` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `category`
--

DROP TABLE IF EXISTS `category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `category` (
  `id` bigint(19) unsigned NOT NULL,
  `Category_title` varchar(45) NOT NULL,
  `Category` varchar(45) NOT NULL,
  `Question_date` date NOT NULL,
  `User_name` varchar(45) NOT NULL,
  `User_email` varchar(45) NOT NULL,
  PRIMARY KEY (`id`,`Category_title`),
  UNIQUE KEY `Question_title_UNIQUE` (`Category_title`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `category`
--

LOCK TABLES `category` WRITE;
/*!40000 ALTER TABLE `category` DISABLE KEYS */;
INSERT INTO `category` VALUES (1,'Hello world with java','java','2019-07-07','Tom','tom@gmail.com'),(2,'Hello World with JS','javascript','2019-07-07','Tom','tom@gmail.com'),(3,'How to play Cyber Hunter','other','2019-07-07','Zero','zero@gmail.com'),(4,'Hello World with python','python','2019-07-07','Max','max@gmail.com'),(5,'What is swift','swift','2019-07-07','Max','max@gmail.com'),(6,'Why Go language is so Popular','go','2019-07-07','Max','max@gmail.com'),(7,'Bye Bye World with Typescript','typescript','2019-07-07','silicon','silicon@gmail.com'),(8,'Insert method in SQL','sql','2019-07-07','silicon','silicon@gmail.com');
/*!40000 ALTER TABLE `category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `profile`
--

DROP TABLE IF EXISTS `profile`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `profile` (
  `id` bigint(19) unsigned NOT NULL,
  `Profile_email` varchar(45) NOT NULL,
  `Age` varchar(45) NOT NULL,
  `Gender` varchar(45) NOT NULL,
  `Profile_date` date NOT NULL,
  PRIMARY KEY (`id`,`Profile_email`),
  UNIQUE KEY `Profile_email_UNIQUE` (`Profile_email`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `profile`
--

LOCK TABLES `profile` WRITE;
/*!40000 ALTER TABLE `profile` DISABLE KEYS */;
INSERT INTO `profile` VALUES (1,'admin@gmail.com','1','Male','2019-06-30'),(2,'tom@gmail.com','25','Male','2019-07-07'),(3,'zero@gmail.com','22','Female','2019-07-07'),(4,'max@gmail.com','22','Male','2019-07-07'),(5,'silicon@gmail.com','7','Custom','2019-07-07'),(6,'adapter@gmail.com','10','Confidential','2019-07-07');
/*!40000 ALTER TABLE `profile` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `question`
--

DROP TABLE IF EXISTS `question`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `question` (
  `id` bigint(19) unsigned NOT NULL,
  `Question_title` varchar(45) NOT NULL,
  `Question_ask` longtext NOT NULL,
  `Question_date` date NOT NULL,
  `User_name` varchar(45) NOT NULL,
  `User_email` varchar(45) NOT NULL,
  PRIMARY KEY (`id`,`Question_title`),
  UNIQUE KEY `Question_title_UNIQUE` (`Question_title`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `question`
--

LOCK TABLES `question` WRITE;
/*!40000 ALTER TABLE `question` DISABLE KEYS */;
INSERT INTO `question` VALUES (1,'Hello world with java','How to print Hello World in Java\r\nprint(Hello, World)','2019-07-07','Tom','tom@gmail.com'),(2,'Hello World with JS','How to print hello world in js','2019-07-07','Tom','tom@gmail.com'),(3,'How to play Cyber Hunter','Hee Let me know pls','2019-07-07','Zero','zero@gmail.com'),(4,'Hello World with python','print hello world in console with python','2019-07-07','Max','max@gmail.com'),(5,'What is swift','I wanna know what is swift','2019-07-07','Max','max@gmail.com'),(6,'Why Go language is so Popular','Why Go language is so Popular','2019-07-07','Max','max@gmail.com'),(7,'Bye Bye World with Typescript','Want to print Bye Bye World in console','2019-07-07','silicon','silicon@gmail.com'),(8,'Insert method in SQL','How to insert records to database with mysql','2019-07-07','silicon','silicon@gmail.com');
/*!40000 ALTER TABLE `question` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!40101 SET character_set_client = utf8 */;
CREATE TABLE `user` (
  `id` bigint(19) unsigned NOT NULL,
  `User_email` varchar(45) NOT NULL,
  `User_name` varchar(45) NOT NULL,
  `User_password` varchar(45) NOT NULL,
  `User_registerdate` date DEFAULT NULL,
  PRIMARY KEY (`id`,`User_email`,`User_name`),
  UNIQUE KEY `User_email_UNIQUE` (`User_email`),
  UNIQUE KEY `User_name_UNIQUE` (`User_name`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'admin@gmail.com','admin','admin','2019-06-30'),(2,'tom@gmail.com','Tom','tom','2019-07-07'),(3,'zero@gmail.com','Zero','zero','2019-07-07'),(4,'max@gmail.com','Max','max','2019-07-07'),(5,'silicon@gmail.com','silicon','silicon','2019-07-07'),(6,'adapter@gmail.com','Adapter','adapter','2019-07-07');
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2019-07-07 21:06:10
