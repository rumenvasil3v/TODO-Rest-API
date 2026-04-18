package com.yatl;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItems;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.yatl.util.Database;
import com.yatl.util.TestSeeder;

import io.javalin.Javalin;


public class IntegrationTests {
	
	Javalin app;
	TestSeeder seeder;
	
	int port = 6000;
	
	String baseUrl = "http://localhost:" + port;
	
	@BeforeEach
	public void setUp() {
		String url = "jdbc:sqlite::memory:";
		seeder = new TestSeeder(url);
		seeder.createTables();
		Database.getInstance(seeder.getConnection());
		app = AppConfig.startServer(port);
	}
	
	@Test
	public void testGetAllTodos() {
		given().when().get(baseUrl + "/todos").then().assertThat().statusCode(200);
	}
	
	@Test
	public void testGetAllTodos2() {
		given().when().get(baseUrl + "/todos")
						.then()
						.assertThat()
						.statusCode(200)
						.body("id", hasItems(1, 2, 3, 4))
						.body("title", hasItems("Learn Java", "Vote for Joe", "Buy a car", "Ace Joes Module"));
	}
	
	@Test
	public void testGetTodoById() {
		given().when().get(baseUrl + "/todos/1")
						.then()
						.assertThat()
						.statusCode(200)
						.body("id", equalTo(1))
						.body("title", equalTo("Learn Java"));
	}
	
	@Test
	public void testGetTodosByStatusCompleted() {
		given().when().get(baseUrl + "/todos?status=completed")
						.then()
						.assertThat()
						.statusCode(200)
						.body("id", hasItems(4))
						.body("title", hasItems("Ace Joes Module"));
	}
	
	@Test
	public void testGetTodosByStatusActive() {
		given().when().get(baseUrl + "/todos?status=active")
						.then()
						.assertThat()
						.statusCode(200)
						.body("id", hasItems(1, 2, 3))
						.body("title", hasItems("Learn Java", "Buy a car", "Vote for Joe"));
	}
	
	@Test
	public void testGetInvalidTodoItem404Status() {
		given().when().get(baseUrl + "/todos/5")
						.then()
						.assertThat()
						.statusCode(404)
						.body(equalTo("Todo item not found"));
	}
	
	@AfterEach
	public void tearDown() {
		app.stop();
	}
}
