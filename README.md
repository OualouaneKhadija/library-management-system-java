# Gestion Bibliothèque EST

A comprehensive desktop-based library management system built with Java. This application simplifies the day-to-day operations of managing a library, including tracking books, members, loans, and generating reports.

## Features (What the project does)
*   **User Management**: Secure authentication system with Role-Based Access Control (Admin/User).
*   **Book Management**: Add, update, delete, and search books by category, title, or author.
*   **Member Management**: Register and manage library members (Adherents) with borrowing limits.
*   **Loan Tracking**: Manage book checkout and returns, track overdue items, and enforce availability rules.
*   **Data Export**: Built-in functionality to import and export data via CSV.
*   **Dashboard**: Visual overview of library statistics and current status.

## Technologies Used
*   **Language**: Java 21 (JDK 21)
*   **Build Tool**: Maven
*   **Database**: MySQL (Connector 8.2.0)
*   **GUI Framework**: Java Swing (Swing UI with custom panels and frames)
*   **Security**: BCrypt (for secure password hashing)
*   **Utilities**: Apache Commons CSV (for data processing)
*   **Testing**: JUnit 5

## What I Learned
During the development of this project, I gained simplified experience in:
*   **MVC Architecture**: Implementing the Model-View-Controller pattern to separate concern (DAO, Services, UI).
*   **Database Integration**: Using JDBC for robust database connectivity and SQL management.
*   **Security Best Practices**: Implementing secure authentication flows and password policies using BCrypt.
*   **Desktop UI Development**: Designing responsive and interactive user interfaces using Java Swing.
*   **Resources Management**: Handling configuration files and SQL scripts via Java Resources.
*   **Dependency Management**: Configuring and managing project dependencies effectively with Maven.

## How to Run the Project

### Prerequisites
*   Java Development Kit (JDK) 21 or higher
*   Maven installed and configured
*   MySQL Server running locally

### Database Setup
1.  Ensure your MySQL server is running.
2.  Create a database named `bibliotheque_est` (or configure your own in `database.properties`).
3.  The application includes an `init.sql` script that automatically creates the necessary tables on the first run.

### Configuration
By default, the application connects to:
*   **Host**: localhost:3306
*   **Database**: bibliotheque_est
*   **User**: root
*   **Password**: Strongpassword22V%

To customize this, create or edit `src/main/resources/database.properties` with your credentials:
```properties
db.host=localhost
db.port=3306
db.name=bibliotheque_est
db.user=your_username
db.password=your_password
```

### Installation & Execution
1.  Clone the repository:
    ```bash
    git clone https://github.com/your-username/gestion-bibliotheque.git
    cd gestion-bibliotheque
    ```

2.  Build the project using Maven:
    ```bash
    mvn clean install
    ```

3.  Run the application:
    *   **Via Maven**:
        ```bash
        mvn exec:java -Dexec.mainClass="ma.est.gestion_bibliotheque.App"
        ```
    *   **Via JAR**:
        ```bash
        java -jar target/gestion-bibliotheque-0.0.1-SNAPSHOT-jar-with-dependencies.jar
        ```

### Default Credentials
*   **Admin**: `admin` / `admin123`
*   **User**: `user1` / `user123`
