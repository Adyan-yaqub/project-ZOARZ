CREATE DATABASE  IF NOT EXISTS `zoarz` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */;
USE `zoarz`;
-- MySQL dump 10.13  Distrib 8.0.13, for Win64 (x86_64)
--
-- Host: localhost    Database: zoarz
-- ------------------------------------------------------
-- Server version	8.0.13

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
 SET NAMES utf8 ;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `apps`
--

DROP TABLE IF EXISTS `apps`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `apps` (
  `appcode` text,
  `naam` text,
  `versie` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `apps`
--

LOCK TABLES `apps` WRITE;
/*!40000 ALTER TABLE `apps` DISABLE KEYS */;
INSERT INTO `apps` VALUES ('A001','ZORZ-app',1),('A002','ZORZ-app',1),('A003','ZORZ-app',1),('A004','ZORZ-app',1),('A005','ZORZ-app',1),('A006','ZORZ-app',1),('A007','ZORZ-app',1),('A008','ZORZ-app',1),('A009','ZORZ-app',1),('A010','ZORZ-app',1);
/*!40000 ALTER TABLE `apps` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `bestelling`
--

DROP TABLE IF EXISTS `bestelling`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `bestelling` (
  `bestelnummer` int(11) DEFAULT NULL,
  `tijdstip` text,
  `bedrag` double DEFAULT NULL,
  `klantcode` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `bestelling`
--

LOCK TABLES `bestelling` WRITE;
/*!40000 ALTER TABLE `bestelling` DISABLE KEYS */;
INSERT INTO `bestelling` VALUES (1245942,'23:47:00',34.85,'K027'),(3256143,'16:51:00',12.1,'K065'),(3489856,'19:34:00',44.95,'K198'),(4372914,'22:14:00',27.8,'K103'),(6214322,'19:59:00',13.14,'K118'),(6482125,'21:22:00',12.99,'K780'),(6509265,'17:56:00',15.89,'K005'),(7259044,'09:24:00',19.99,'K014'),(8146731,'18:29:00',39.98,'K010'),(9357141,'13:16:00',19.04,'K096');
/*!40000 ALTER TABLE `bestelling` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `klant`
--

DROP TABLE IF EXISTS `klant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `klant` (
  `klantcode` text,
  `voornaam` text,
  `achternaam` text,
  `adres` text,
  `postcode` text,
  `emailadres` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `klant`
--

LOCK TABLES `klant` WRITE;
/*!40000 ALTER TABLE `klant` DISABLE KEYS */;
INSERT INTO `klant` VALUES ('K005','Mila','Visser','Akkerweg 91','3210EE','Milavisser@gmail.com'),('K010','Finn','Smit','Appelstraat 41','5102KK','Finnvds2@gmail.com'),('K014','Noah','Bakker','Boslaan 22','4001DD','NoahBakker@outlook.com'),('K027','Ruben','Wolters','Brugstraat 55','7120HH','RWolters@gmail.com'),('K065','Daan','Hoekstra','Veenweg 15','5500FF','DaanHoekstra421@outlook.com'),('K096','Sofia','Willems','Lindeweg 12','5123CC','SoofWillems89@outlook.com'),('K103',' Tess','Hendriks','Dorpstraat 10','4301JJ','HendriksTess1@gmail.com'),('K118','Lotte','Meijer','Parklaan 19','6662GG','LotMeijer@gmail.com'),('K198','Emma','Jansen','Marktstraat 12','3500AA','EmmabzJansen@outlook.com'),('K780','Lars','de Vries','Kerklaan 88','4102BB','Ldevries@gmail.com');
/*!40000 ALTER TABLE `klant` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `koelkast`
--

DROP TABLE IF EXISTS `koelkast`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `koelkast` (
  `Koelkastcode` text,
  `Merk` text,
  `Model` text,
  `Inhoud` text,
  `Appcode` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `koelkast`
--

LOCK TABLES `koelkast` WRITE;
/*!40000 ALTER TABLE `koelkast` DISABLE KEYS */;
INSERT INTO `koelkast` VALUES ('F001','ZORZ','Koelkastmodel.1.0','125L','A001'),('F002','ZORZ','Koelkastmodel.1.0','125L','A002'),('F003','ZORZ','Koelkastmodel.1.0','125L','A003'),('F004','ZORZ','Koelkastmodel.1.0','125L','A004'),('F005','ZORZ','Koelkastmodel.1.0','125L','A005'),('F006','ZORZ','Koelkastmodel.1.0','125L','A006'),('F007','ZORZ','Koelkastmodel.1.0','125L','A001'),('F008','ZORZ','Koelkastmodel.1.0','125L','A008'),('F009','ZORZ','Koelkastmodel.1.0','125L','A009'),('F010','ZORZ','Koelkastmodel.1.0','125L','A010');
/*!40000 ALTER TABLE `koelkast` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `microbit`
--

DROP TABLE IF EXISTS `microbit`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `microbit` (
  `koelkastcode` text,
  `appcode` text,
  `deviceid` text,
  `bluethoothStatus` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `microbit`
--

LOCK TABLES `microbit` WRITE;
/*!40000 ALTER TABLE `microbit` DISABLE KEYS */;
INSERT INTO `microbit` VALUES ('F001','A01','MB001','Aan'),('F002','A02','MB002','Aan'),('F003','A03','MB003','Aan'),('F004','A04','MB004','Aan'),('F005','A05','MB005','Aan'),('F006','A06','MB006','Aan'),('F007','A07','MB007','Aan'),('F008','A08','MB008','Aan'),('F009','A09','MB009','Aan'),('F010','A10','MB010','Aan');
/*!40000 ALTER TABLE `microbit` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `productanalyse`
--

DROP TABLE IF EXISTS `productanalyse`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `productanalyse` (
  `productsoort` text,
  `meting_verspilling` text,
  `aantal_gebruik` int(11) DEFAULT NULL,
  `weeknummer` int(11) DEFAULT NULL,
  `appcode` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `productanalyse`
--

LOCK TABLES `productanalyse` WRITE;
/*!40000 ALTER TABLE `productanalyse` DISABLE KEYS */;
INSERT INTO `productanalyse` VALUES ('Dranken','18%',15,13,'A01'),('Fruit','20%',10,13,'A01'),('Groente','24%',8,13,'A01'),('Overig','25%',17,13,'A01'),('Vlees & vis','22%',20,13,'A01'),('Zuivel & Ei','15%',11,13,'A01');
/*!40000 ALTER TABLE `productanalyse` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `sensor`
--

DROP TABLE IF EXISTS `sensor`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
 SET character_set_client = utf8mb4 ;
CREATE TABLE `sensor` (
  `koelkastcode` text,
  `hX711` text,
  `dhT111` text,
  `appcode` text
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `sensor`
--

LOCK TABLES `sensor` WRITE;
/*!40000 ALTER TABLE `sensor` DISABLE KEYS */;
INSERT INTO `sensor` VALUES ('F001','Nog niet gemeten','Nog niet gemeten','A001'),('F002','Nog niet gemeten','Nog niet gemeten','A002'),('F003','Nog niet gemeten','Nog niet gemeten','A003'),('F004','Nog niet gemeten','Nog niet gemeten','A004'),('F005','Nog niet gemeten','Nog niet gemeten','A005'),('F006','Nog niet gemeten','Nog niet gemeten','A006'),('F007','Nog niet gemeten','Nog niet gemeten','A007'),('F008','Nog niet gemeten','Nog niet gemeten','A008'),('F009','Nog niet gemeten','Nog niet gemeten','A009'),('F010','Nog niet gemeten','Nog niet gemeten','A010');
/*!40000 ALTER TABLE `sensor` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-16 14:48:36
