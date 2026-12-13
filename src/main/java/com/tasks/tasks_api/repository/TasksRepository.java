package com.tasks.tasks_api.repository;
import com.tasks.tasks_api.model.Tasks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TasksRepository extends JpaRepository<Tasks, Long> {
}
