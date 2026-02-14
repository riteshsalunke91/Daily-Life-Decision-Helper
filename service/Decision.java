package service;

import model.Priority;
import model.Task;
import model.TaskStatus;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Decision {

    public Optional<Task> suggestNextTask(List<Task> tasks) {

        return tasks.stream()
                .filter(t -> t.getStatus() == TaskStatus.PENDING)
                .sorted(
                        Comparator
                                .comparing(Task::getPriority)
                                .thenComparing(Task::getCreatedDate)
                )
                .findFirst();
    }
}
