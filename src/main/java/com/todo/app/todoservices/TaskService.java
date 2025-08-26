package com.todo.app.todoservices;

import com.todo.app.models.task;
import  com.todo.app.
        reposistory.taskRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    private  final  taskRepository taskRepository;

    public TaskService(taskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<task> getAllTask() {
        return  taskRepository.findAll();

    }

    public void postTask(@RequestParam String title) {
        task task = new task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
    }

    public void deleteTask(long id) {
        taskRepository.deleteById(id);
    }

    public void toggleTask(long id) {
        task task = taskRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("id not found"));


        task.setCompleted(!task.getCompleted());

        taskRepository.save(task);

    }
}
