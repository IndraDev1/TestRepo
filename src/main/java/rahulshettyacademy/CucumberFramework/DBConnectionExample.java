package rahulshettyacademy.CucumberFramework;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import rahulshettyacademy.CucumberFramework.DBUtil;

public class DBConnectionExample {
	
	static DBUtil dbUtility = new DBUtil();

    // Database connection details
    private static final String URL = "jdbc:postgresql://65.1.225.157:5437/wrf_qa"; // Replace with your DB URL
    private static final String USER = "wrptest"; // Replace with your DB username
    private static final String PASSWORD = "Wrp4dfsfdm#1222"; // Replace with your DB password

    public static void main(String[] args) {
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            // Step 1: Load the PostgreSQL JDBC driver (optional in modern JDBC versions)
            Class.forName("org.postgresql.Driver");

            // Step 2: Establish a connection to the database
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to the database successfully!");
            statement = connection.createStatement();

            // Execute a SELECT query
            String selectQuery = "select * from payment_portal.customer where customer_id ='MF21134'"; // Change to your table name
            resultSet = statement.executeQuery(selectQuery);
            System.out.println(resultSet);

//            while (resultSet.next()) {
//                String id = resultSet.getString("customer_id"); // Replace with your column name
//                String name = resultSet.getString("customer_name"); // Replace with your column name
//                // Add other columns as needed
//                System.out.println("ID: " + id + ", Name: " + name); // Adjust output as needed
//            }
            System.out.printf("%-15s %-20s %-30s\n", "Customer ID", "Name", "Email");
            System.out.println("--------------------------------------------------------------");

            // Iterate through the result set and print each row in tabular format
            while (resultSet.next()) {
                String customerId = resultSet.getString("customer_id");  // Adjust based on your table's column names
                String customerName = resultSet.getString("customer_name");  // Adjust based on your table's column names
                String email = resultSet.getString("email");  // Adjust based on your table's column names
                // Print each row in a formatted manner
                System.out.printf("%-15s %-20s %-30s\n", customerId, customerName, email);
            }
            
        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver not found. Include it in your library path!");
        } finally {
            // Step 4: Close the connection
            if (connection != null) {
                try {
                    connection.close();
                    System.out.println("Connection closed.");
                } catch (SQLException e) {
                    System.out.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }
	public static Map<String, Object> getPaymentTransactionMap(String paymentID) throws ClassNotFoundException, SQLException {
		List<Map<String, Object>> rows = null;
        Connection connection = null;
        Class.forName("org.postgresql.Driver");

        // Step 2: Establish a connection to the database
        connection = DriverManager.getConnection(URL, USER, PASSWORD);
        System.out.println("Connected to the database successfully!");
		try {
			ResultSet rs = dbUtility.getResultSet(connection, "select * from payment_portal.customer");
			rows = resultSetToList(rs);
			rs.close();
			connection.close();
		}catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
		} finally {
			dbUtility.closeConnection(connection);
		}
		return rows.get(0);
	}
	
	private static List<Map<String, Object>> resultSetToList(ResultSet resultSet) {
		if (resultSet == null) {
            return null;
        }
	    List<Map<String, Object>> resultList = new ArrayList<>();
	    try {
	    	while (resultSet.next()) {
		    	Map<String, Object> row = new HashMap<>();
		    	ResultSetMetaData metaData = resultSet.getMetaData();
		        int columnCount = metaData.getColumnCount();

	            for (int i = 1; i <= columnCount; i++) {
	                String columnName = metaData.getColumnName(i);
	                Object columnValue = resultSet.getObject(i);
	                row.put(columnName, columnValue);
	            }
	            resultList.add(row);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    
	    System.out.println(resultList.size());
	    return resultList;
	}
}
