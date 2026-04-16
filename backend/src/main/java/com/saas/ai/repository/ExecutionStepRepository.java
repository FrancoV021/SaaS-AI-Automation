package com.saas.ai.repository;

import com.saas.ai.entity.ExecutionStep;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExecutionStepRepository extends JpaRepository<ExecutionStep, Long> {
    List<ExecutionStep> findByTaskIdOrderByStepNumberAsc(Long taskId);
}
