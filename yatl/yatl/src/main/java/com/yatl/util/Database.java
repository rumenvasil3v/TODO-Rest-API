package com.yatl.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
	private static Database instance;
	private Connection connection;

	String path;

	private Database(String path) {
		this.path = path;
		try {
			this.connection = DriverManager.getConnection(this.path);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	private Database(Connection conn) {
		this.connection = conn;
	}

	public void runMigrations() {
		try {
			System.out.println("Running Flyway migrations...");

			// Create Flyway instance using the database connection
			org.flywaydb.core.Flyway flyway = org.flywaydb.core.Flyway.configure()
					.dataSource(this.path, "", "")
					.locations("classpath:/db/migration")
					.baselineOnMigrate(true)
					.baselineVersion("0")
					.load();

			var result = flyway.migrate();
			System.out.println("Migrations completed! Applied: " + result.migrationsExecuted);
		} catch (Exception e) {
			System.err.println("Flyway migration failed: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public static Database getInstance(Connection conn) {
		instance = new Database(conn);

		return instance;
	}

	public static Database getInstance(String path) {
		if (instance == null) {
			instance = new Database(path);
		}

		return instance;
	}

	public static Database getInstance() {

		if (instance == null) {
			throw new IllegalArgumentException("Database instance not set");
		}

		return instance;
	}

	public Connection getConnection() {
		return this.connection;
	}
}
