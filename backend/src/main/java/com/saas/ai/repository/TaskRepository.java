package com.saas.ai.repository;

import com.saas.ai.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByAgentId(Long agentId);
    
    @Query("SELECT t FROM Task t LEFT JOIN FETCH t.agent WHERE t.id = :id")
    Optional<Task> findByIdWithAgent(@Param("id") Long id);
}
