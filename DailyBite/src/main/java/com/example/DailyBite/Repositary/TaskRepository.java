package com.example.DailyBite.Repositary;

import com.example.DailyBite.Model.Status;
import com.example.DailyBite.Model.Task;
import com.example.DailyBite.Model.TaskPriority;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task,Integer> {

   List<Task> findByStatus(Status status);

   List<Task> findByPriority(TaskPriority priority);

   List<Task> findByTitleIgnoreCase(String keyword);

   List<Task> findByDueDate(LocalDate dueDate);
}
