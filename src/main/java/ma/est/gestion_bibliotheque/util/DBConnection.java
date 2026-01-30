package ma.est.gestion_bibliotheque.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class DBConnection {
    // Configuration par défaut (peut être remplacée par database.properties)
    private static String DB_HOST = "localhost";
    private static String DB_PORT = "3306";
    private static String DB_NAME = "bibliotheque_est";
    private static String DB_USER = "root";
    private static String DB_PASSWORD = "Strongpassword22V%";
    
    private static Connection connection = null;

    // Constructeur privé pour pattern Singleton
    private DatabaseConnection() {
    }

    /**
     * Charge la configuration depuis database.properties si disponible
     */
    private static void loadConfig() {
        try {
            // Essayer de charger depuis les resources
            InputStream is = DBConnection.class.getClassLoader()
                .getResourceAsStream("database.properties");
            
            if (is != null) {
                Properties props = new Properties();
                props.load(is);
                
                DB_HOST = props.getProperty("db.host", DB_HOST);
                DB_PORT = props.getProperty("db.port", DB_PORT);
                DB_NAME = props.getProperty("db.name", DB_NAME);
                DB_USER = props.getProperty("db.user", DB_USER);
                DB_PASSWORD = props.getProperty("db.password", DB_PASSWORD);
                
                is.close();
                System.out.println("✓ Configuration chargée depuis database.properties");
            } else {
                System.out.println("ℹ Utilisation de la configuration par défaut");
            }
        } catch (IOException e) {
            System.out.println("⚠ Erreur lors du chargement de la configuration, utilisation des valeurs par défaut");
        }
    }

    /**
     * Obtient la connexion à la base de données (Singleton)
     * Crée la base si elle n'existe pas
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Charger la configuration
                loadConfig();
                
                // Charger le driver MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Construction de l'URL de connexion
                String url = String.format(
                    "jdbc:mysql://%s:%s/%s?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
                    DB_HOST, DB_PORT, DB_NAME
                );
                
                // Créer la connexion
                connection = DriverManager.getConnection(url, DB_USER, DB_PASSWORD);
                
                System.out.println("✓ Connexion à MySQL établie");
                System.out.println("  Database: " + DB_NAME + "@" + DB_HOST + ":" + DB_PORT);
                
                // Initialiser la base de données si nécessaire
                initDatabase();
            }
            return connection;
        } catch (ClassNotFoundException e) {
            System.err.println("✗ Driver MySQL non trouvé");
            System.err.println("  Vérifiez que mysql-connector-j est dans le pom.xml");
            e.printStackTrace();
            return null;
        } catch (SQLException e) {
            System.err.println("✗ Erreur de connexion à MySQL");
            System.err.println("  Host: " + DB_HOST + ":" + DB_PORT);
            System.err.println("  Database: " + DB_NAME);
            System.err.println("  User: " + DB_USER);
            System.err.println("\n  Vérifiez que :");
            System.err.println("  1. MySQL est démarré");
            System.err.println("  2. La base de données '" + DB_NAME + "' existe");
            System.err.println("  3. L'utilisateur '" + DB_USER + "' a les droits nécessaires");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Initialise la base de données en exécutant le script init.sql
     */
    private static void initDatabase() {
        try {
            // Lire le fichier init.sql depuis les resources
            InputStream is = DatabaseConnection.class.getClassLoader()
                .getResourceAsStream("init.sql");
            
            if (is == null) {
                System.out.println("⚠ Fichier init.sql non trouvé");
                System.out.println("  Vous devez créer la base manuellement ou ajouter init.sql dans src/main/resources/");
                return;
            }

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8)
            );
            
            StringBuilder sql = new StringBuilder();
            String line;
            
            while ((line = reader.readLine()) != null) {
                // Ignorer les commentaires et lignes vides
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }
                sql.append(line).append(" ");
            }
            
            reader.close();
            
            // Exécuter les commandes SQL
            Statement stmt = connection.createStatement();
            String[] commands = sql.toString().split(";");
            
            int successCount = 0;
            for (String command : commands) {
                command = command.trim();
                if (!command.isEmpty()) {
                    try {
                        stmt.execute(command);
                        successCount++;
                    } catch (SQLException e) {
                        // Ignorer certaines erreurs courantes
                        String msg = e.getMessage().toLowerCase();
                        if (!msg.contains("duplicate") && 
                            !msg.contains("already exists") &&
                            !msg.contains("can't drop")) {
                            System.err.println("⚠ Erreur SQL: " + e.getMessage());
                        }
                    }
                }
            }
            
            stmt.close();
            System.out.println("✓ Base de données initialisée (" + successCount + " commandes exécutées)");
            
        } catch (Exception e) {
            System.err.println("✗ Erreur lors de l'initialisation de la base de données");
            e.printStackTrace();
        }
    }

    /**
     * Ferme la connexion à la base de données
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("✓ Connexion à MySQL fermée");
            }
        } catch (SQLException e) {
            System.err.println("✗ Erreur lors de la fermeture de la connexion");
            e.printStackTrace();
        }
    }

    /**
     * Teste la connexion à la base de données
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
    
    /**
     * Obtient les informations de connexion actuelles
     */
    public static String getConnectionInfo() {
        return String.format("MySQL - %s:%s/%s (user: %s)", 
            DB_HOST, DB_PORT, DB_NAME, DB_USER);
    }
}