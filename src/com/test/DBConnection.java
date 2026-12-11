package com.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class DBConnection {

	public static Connection getConnection(){

		Connection con = null;
		try {
				Driver driver = new Driver();

				String url = "jdbc:mysql://localhost:3306/player_db?createDatabaseIfNotExist=true";

				String username = "root";

				String password = "root";

				con = DriverManager.getConnection(url, username, password);
				//   System.out.println("Database Connected Successfully!");
		}catch(Exception e){
				System.out.println(e);
			}
	return con;
	}
}