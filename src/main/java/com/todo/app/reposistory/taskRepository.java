package com.todo.app.reposistory;

import com.todo.app.models.task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface taskRepository extends JpaRepository<task,Long> {
}
