package tyre.example.dem.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tyre.example.dem.entities.Project;
import tyre.example.dem.services.ProjectService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping
    public ResponseEntity<?> getProjects(){
        List<Project> projects= projectService.getProjects();
        if(projects.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return ResponseEntity.ok(projects);
    }
    @GetMapping(value="/projects/{id}")
    public ResponseEntity<?> getProject(@PathVariable("id") Long id){
        Project p=projectService.getProject(id);
        if(p==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(p);
    }
    @PostMapping(value="/projects/add")
    public ResponseEntity<?> addProject(@RequestBody Project project) {
        Project p = projectService.addProject(project);
        return new ResponseEntity<>(p, HttpStatus.CREATED);
    }
    @PutMapping(value="/projects/update/{id}")
    public ResponseEntity<?> updateProject(@PathVariable("id") Long id,@RequestBody Project project){
        Project p=projectService.updateProject(id, project);
        if(p==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(p);
    }
    @DeleteMapping(value="/projects/delete/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable("id") Long id){
        boolean result=projectService.deleteProject(id);
        if(result){
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
