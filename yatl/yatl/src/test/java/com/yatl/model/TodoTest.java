package com.yatl.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TodoTest {
	private Todo todo;

	// this method is called before each test
	// giving us a fresh todo object to work with
	@BeforeEach
	public void setUp() {
		// Create a new todo object
		todo = new Todo(1, "Start thinking programatically and problem-solving", true);
	}

	@Test
	public void testTodoCreated() {
		// Use the getters to assert the todo object was created with the expected values
		// test each of the getters return the values in the todo object created in the
		// setUp method
		
		assertEquals(1, todo.getId());
		assertEquals("Start thinking programatically and problem-solving", todo.getTitle());
		assertEquals(true, todo.isDone());
	}

	@Test
	public void testTodoSetters() {
		// Use the setter to update the todo object and then use the getter to assert
		// the todo object was updated with the expected values
		todo.setTitle("Complete that lab");
		assertEquals("Complete that lab", todo.getTitle());
		
		todo.setId(10);
		assertEquals(10, todo.getId());
		
		todo.setDone(true);
		assertEquals(true, todo.isDone());
	}
}
