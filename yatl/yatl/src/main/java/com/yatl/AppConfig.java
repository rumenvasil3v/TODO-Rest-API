package com.yatl;

import com.yatl.controller.TodoController;
import com.yatl.dao.TodoDao;

import io.javalin.Javalin;

public class AppConfig {
	
	public static Javalin startServer(int port) {
		TodoDao todoDao = new TodoDao();
		TodoController todoController = new TodoController(todoDao);
		
		Javalin app = Javalin.create(config -> {
			config.routes.get("/todos", ctx -> {
				String status = ctx.queryParam("status");
				if (status != null) {
					todoController.getTodosByStatus(ctx);
				} else {
					todoController.getAllTodos(ctx);
				}
			});
			config.routes.get("/todos/{id}", ctx -> todoController.getTodoById(ctx));
			config.routes.post("/todos/{id}/comments", ctx -> todoController.createComment(ctx));
			config.routes.delete("/comments/{id}", ctx -> todoController.deleteComment(ctx));
			config.routes.get("/todos/{id}/comments", ctx -> todoController.getTodoComments(ctx));
		}).start(port);
		
		
		return app;
	}
}
