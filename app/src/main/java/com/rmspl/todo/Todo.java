package com.rmspl.todo;

public class Todo {
    public int id;
   public String task;

   public int start_time;
   public int end_time;

    public Todo(int id, String task ,int start_time,int end_time) {
        this.id = id;
        this.task = task;
        this.start_time=start_time;
        this.end_time=end_time;
    }
}
