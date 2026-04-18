package com.yatl.controller;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.yatl.dao.TodoDao;

import io.javalin.http.Context;
import io.javalin.validation.Validator;

public class TodoControllerTest {

	private Context ctx;
	private TodoDao todoDao;
	private TodoController todoController;
	Validator<Integer> validator;	

	@BeforeEach
	public void setUp() {
		ctx = mock(Context.class);
		todoDao = mock(TodoDao.class);
		validator = mock(Validator.class);
		todoController = new TodoController(todoDao);
	}

	@Test
	public void testGetAllTodos() {
		todoController.getAllTodos(ctx);

		try {
			verify(todoDao, times(1)).getAll();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void testGetTodoByStatus() {
		try {
			when(ctx.queryParam("status")).thenReturn("completed");
			todoController.getTodosByStatus(ctx);
			verify(todoDao).getByStatus(true);
			
			when(ctx.queryParam("status")).thenReturn("active");
			todoController.getTodosByStatus(ctx);
			verify(todoDao).getByStatus(false);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	@Test
	public void testThrows500WhenGetAllDatabaseError() {
		try {
			todoController.getAllTodos(ctx);
			when(todoDao.getAll()).thenThrow(new SQLException());
		} catch (SQLException e) {
			verify(ctx).status(500);	
			e.printStackTrace();
		}
	}
	
	@Test
	public void testGetTodoById() {
		try {
			// Create a mock Validator and stub its get() method
			
			when(validator.get()).thenReturn(1);
			
			// Stub ctx.pathParamAsClass to return the mocked Validator
			when(ctx.pathParamAsClass("id", Integer.class)).thenReturn(validator);
			// Call the method
			todoController.getTodoById(ctx);
			
			// Verify that getById was called with the correct ID
			verify(todoDao).getById(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void testThrows500WhenGetByIdDatabaseError() {
		try {
			when(validator.get()).thenReturn(1);
			when(ctx.pathParamAsClass("id", Integer.class)).thenReturn(validator);
			
			todoController.getTodoById(ctx);
			when(todoDao.getById(1)).thenThrow(new SQLException());
		} catch (SQLException e) {
			verify(ctx).status(500);
			e.printStackTrace();
		}
	}
	
	@Test
	public void testThrows404WhenTodoNotFound() {
		try {
			when(validator.get()).thenReturn(2);
			when(ctx.pathParamAsClass("id", Integer.class)).thenReturn(validator);
			
			todoController.getTodoById(ctx);
			when(todoDao.getById(2)).thenReturn(null);
		} catch (NullPointerException e) {
			verify(ctx).status(404);
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
