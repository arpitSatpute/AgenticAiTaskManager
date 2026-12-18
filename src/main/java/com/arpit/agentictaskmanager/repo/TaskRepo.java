package com.arpit.agentictaskmanager.repo;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.arpit.agentictaskmanager.model.Task;

@Repository
public interface TaskRepo extends JpaRepository<Task, Long> {

    
}