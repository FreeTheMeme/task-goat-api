package net.tinlab.task_goat.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {
    // vars
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(length = 255)
    private String description;
    // This will work as a way of gamification
    // The amount of grass blades is how much the task is valued
    // I will add a feature later where you can redeem grass blades
    private int grassBlades;

    // Status tracking
    private boolean isDone;

    // Recurring task config
    private RecurrenceType recurrenceType;
    private LocalDateTime nextOccurrence;
    private String recurrencePattern;

    // Dates
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * Task with default initialization. Automatically sets created/updated timestamps.
     */
    public Task() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Task with name, description, and grassBlades count. Auto-initializes timestamps.
     */
    public Task(String name, String description, int grassBlades) {
        this.name = name;
        this.description = description;
        this.grassBlades = grassBlades;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    /**
     * Task with full parameters including isDone status. Auto-initializes timestamps.
     */
    /**
     * Task with recurrence type and next occurrence configured.
     */
    public Task(String name, String description, int grassBlades, boolean isDone, RecurrenceType type, LocalDateTime nextOccurrence) {
        this.name = name;
        this.description = description;
        this.grassBlades = grassBlades;
        this.isDone = isDone;
        this.recurrenceType = type;
        this.nextOccurrence = nextOccurrence;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getGrassBlades() {
        return grassBlades;
    }

    public void setGrassBlades(int grassBlades) {
        this.grassBlades = grassBlades;
    }

    public boolean getIsDone() {
        return isDone;
    }

    public void setIsDone(boolean isDone) {
        this.isDone = isDone;
    }

    public RecurrenceType getRecurrenceType() {
        return recurrenceType;
    }

    public void setRecurrenceType(RecurrenceType recurrenceType) {
        this.recurrenceType = recurrenceType;
    }

    public LocalDateTime getNextOccurrence() {
        return nextOccurrence;
    }

    public void setNextOccurrence(LocalDateTime nextOccurrence) {
        this.nextOccurrence = nextOccurrence;
    }

    public String getRecurrencePattern() {
        return recurrencePattern;
    }

    public void setRecurrencePattern(String recurrencePattern) {
        this.recurrencePattern = recurrencePattern;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
