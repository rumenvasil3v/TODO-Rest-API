package com.yatl.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.yatl.model.Todo;
import com.yatl.util.Database;

public class TodoDao {

	private final Database database;
	private final Connection conn;

	public TodoDao() {
		this.database = Database.getInstance();
		this.conn = database.getConnection();
	}

	public List<Todo> getAll() throws SQLException {
		// code to get all todo items from the todos table in the database
		List<Todo> items = new ArrayList<Todo>();

		Statement stmnt = this.conn.createStatement();
		ResultSet rs = stmnt.executeQuery("SELECT * FROM todos");

		while (rs.next()) {
			Todo todo = new Todo(rs.getInt("id"), rs.getString("title"), rs.getBoolean("completed"));
			System.out.println(todo.isDone());
			items.add(todo);
		}

		return items;
	}

	public Todo getById(int id) throws SQLException {
		String statement = "SELECT * FROM todos WHERE id = ?";
		PreparedStatement stmnt = this.conn.prepareStatement(statement);
		stmnt.setInt(1, id);
		ResultSet rs = stmnt.executeQuery();

		if (rs.next()) {
			return new Todo(rs.getInt("id"), rs.getString("title"), rs.getBoolean("completed"));
		}

		return null;
	}

	public List<Todo> getByStatus(boolean status) throws SQLException {
		String statement = "SELECT * FROM todos WHERE completed = " + status;
		List<Todo> todos = new ArrayList<Todo>();
		Statement stmnt = this.conn.createStatement();
		ResultSet rs = stmnt.executeQuery(statement);
		
		while (rs.next()) {
			Todo todo = new Todo(rs.getInt("id"), rs.getString("title"), rs.getBoolean("completed"));
			System.out.println(todo.isDone());
			todos.add(todo);
		}
		
		return todos;
	}

	public int createCommentForThatTodoId(int todoId, String content) throws SQLException {
		String statement = "INSERT INTO comments (todo_id, content) VALUES (?, ?)";
		PreparedStatement preparedStatement = this.conn.prepareStatement(statement);
		preparedStatement.setInt(1, todoId);
		preparedStatement.setString(2, content);
		preparedStatement.executeUpdate();
		
		ResultSet rs = preparedStatement.getGeneratedKeys();
		
		if (rs.next()) {
			return rs.getInt(1);
		}
		
		throw new SQLException("Failed to create comment: no generated ID returned.");
	}
	
	public boolean deleteComment(int commentId) throws SQLException {
		String statement = "DELETE FROM comments WHERE id = ?";
		PreparedStatement preparedStatement = this.conn.prepareStatement(statement);
		preparedStatement.setInt(1, commentId);
		int affectedRows = preparedStatement.executeUpdate();
		
		if (affectedRows > 0) {
			return true; // the comment was deleted
		}
		
		return false; // no comment with that id was found
	}

	public Map<Integer, String> getTodoComments(int todoId) throws SQLException {
		Map<Integer, String> comments = new HashMap<>();
		
		String statement = "SELECT * FROM comments WHERE todo_id = ?";
		PreparedStatement preparedStatement = this.conn.prepareStatement(statement);
		preparedStatement.setInt(1, todoId);
		ResultSet rs = preparedStatement.executeQuery();
		
		while (rs.next()) {
			comments.put(rs.getInt("id"), rs.getString("content"));
		}
		
		return comments;
	}
}
