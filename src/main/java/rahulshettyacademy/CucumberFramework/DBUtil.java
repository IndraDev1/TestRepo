package rahulshettyacademy.CucumberFramework;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class DBUtil {
	
	public Connection getDBConnection(Properties dbProperties, String project) {
		Connection connection = null;
		try {
			Class.forName("org.postgresql.Driver");
			connection = DriverManager
		            .getConnection(dbProperties.getProperty(project + "_ConnectionURL"),
		                    dbProperties.getProperty(project + "_username"), dbProperties.getProperty(project + "_password"));
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return connection;
	}
	
	public ResultSet getResultSet(Connection connection, String query) {
		ResultSet resultSet = null;
		try {
			resultSet = connection.createStatement().executeQuery(query);
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return resultSet;
	}
	
	public void closeConnection(Connection connection) {
		try {
			connection.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
