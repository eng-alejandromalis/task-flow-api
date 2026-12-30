package app.repository;

import app.entity.TaskEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Salva e consulta os dados no PostgreSQL
@Repository
public interface TaskRepository extends JpaRepository<TaskEntity, Long> {
}
