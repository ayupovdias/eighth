package tyre.example.dem.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tyre.example.dem.entities.Project;
import tyre.example.dem.entities.Task;
import tyre.example.dem.repositories.ProjectRepository;
import tyre.example.dem.repositories.TaskRepository;
import tyre.example.dem.services.ProjectService;


import java.util.List;

@RequiredArgsConstructor
@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    @Override
    public List<Project> getProjects(){
        return projectRepository.findAll();
    }
    @Override
    public Project getProject(Long id){
        return projectRepository.findById(id).orElse(null);
    }
    @Override
    public Project addProject(Project project){
        return projectRepository.save(project);
    }
    @Override
    public Project updateProject(Long id, Project project){
        Project p=getProject(id);
        if(p!=null){
            if(project.getName()!=null) {
                p.setName(project.getName());
            }
            if(project.getDescription()!=null){
                p.setDescription(project.getDescription());
            }
            return addProject(p);
        }
        return null;
    }
    @Override
    public boolean deleteProject(Long id){
        Project project=getProject(id);
        if(project!=null){
            List<Task> tasks=taskRepository.findByProjectId(id);
            for(Task task: tasks){
                taskRepository.deleteById(task.getId());
            }
            projectRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
