package com.todolist;

import java.security.Timestamp;

public class Task {
int id;
String title;
String status;
Timestamp date_and_time;

public Task(int id, String title, String status, Timestamp date_and_time) {
	super();
	this.id = id;
	this.title = title;
	this.status = status;
	this.date_and_time = date_and_time;
}


}
