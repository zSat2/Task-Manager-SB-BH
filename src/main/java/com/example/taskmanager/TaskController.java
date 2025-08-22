package com.example.taskmanager;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();
    private AtomicLong idCounter = new AtomicLong(1);

    public TaskController() {
        // Add some sample tasks
        tasks.add(new Task(idCounter.getAndIncrement(), "Learn Spring Boot", "Study Spring Boot fundamentals", false));
        tasks.add(new Task(idCounter.getAndIncrement(), "Build REST API", "Create a simple REST API", false));
        tasks.add(new Task(idCounter.getAndIncrement(), "Create Frontend", "Build HTML/CSS/JS frontend", false));
    }

    @GetMapping("/tasks")
    public List<Task> getAllTasks() {
        return tasks;
    }

    @PostMapping("/tasks")
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        task.setId(idCounter.getAndIncrement());
        task.setCompleted(false);
        tasks.add(task);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/tasks/{id}")
    public ResponseEntity<Task> toggleTask(@PathVariable Long id) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setCompleted(!task.isCompleted());
                return ResponseEntity.ok(task);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        tasks.removeIf(task -> task.getId().equals(id));
        return ResponseEntity.ok().build();
    }
}
