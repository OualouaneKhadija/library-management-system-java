-- Base de données pour Gestion Bibliothèque

-- Table Utilisateur (comptes de connexion)
CREATE TABLE IF NOT EXISTS Utilisateur (
    id INT PRIMARY KEY AUTOINCREMENT,
    login VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL CHECK(role IN ('ADMIN', 'USER')),
    actif BOOLEAN DEFAULT 1,
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table Catégorie
CREATE TABLE IF NOT EXISTS Categorie (
    id INT PRIMARY KEY AUTOINCREMENT,
    nom VARCHAR(100) UNIQUE NOT NULL,
    description TEXT
);

-- Table Livre
CREATE TABLE IF NOT EXISTS Livre (
    isbn VARCHAR(20) PRIMARY KEY,
    titre VARCHAR(255) NOT NULL,
    auteur VARCHAR(255) NOT NULL,
    categorie_id INT NOT NULL,
    nb_exemplaires INT NOT NULL DEFAULT 1,
    nb_disponibles INT NOT NULL DEFAULT 1,
    date_ajout TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (categorie_id) REFERENCES Categorie(id),
    CHECK(nb_disponibles >= 0),
    CHECK(nb_disponibles <= nb_exemplaires)
);

-- Table Adhérent (membres de la bibliothèque)
CREATE TABLE IF NOT EXISTS Adherent (
    num_adherent INT PRIMARY KEY AUTOINCREMENT,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    telephone VARCHAR(20),
    nb_emprunts_actifs INT DEFAULT 0,
    bloque BOOLEAN DEFAULT 0,
    date_inscription TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CHECK(nb_emprunts_actifs >= 0 AND nb_emprunts_actifs <= 3)
);

-- Table Emprunt
CREATE TABLE IF NOT EXISTS Emprunt (
    id INT PRIMARY KEY AUTOINCREMENT,
    adherent_id INT NOT NULL,
    livre_isbn VARCHAR(20) NOT NULL,
    date_emprunt TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    date_retour_prevue DATE NOT NULL,
    date_retour_reelle TIMESTAMP NULL,
    statut VARCHAR(20) NOT NULL CHECK(statut IN ('EN_COURS', 'RETOURNE', 'RETARD')),
    FOREIGN KEY (adherent_id) REFERENCES Adherent(num_adherent),
    FOREIGN KEY (livre_isbn) REFERENCES Livre(isbn)
);

-- Table Log (traçabilité)
CREATE TABLE IF NOT EXISTS Log (
    id INT PRIMARY KEY AUTOINCREMENT,
    date_action TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    utilisateur_login VARCHAR(50),
    action VARCHAR(50) NOT NULL,
    details TEXT,
    FOREIGN KEY (utilisateur_login) REFERENCES Utilisateur(login)
);

-- Données initiales

-- Catégories
INSERT INTO Categorie (nom, description) VALUES 
('Informatique', 'Livres de programmation et technologies'),
('Mathématiques', 'Livres de mathématiques appliquées'),
('Physique', 'Livres de physique générale'),
('Littérature', 'Romans et littérature générale');

-- Utilisateur admin par défaut (password: admin123)
INSERT INTO Utilisateur (login, password, role, actif) VALUES 
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'ADMIN', 1);

-- Utilisateur test (password: user123)
INSERT INTO Utilisateur (login, password, role, actif) VALUES 
('user1', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi', 'USER', 1);

-- Quelques livres d'exemple
INSERT INTO Livre (isbn, titre, auteur, categorie_id, nb_exemplaires, nb_disponibles) VALUES 
('978-2-212-67916-4', 'Clean Code', 'Robert C. Martin', 1, 3, 3),
('978-2-212-13856-7', 'Design Patterns', 'Gang of Four', 1, 2, 2),
('978-2-100-79829-7', 'Analyse Mathématique', 'Jean Dieudonné', 2, 5, 5);

-- Adhérents d'exemple
INSERT INTO Adherent (nom, prenom, email, telephone) VALUES 
('Alami', 'Mohammed', 'malami@est.ma', '0612345678'),
('Bennani', 'Fatima', 'fbennani@est.ma', '0623456789');