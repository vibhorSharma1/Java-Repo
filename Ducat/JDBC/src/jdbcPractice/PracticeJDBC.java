package jdbcPractice;

import java.sql.*;

public class PracticeJDBC {

	public static void main(String []args) throws Exception {
//			To load the driver
		
		Class.forName("oracle.jdbc.driver.OracleDriver");
		
//		To build the Connection
		Connection conn=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521/freepdb1","vibhor","vibhor321");
		
//		to create statement in DB
		Statement statement=conn.createStatement();
		
//		to execute query
		ResultSet rs=statement.executeQuery("select * from userDetails");
//		to print the result
		while(rs.next()) {
			System.out.println(rs.getString(1) +" "+ rs.getInt(2));
		}
	}
}
