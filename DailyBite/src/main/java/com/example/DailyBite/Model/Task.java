package com.example.DailyBite.Model;
import jakarta.persistence.*;
import lombok.Data;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@Entity
public class Task {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private int id;

  @NotBlank(message = "Need to Enter Title")
  private String title;

  @NotNull(message = "Priority is required")
  @Enumerated(EnumType.STRING)
  private TaskPriority priority;

  @NotNull(message = "status is required")
  @Enumerated(EnumType.STRING)
  private Status status;

  @NotBlank(message = "Need to Enter Description")
  private String description;

  private String level;

  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  @NotNull(message = "Due date is required")
  @FutureOrPresent(message = "Due date is entered today or future")
  private LocalDate dueDate;

  // Called before saving a new task
  @PrePersist
  public void createOn() {
    this.createdAt = LocalDateTime.now();
  }

  // Called before updating an existing task
  @PreUpdate
  public void updateOn() {
    if (this.status == Status.DONE && this.updatedAt == null) {
      this.updatedAt = LocalDateTime.now();
    }
  }


}




