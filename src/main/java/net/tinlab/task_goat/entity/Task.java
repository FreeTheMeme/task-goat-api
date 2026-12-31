package net.tinlab.task_goat.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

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
    
    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    private Team team;
    
    public Task() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Task(String name, String description, int grassBlades) {
        this.name = name;
        this.description = description;
        this.grassBlades = grassBlades;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public Task(String name, String description, int grassBlades, boolean isDone) {
        this.name = name;
        this.description = description;
        this.grassBlades = grassBlades;
        this.isDone = isDone;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public int getGrassBlades() { return grassBlades; }
    public void setGrassBlades(int grassBlades) { this.grassBlades = grassBlades; }
    
    public boolean getIsDone() { return isDone; }
    public void setIsDone(boolean isDone) { this.isDone = isDone; }
    
    public RecurrenceType getRecurrenceType() { return recurrenceType; }
    public void setRecurrenceType(RecurrenceType recurrenceType) { this.recurrenceType = recurrenceType; }
    
    public LocalDateTime getNextOccurrence() { return nextOccurrence; }
    public void setNextOccurrence(LocalDateTime nextOccurrence) { this.nextOccurrence = nextOccurrence; }
    
    public String getRecurrencePattern() { return recurrencePattern; }
    public void setRecurrencePattern(String recurrencePattern) { this.recurrencePattern = recurrencePattern; }
    
    public LocalDateTime getDueDate() { return dueDate; }
    public void setDueDate(LocalDateTime dueDate) { this.dueDate = dueDate; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public Team getTeam() { return team; }
    public void setTeam(Team team) { this.team = team; }
    
    @PrePersist
    protected void initialize() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.updatedAt == null) {
            this.updatedAt = LocalDateTime.now();
        }
    }
}
