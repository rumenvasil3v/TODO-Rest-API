package com.yatl.model;

public class Todo {
	
	private int id;
	private String title;
	private boolean done;
	
	public Todo(int id, String title, boolean done) {
		this.setId(id);
		this.setTitle(title);
		this.setDone(done);
	}

	public boolean isDone() {
		return done;
	}

	public void setDone(boolean done) {
		this.done = done;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	@Override
	public String toString() {
		return "Todo: " + this.id + " " + this.title + " " + this.done;
	}
}
