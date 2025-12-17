/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import com.google.gson.JsonObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author christos
 */
public class connectToDB {

	public static Connection connect() throws ClassNotFoundException {
		String url = new String("jdbc:mysql://localhost");
		String databaseName = new String("test");
		int port = 3306;
		String username = new String("root");
		String password = new String("");

		try {
			Class.forName("com.mysql.jdbc.Driver");
			Connection con = DriverManager.getConnection(url + ":" + port + "/" + databaseName + "?characterEncoding=UTF-8", username, password);
			System.out.println("[+] CONNECTION TO DATABASE ESTABLISHED SUCCESSFULLY\n");
			return con; //return the connection we created
		} catch (SQLException ex) {
			System.out.println("[-] CONNECTION TO DATABASE FAILED\n[!] ERROR MESSAGE:\n\t" + ex + "\n");
			return null; //return null because connection failed to established
		}
	}

	public static JsonObject getResultsToJSONObject(ResultSet rs) throws SQLException {
		ResultSetMetaData metadata = rs.getMetaData();
		int columnCount = metadata.getColumnCount();
		JsonObject object = new JsonObject();

		String row = "";
		for (int i = 1; i <= columnCount; i++) {
			String name = metadata.getColumnName(i);
			String value = rs.getString(i);
			object.addProperty(name, value);
		}
		return object;
	}

	public static String getResultsToJSON(ResultSet rs) throws SQLException {
		ResultSetMetaData metadata = rs.getMetaData();
		int columnCount = metadata.getColumnCount();
		JsonObject object = new JsonObject();

		String row = "";
		for (int i = 1; i <= columnCount; i++) {
			String name = metadata.getColumnName(i);
			String value = rs.getString(i);
			object.addProperty(name, value);
		}
		return object.toString();
	}
}
