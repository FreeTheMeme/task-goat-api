package net.tinlab.task_goat.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import net.tinlab.task_goat.dao.TaskDao;
import net.tinlab.task_goat.entity.Task;


@Service
public class TaskService {

    @Autowired
    private TaskDao taskDAO;

  
    @Transactional
    public List<Task> getTasks() {
        return taskDAO.getTasks();
    }


    @Transactional
    public Task addTask(Task theTask) {
          return taskDAO.addTask(theTask);
    }


    @Transactional 
    public Task getTask(int id) {
        Task task = taskDAO.getTask(id);
        // if (task == null) {
        //     throw new NotFoundExcp("no Task with id of "+ id);
        // }
            return task;
    }


    @Transactional 
    public void deleteTask(int id) {
        // int deletedCount = 
        taskDAO.deleteTask(id);
        // if (deletedCount == 0) {
        //     throw new NotFoundExcp("no Task with id of "+ id);
        // }
    }



}

