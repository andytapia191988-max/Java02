-- MySQL dump 10.13  Distrib 8.0.46, for Linux (x86_64)
--
-- Host: localhost    Database: ludipequesdb
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `producto`
--

DROP TABLE IF EXISTS `producto`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `producto` (
  `idProducto` int NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` varchar(255) NOT NULL,
  `precio` decimal(15,2) NOT NULL,
  `cantidad` int NOT NULL,
  PRIMARY KEY (`idProducto`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `producto`
--

LOCK TABLES `producto` WRITE;
/*!40000 ALTER TABLE `producto` DISABLE KEYS */;
INSERT INTO `producto` VALUES (1,'Piscina cuadrada','1.50 m por lado; 50 cm de alto; 14 cm de espesor. Incluye colchoneta interna de 5 cm.',199.00,5),(2,'Piscina redonda','1.40 m de diametro; 50 cm de alto; 14 cm de espesor. Incluye colchoneta interna de 5 cm.',199.00,5),(3,'Piscina esquinera','1.50 m de perimetro; 50 cm de alto; 14 cm de espesor. Incluye colchoneta interna de 5 cm.',199.00,5),(4,'Guaguapiscina','1 x 1 m; 30 cm de alto; 10 cm de espesor. Incluye colchoneta interna de 5 cm.',99.00,5),(5,'Megapiscina','1.50 x 2 m; 50 cm de alto; 14 cm de espesor; colchoneta interna de 5 cm; grada y rampa de 50 x 60 cm.',299.00,5),(6,'Mini megapiscina','Piscina de 1 x 1 m; 45 cm de alto y 15 cm de espesor; grada y rampa de 45 cm de alto x 50 cm de ancho.',199.00,3),(7,'Escalinata hexagonal','Piscina de 1.40 x 1.40 m; 45 cm de alto y 15 cm de espesor; incluye 2 gradas y 2 rampas.',390.00,2),(8,'Arenero','1.20 x 1.20 m; 19 cm de alto; altura total de 1.20 m.',190.00,2),(9,'Arcoíris','2.10 x 2.10 m; 60 cm de alto.',455.00,2),(10,'Columpio vestibular A','70 cm de diametro. No incluye soportes de techo.',95.00,4),(11,'Columpio vestibular B','1 m de largo. No incluye soportes de techo.',95.00,4),(12,'Columpio vestibular C','1 m de largo. No incluye soportes de techo.',95.00,4),(13,'Columpio vestibular D','70 cm de diametro. No incluye soportes de techo.',125.00,3),(14,'Kit de gateo','Set infantil de lona plastica antifungica; incluye piezas y bolso de transporte.',125.00,5),(15,'Colchoneta estándar 10 cm','2 x 1 m; 10 cm de espesor.',85.00,6),(16,'Colchoneta estándar 5 cm','2 x 1 m; 5 cm de espesor.',75.00,8),(17,'Colchoneta galleta','4 secciones de 1 x 0.50 m x 5 cm; dimension total 2 x 1 m.',85.00,4),(18,'Colchoneta 1 x 1 m','1 x 1 m; 10 cm de espesor.',44.00,8),(19,'Colchoneta personal','1 x 0.50 m; 5 cm de espesor.',22.00,10),(20,'Colchoneta multiusos','1.10 x 0.60 m; 8 cm de espesor.',35.00,8),(21,'Colchoneta ajedrez','2 x 2 m; 10 cm de espesor; incluye 10 cubos de motricidad fina.',220.00,3),(22,'Tatami colchoneta','2 x 1 m; 3 cm de espesor en esponja dura.',85.00,5);
/*!40000 ALTER TABLE `producto` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cliente`
--

DROP TABLE IF EXISTS `cliente`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cliente` (
  `idCliente` int NOT NULL,
  `cedula` varchar(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `email` varchar(254) NOT NULL,
  `direccion` varchar(255) NOT NULL,
  PRIMARY KEY (`idCliente`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cliente`
--

LOCK TABLES `cliente` WRITE;
/*!40000 ALTER TABLE `cliente` DISABLE KEYS */;
INSERT INTO `cliente` VALUES (1,'0000000001','Maria Andrade','0900000001','maria@example.com','Quito Norte'),(2,'0000000002','Carlos Mendoza','0900000002','carlos@example.com','Quito Sur'),(3,'0000000003','Ana Torres','0900000003','ana@example.com','Valle de los Chillos'),(4,'0000000004','Luis Herrera','0900000004','luis@example.com','Cumbaya'),(5,'0000000005','Daniela Castro','0900000005','daniela@example.com','Tumbaco'),(6,'0000000006','Pedro Morales','0900000006','pedro@example.com','Sangolqui'),(7,'0000000007','Gabriela Ruiz','0900000007','gabriela@example.com','Calderon'),(8,'0000000008','Miguel Romero','0900000008','miguel@example.com','Carapungo'),(9,'0000000009','Andrea Jimenez','0900000009','andrea@example.com','Conocoto'),(10,'0000000010','Jorge Salazar','0900000010','jorge@example.com','Cayambe');
/*!40000 ALTER TABLE `cliente` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-22 23:27:26
