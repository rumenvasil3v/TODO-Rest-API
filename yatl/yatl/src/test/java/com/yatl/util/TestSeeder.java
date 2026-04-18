package com.yatl.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TestSeeder {

	/**
	 * The connection to the database.
	 */

	Connection conn;

	/**
	 * The url to the database.
	 */
	String url;

	public TestSeeder(String url) {
		this.url = url;

		try {
			conn = DriverManager.getConnection(url);
			createTables();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void createTables() {
		try {
			Statement stmt = conn.createStatement();
			stmt.execute("DROP TABLE IF EXISTS todos");
			stmt.execute("DROP TABLE IF EXISTS comments");
			stmt.execute("CREATE TABLE todos (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, completed BOOLEAN DEFAULT 0)");
			stmt.execute("CREATE TABLE comments (id INTEGER PRIMARY KEY AUTOINCREMENT, todo_id INTEGER NOT NULL, content TEXT NOT NULL, FOREIGN KEY (todo_id) REFERENCES todos(id) ON DELETE CASCADE)");
			
			stmt.execute("INSERT INTO todos (id, title) VALUES (1, 'Learn Java')");
			stmt.execute("INSERT INTO todos (id, title) VALUES (2, 'Vote for Joe')");
			stmt.execute("INSERT INTO todos (id, title) VALUES (3, 'Buy a car')");
			stmt.execute("INSERT INTO todos (id, title, completed) VALUES (4, 'Ace Joes Module', 1)");
			stmt.execute("INSERT INTO comments (id, todo_id, content) VALUES (1, 1, 'There is progress')");
			stmt.execute("INSERT INTO comments (id, todo_id, content) VALUES (2, 1, 'I love that')");
			stmt.execute("INSERT INTO comments (id, todo_id, content) VALUES (3, 1, 'Keep pushing')");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public Connection getConnection() {
		return conn;
	}

	public void closeConnection() {
		try {
			conn.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}

