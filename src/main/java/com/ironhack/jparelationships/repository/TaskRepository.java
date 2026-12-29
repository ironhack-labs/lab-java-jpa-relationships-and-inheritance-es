package com.ironhack.jparelationships.repository;

import com.ironhack.jparelationships.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}
