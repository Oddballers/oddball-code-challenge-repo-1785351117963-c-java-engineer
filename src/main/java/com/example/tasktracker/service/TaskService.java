package com.example.tasktracker.service;

import com.example.tasktracker.model.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final ConcurrentHashMap<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Task> getAllTasks() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> getTaskById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Task createTask(String title) {
        Long id = idGenerator.getAndIncrement();
        Task task = new Task(id, title, false);
        tasks.put(id, task);
        return task;
    }

    public Optional<Task> completeTask(Long id) {
        Task task = tasks.get(id);
        if (task == null) {
            return Optional.empty();
        }
        task.setCompleted(true);
        tasks.put(id, task);
        return Optional.of(task);
    }
}
