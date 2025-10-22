package com.example.DailyBite.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import com.example.DailyBite.Model.Status;
import com.example.DailyBite.Model.Task;
import com.example.DailyBite.Model.TaskPriority;
import com.example.DailyBite.Repositary.TaskRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import static com.example.DailyBite.Model.Status.DONE;

@Service
public class TaskService {

    @Autowired
    TaskRepository taskRepository;

    public String createTask(Task task){
        taskRepository.save(task);
        return "Created the Task Successfully";
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }

    public Task getTaskById(int id){
        return taskRepository.findById(id).orElse(null);
    }

    public String updateTask(int id, Task task){
        if(taskRepository.existsById(id)){
            taskRepository.save(task);
            return "Updated the Task Successfully";
        }
        return "Task Not Found";
    }

    public String deleteTask(int id) {
        taskRepository.deleteById(id);
        return "Deleted Successfully";
    }

    public List<Task> getStatus(Status status) {
        return taskRepository.findByStatus(status);
    }

    public List<Task> getPriority(TaskPriority priority) {
        return taskRepository.findByPriority(priority);
    }

    public List<Task> searchTask(String keyword) {
        return taskRepository.findByTitleIgnoreCase(keyword);
    }

    public List<Task> sortField(String field) {
        return taskRepository.findAll(Sort.by(field));
    }

    // ✅ Safe completedTask method
    public String completedTask(int id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task Not Found"));

        // Set status DONE
        task.setStatus(DONE);

        // Set updatedAt explicitly
        task.setUpdatedAt(LocalDateTime.now());

        // Ensure all non-nullable fields are valid
        if (task.getTitle() == null || task.getTitle().isBlank()) {
            task.setTitle("No Title");
        }
        if (task.getDescription() == null || task.getDescription().isBlank()) {
            task.setDescription("No Description");
        }
        if (task.getPriority() == null) {
            task.setPriority(TaskPriority.LOW);
        }
        if (task.getDueDate() == null) {
            task.setDueDate(LocalDate.now());
        }

        // Save the task safely
        taskRepository.save(task);

        return "Task marked as DONE successfully";
    }

    public List<Task> dueDate(LocalDate dueDate) {
        return taskRepository.findByDueDate(dueDate);
    }
}
