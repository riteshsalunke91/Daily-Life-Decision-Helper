package service;

import model.Task;
import model.TaskStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TaskService {

    private final List<Task> tasks = new ArrayList<>();

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public void completeTask(int id) {
        Optional<Task> task =
                tasks.stream()
                     .filter(t -> t.getId() == id)
                     .findFirst();

        task.ifPresent(t -> {
            if (t.getStatus() == TaskStatus.PENDING) {
                t.markCompleted();
            }
        });
    }
}
