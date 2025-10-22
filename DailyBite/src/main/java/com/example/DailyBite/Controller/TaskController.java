package com.example.DailyBite.Controller;

import com.example.DailyBite.Model.Status;
import com.example.DailyBite.Model.Task;
import com.example.DailyBite.Model.TaskPriority;
import com.example.DailyBite.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "*")  // Allow requests from all origins (or restrict to localhost:5500)
@RestController
@RequestMapping("/api/task")
public class TaskController {

    @Autowired
    TaskService taskService;

    // Create Task
    @PostMapping("/")
    public ResponseEntity<String> createTask(@RequestBody Task task){
        return ResponseEntity.ok(taskService.createTask(task));
    }

    // Get all Tasks
    @GetMapping("/")
    public ResponseEntity<List<Task>> getAllTasks(){
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    // Get Task by ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable int id){
        Task task = taskService.getTaskById(id);
        if(task == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(task);
    }

    // Update Task
    @PutMapping("/{id}")
    public ResponseEntity<String> updateTask(@PathVariable int id, @RequestBody Task task){
        task.setId(id);
        return ResponseEntity.ok(taskService.updateTask(id, task));
    }

    // Delete Task
    @DeleteMapping("/id/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable int id){
        return ResponseEntity.ok(taskService.deleteTask(id));
    }

    // Get Tasks by Status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Task>> getTasksByStatus(@PathVariable Status status){
        return ResponseEntity.ok(taskService.getStatus(status));
    }

    // Get Tasks by Priority
    @GetMapping("/priority/{priority}")
    public ResponseEntity<List<Task>> getTasksByPriority(@PathVariable TaskPriority priority){
        return ResponseEntity.ok(taskService.getPriority(priority));
    }

    // Search Tasks by Title
    @GetMapping("/search")
    public ResponseEntity<List<Task>> searchTask(@RequestParam String keyword){
        return ResponseEntity.ok(taskService.searchTask(keyword));
    }

    // Sort Tasks by Field
    @GetMapping("/sort")
    public ResponseEntity<List<Task>> sortTasks(@RequestParam String field){
        return ResponseEntity.ok(taskService.sortField(field));
    }

    // Mark Task as Completed
    @PostMapping("/completed/{id}")
    public ResponseEntity<String> markTaskAsDone(@PathVariable int id){
        try {
            return ResponseEntity.ok(taskService.completedTask(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Get Tasks by Due Date
    @GetMapping("/date/{dueDate}")
    public ResponseEntity<List<Task>> getTasksByDueDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dueDate){
        return ResponseEntity.ok(taskService.dueDate(dueDate));
    }


}
