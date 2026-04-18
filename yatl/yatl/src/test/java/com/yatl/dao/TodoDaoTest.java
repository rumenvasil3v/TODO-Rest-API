package com.yatl.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.yatl.model.Todo;
import com.yatl.util.Database;
import com.yatl.util.TestSeeder;

public class TodoDaoTest {

	TodoDao todoDao;

	@BeforeEach
	public void setUp() {
		String url = "jdbc:sqlite::memory:";
		TestSeeder seeder = new TestSeeder(url);
		seeder.createTables();
		Database.getInstance(seeder.getConnection());
		todoDao = new TodoDao();
	}

	@Test
	public void testGetAllTodos() {
		try {
			List<Todo> todos = todoDao.getAll();
			assertEquals(4, todos.size());
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			fail("SQL Exception");
			e.printStackTrace();
		}
	}

	@Test
	public void testById() {
		try {
			String title = todoDao.getById(1).getTitle();

			assertEquals("Learn Java", title);
		} catch (SQLException e) {
			fail("SQL Exception");
			e.printStackTrace();
		}
	}

	@Test
	public void testGetByStatus() {
		try {
			int length = todoDao.getByStatus(true).size();

			assertEquals(1, length);
		} catch (SQLException e) {
			fail("SQL Exception");
			e.printStackTrace();
		}
	}

	@Test
	public void testCreateComment() {
		try {
			int key = todoDao.createCommentForThatTodoId(1, "How does it look? Futuristic?");
			assertEquals(4, key);
		} catch (SQLException e) {
			fail("SQL Exception");
			e.printStackTrace();
		}
	}

	@Test
	public void testDeleteComment() {
		try {
			boolean isItDeleted = todoDao.deleteComment(2);
			
			assertEquals(true, isItDeleted);
		} catch (SQLException e) {
			fail("SQL Exception");
			e.printStackTrace();
		}
	}
}
