package com.yatl;

import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.yatl.dao.TodoDao;
import com.yatl.model.Todo;
import com.yatl.util.Database;

public class Main {
	
	public static void main(String[] args) {
			
		String databasePath = "C:/Users/Rumen/Documents/yatl/yatl/src/main/resources/database.db";
		String url = "jdbc:sqlite:" + databasePath;
		Database.getInstance(url);
		Database.getInstance().runMigrations();
		AppConfig.startServer(8000);
		
//		List<Todo> items = new ArrayList<Todo>();
//		// This line prints working directory
//		System.out.println("Working Directory = " + System.getProperty("user.dir"));
//		
//		TodoDao todoDao = new TodoDao();
//		try {
//			items = todoDao.getAll();
//		} catch (SQLException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		
//		for (Todo item: items) {
//			System.out.println(item.toString());
//		}
	}
}
