package net.tinlab.task_goat.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import net.tinlab.task_goat.entity.Task;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

/**
 * TaskDAO
 * Provides the simple crud operations for the database
 */
@Repository
public class TaskDao {
    @PersistenceContext
    private EntityManager entityManager;

    public List<Task> getTasks() {
        return entityManager.createQuery("select task from Task task order by task.id", Task.class)
                .getResultList();
    }

    public Task addTask(Task theTask) {
        return entityManager.merge(theTask);
    }

    public Task getTask(int id) {
        return entityManager.find(Task.class, id);
    }

    public int deleteTask(int id) {
        return entityManager.createQuery("delete from Task task where task.id = :taskId")
                .setParameter("taskId", id)
                .executeUpdate();
    }
}
