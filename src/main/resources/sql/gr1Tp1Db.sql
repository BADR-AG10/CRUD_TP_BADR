
CREATE DATABASE IF NOT EXISTS gr1Tp1Db
CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE gr1Tp1Db;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS livre;
DROP TABLE IF EXISTS auteur;
DROP TABLE IF EXISTS utilisateur;
SET FOREIGN_KEY_CHECKS = 1;


CREATE TABLE utilisateur (
                             login VARCHAR(100) PRIMARY KEY,
                             password VARCHAR(100) NOT NULL,
                             role VARCHAR(20) NOT NULL -- 'Admin' ou 'Visiteur'
);


CREATE TABLE auteur (
                        matricule INT PRIMARY KEY,
                        nom VARCHAR(100) NOT NULL,
                        prenom VARCHAR(100) NOT NULL,
                        genre ENUM('Masculin', 'Féminin') NOT NULL -- Respect strict de l'énoncé
);

-- 5. Table LIVRE
CREATE TABLE livre (
                       isbn INT PRIMARY KEY,
                       titre VARCHAR(255) NOT NULL,
                       description TEXT,
                       date_edition DATE NOT NULL,
                       editeur ENUM('ENI', 'DUNOD', 'FIRST') NOT NULL, -- Liste imposée par le TP
                       matricule INT,
                       CONSTRAINT fk_auteur FOREIGN KEY (matricule)
                           REFERENCES auteur(matricule) ON DELETE CASCADE
);


INSERT INTO utilisateur (login, password, role) VALUES
                                                    ('admin@test.com', 'admin123', 'Admin'),
                                                    ('visiteur@test.com', 'visiteur123', 'Visiteur');


INSERT INTO auteur (matricule, nom, prenom, genre) VALUES
                                                       (1, 'Hugo', 'Victor', 'Masculin'),
                                                       (2, 'Sand', 'George', 'Féminin'),
                                                       (3, 'Molière', 'Jean-Baptiste', 'Masculin');

INSERT INTO livre (isbn, titre, description, date_edition, editeur, matricule) VALUES
                                                                                   (101, 'Les Misérables', 'Un classique de la littérature française.', '1862-01-01', 'ENI', 1),
                                                                                   (102, 'Indiana', 'Premier roman de George Sand.', '1832-05-19', 'DUNOD', 2),
                                                                                   (103, 'Le Tartuffe', 'Comédie célèbre sur l''hypocrisie.', '1664-05-12', 'FIRST', 3);

