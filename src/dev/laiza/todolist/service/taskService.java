package dev.laiza.todolist.service;
import dev.laiza.todolist.model.Task;

import java.util.ArrayList;
import java.util.List;

public class taskService {

    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String title) {
        tasks.add(new Task(nextId++, title));
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Nenhuma tarefa.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void markAsDone(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
            }
        }
    }
}
