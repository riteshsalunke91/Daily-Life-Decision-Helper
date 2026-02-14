

package model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Task implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String title;
    private String description;
    private Priority priority;
    private TaskStatus status;
    private LocalDateTime createdDate;

    public Task(int id, String title, String description,
                Priority priority, LocalDateTime createdDate) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.createdDate = createdDate;
        this.status = TaskStatus.PENDING;
    }

    public void markCompleted() {
        this.status = TaskStatus.COMPLETED;
    }

    public int getId() { return id; }
    public Priority getPriority() { return priority; }
    public TaskStatus getStatus() { return status; }
    public LocalDateTime getCreatedDate() { return createdDate; }

    @Override
    public String toString() {
        return id + " | " + title + " | " + priority + " | " + status;
    }
}
