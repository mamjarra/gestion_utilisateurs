package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class BdDao {
	private static Connection connection;

	public static Connection getConnection() {
	    try {
	        // verifie si elle est nulle OU si elle est fermee
	        if (connection == null || connection.isClosed()) {
	            Class.forName("com.mysql.cj.jdbc.Driver");
	            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestion_utilisateurs", "root", "passer123@");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return connection;
	}


}
