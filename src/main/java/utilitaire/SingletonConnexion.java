package utilitaire;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class SingletonConnexion {
private static Connection conn;
static {
try {
Class.forName("com.mysql.cj.jdbc.Driver"); 
conn = DriverManager.getConnection("jdbc:mysql://localhost:4306/sao_bank", "root","");
System.out.println("Connexion réussie !");
} catch (ClassNotFoundException | SQLException e) {
e.printStackTrace();
throw new RuntimeException("Erreur de connexion à la base de données.");
}
}
public static Connection getConnection() {
return conn;
}
}