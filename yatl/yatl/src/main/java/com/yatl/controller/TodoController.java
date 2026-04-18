package com.yatl.controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jetbrains.annotations.NotNull;

import com.yatl.dao.TodoDao;
import com.yatl.model.Todo;

import io.javalin.http.Context;
import io.javalin.http.Handler;

public class TodoController {
	
	private final TodoDao todoDao;
	
	public TodoController(TodoDao todoDao) {
		this.todoDao = todoDao;
	}
	
	public void getAllTodos(Context ctx) {
		try {
			List<Todo> todos = this.todoDao.getAll();
			ctx.json(todos);
		} catch (SQLException e) {
			ctx.status(500);
			ctx.result("Couldn't fetch todos");
		}
	}
	
	public void getTodoById(Context ctx) {
		try {
			Todo item = this.todoDao.getById(ctx.pathParamAsClass("id", Integer.class).get());
			
			if (item == null) {
				throw new NullPointerException("Todo item not found");
			}
			
			ctx.json(item);
		} catch (SQLException sqlException) {
			ctx.status(500);
			ctx.result("Internal server error");
		} catch (NullPointerException e) {
			ctx.status(404);
			ctx.result("Todo item not found");
		}
	}

	public void getTodosByStatus(Context ctx) {
		try {
			List<Todo> resultTodos = null;
			
			String ctxParam = ctx.queryParam("status");
			
			if (ctxParam != null && ctxParam.equals("completed")) {
				resultTodos = this.todoDao.getByStatus(true);
			} else if (ctxParam != null && ctxParam.equals("active")) {
				resultTodos = this.todoDao.getByStatus(false);
			}
			
			ctx.json(resultTodos);
		} catch (SQLException exception) {
			ctx.status(500);
			ctx.result("Internal server error");
		}
	}

	public void createComment(Context ctx) {
		Map<String, Object> response = new HashMap<>();
		int todoId = Integer.parseInt(ctx.pathParam("id"));
		String content = ctx.formParam("content");
		System.out.println("Received request to create comment for todo ID: " + todoId + " with content: " + content);
		
		// Validate content
		
		if (content == null) {
			ctx.status(400).result("Content cannot be empty");
			return;
		}
		
		// Check todo exists
		try {
			Todo todo = todoDao.getById(todoId);
			
			if (todo == null) {
				ctx.status(404);
				response.put("message", "Todo not found");
				ctx.json(response);
				return;
			}
			
			int commentId = this.todoDao.createCommentForThatTodoId(todoId, content);
			ctx.status(201);
			response.put("id", commentId);
			ctx.json(response);
		} catch (SQLException e) {
			ctx.status(500).result("Failed to create comment: " + e.getMessage());
		}	
	}

	public void deleteComment(Context ctx) {
		Map<String, Object> response = new HashMap<>();
		int commentId = Integer.parseInt(ctx.pathParam("id"));
		
		try {
			boolean isDeleted = this.todoDao.deleteComment(commentId);
			
			if (!isDeleted) {
				ctx.status(404);
				response.put("message", "Comment not found");
				ctx.json(response);
				return;
			}
			
			ctx.status(200);
			response.put("message", "Comment deleted successfully");
			ctx.json(response);
		} catch (SQLException e) {
			ctx.status(500).result("Failed to delete comment: " + e.getMessage());
		}
	}

	public void getTodoComments(Context ctx) {
		Map<Integer, String> response = new HashMap<>();
		
		int todoId = Integer.parseInt(ctx.pathParam("id"));
		
		try {
			response = this.todoDao.getTodoComments(todoId);
			ctx.json(response);
		} catch (SQLException e) {
			ctx.status(500).result("Couldn't fetch comments.");
			e.printStackTrace();
		}
	}
}
