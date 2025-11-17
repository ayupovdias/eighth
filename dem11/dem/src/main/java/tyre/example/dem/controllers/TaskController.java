package tyre.example.dem.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tyre.example.dem.entities.Task;
import tyre.example.dem.services.TaskService;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class TaskController {
    private final TaskService taskService;

    @GetMapping(value="/projects/{projectId}/task")
    public ResponseEntity<?> oneTask(@PathVariable("projectId") Long projectId){
         List<Task> t=taskService.getTaskByProjectId(projectId);
         if(t==null){
             return new ResponseEntity<>(HttpStatus.NOT_FOUND);
         }
         if(t.isEmpty()){
             return new ResponseEntity<>(HttpStatus.NO_CONTENT);
         }
         return ResponseEntity.ok(t);
    }
    @GetMapping(value="/projects/{projectId}/tasks")
    public ResponseEntity<?> allTasks(@PathVariable("projectId") Long projectId){
        List<Task> tasks=taskService.getTasksByProjectId(projectId);
        if(tasks==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        else if(tasks.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(tasks);
    }
    @PostMapping(value="/projects/{projectId}/task/add")
    public ResponseEntity<?> addTask(@PathVariable("projectId") Long projectId,
                                     @RequestBody Task task){
        Task t=taskService.addTask(projectId, task);
        if(t==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(t, HttpStatus.CREATED);
    }
    @PostMapping(value="/projects/{projectId}/tasks/add")
    public ResponseEntity<?> addTasks(@PathVariable("projectId") Long projectId,
                                      @RequestBody List<Task> tasks){
        List<Task> listOfTasks=taskService.addTasks(projectId, tasks);

    }
    @DeleteMapping(value="/tasks/delete/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable("id") Long id){
        boolean result=taskService.deleteTask(id);
        if(result){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    @PutMapping(value="/projects/{projectId}/task/update/{id}")
    public ResponseEntity<?> updateTasks(@PathVariable("projectId") Long projectId,
                                         @PathVariable("id") Long id,
                                         @RequestBody Task task){
        Task t=taskService.updateTask(id, projectId, task);
        if(t==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(t);
    }

}
