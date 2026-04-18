package com.yatl.util;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;

public class Seeder {
	
	public Seeder() {
		
		try {
			String databasePath = "src/main/resources/database.db";
			String url = "jdbc:sqlite:" + databasePath;
			Connection conn = DriverManager.getConnection(url);
			
			if (conn != null) {
				System.out.println("Connected to the database");
				Statement stmnt = conn.createStatement();
				stmnt.execute("DROP TABLE IF EXISTS todos");
				stmnt.execute("CREATE TABLE todos (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, completed BOOLEAN DEFAULT 0)");
				stmnt.execute("INSERT INTO todos (title) VALUES ('Learn Java')");
				stmnt.execute("INSERT INTO todos (title) VALUES ('Vote for Joe')");
				stmnt.execute("INSERT INTO todos (title) VALUES ('Buy a car')");
				
				// insert a completed todo
				stmnt.execute("INSERT INTO todos (title, completed) VALUES ('Ace Software Engineering', 1)");
				
				ResultSet rs = stmnt.executeQuery("SELECT * FROM todos");
				
				while (rs.next()) {
					System.out.println(rs.getInt("id") + " " + rs.getString("title") + " " + rs.getBoolean("completed"));
				}
				
				conn.close();
			} else {
				System.out.println("Failed to connect to the database");
			}
		} catch (Exception exception) {
			System.out.println(exception.getMessage());
		}
	}
}
