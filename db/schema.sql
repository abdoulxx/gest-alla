-- Crée la base et les tables pour l'application
CREATE DATABASE IF NOT EXISTS iua_gest_etd DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE iua_gest_etd;

CREATE TABLE IF NOT EXISTS etudiants (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nom VARCHAR(100) NOT NULL,
  prenom VARCHAR(100) NOT NULL,
  email VARCHAR(150) UNIQUE
);

CREATE TABLE IF NOT EXISTS notes (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  etudiant_id BIGINT NOT NULL,
  matiere VARCHAR(100) NOT NULL,
  valeur DECIMAL(5,2) NOT NULL,
  CONSTRAINT fk_notes_etudiant FOREIGN KEY (etudiant_id) REFERENCES etudiants(id) ON DELETE CASCADE
);
