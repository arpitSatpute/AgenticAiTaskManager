package com.arpit.agentictaskmanager.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;

import com.arpit.agentictaskmanager.repo.TaskRepo;
import com.arpit.agentictaskmanager.model.Task;
import com.arpit.agentictaskmanager.dto.TaskDTO;

import java.util.List;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam; ;

@Service
@RequiredArgsConstructor
public class TaskService {
    
    private final TaskRepo taskRepo;
    
    @Tool(description = "Retrieve all task with id, name and description")
    public List<TaskDTO> getAllTask() {
        return taskRepo.findAll()
                .stream()
                .map(this::toDto)
                .toList()        
        ;
    }
    
    @Tool(description = "Retrieve a task with id, name and description")
    public TaskDTO getTask(
        @ToolParam(description = "Task detail including id of the task") Long id
    ) {
        Task task = taskRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task Found with id : " + id));
        
        return toDto(task);
    }
    
    
    
    @Tool(description = "Create a new task with name and description")
    public TaskDTO createTask(
        @ToolParam(description = "Task details including name and description") TaskDTO taskDTO
    ) {
        Task task = new Task();
        task.setName(taskDTO.getName());
        task.setDescription(taskDTO.getDescription());
        
        return save(task);
    }
    
    
    
    @Tool(description = "Update an existing task with name and description")
    public TaskDTO updateTask(
        @ToolParam(description = "Task detail including id of the task") Long id,
        @ToolParam(description = "Task details including name and description") TaskDTO taskDTO
    ) {
        Task task = taskRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No Task Found with id : " + id));
        task.setName(taskDTO.getName());
        task.setDescription(taskDTO.getDescription());
        
        return save(task);
    }
    
    
    
    @Tool(description = "Delete an existing task with name and description")
    public void deleteTask(
        @ToolParam(description = "Task detail includ id of the task") Long id
    ) {
        taskRepo.deleteById(id);
        return;
    }
    
    
    // ---------------- Helper Tasks --------------------- //
        
    public TaskDTO save(Task task) {
        return toDto(taskRepo.save(task));
    }
    
    public TaskDTO toDto(Task task) {
        TaskDTO dto = new TaskDTO();
        dto.setId(task.getId());
        dto.setName(task.getName());
        dto.setDescription(task.getDescription());
        
        return dto;
    }
}
