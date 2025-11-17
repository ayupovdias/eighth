package tyre.example.dem.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tyre.example.dem.entities.Project;
import tyre.example.dem.entities.Task;
import tyre.example.dem.repositories.ProjectRepository;
import tyre.example.dem.repositories.TaskRepository;
import tyre.example.dem.services.ProjectService;
import tyre.example.dem.services.TaskService;

import java.util.ArrayList;
import java.util.List;
@RequiredArgsConstructor
@Service
public class TaskServiceImpl implements TaskService {
    private final TaskRepository taskRepository;
    private final ProjectService projectService;
    @Override
    public List<Task> getTasks(){
        return taskRepository.findAll();
    }
    @Override
    public Task getTask(Long id){
        return taskRepository.findById(id).orElse(null);
    }
    @Override
    public Task addTask(Long projectId, Task task){
        Project project=projectService.getProject(projectId);
        task.setStatus(0);
        if(project!=null){
            task.setProject(project);
            return taskRepository.save(task);
        }
        return null;
    }
    @Override
    public List<Task> addTasks(Long projectId, List<Task> tasks){
        Project project=projectService.getProject(projectId);
        if(project==null){
            return null;
        }
        List<Task> addedTasks=new ArrayList<>();
        for(Task task:tasks){
            addedTasks.add(addTask(projectId, task));
        }
        return addedTasks;

    }
    @Override
    public Task updateTask(Long id,Long projectId, Task task){
        Task t=getTask(id);
        Project p=projectService.getProject(projectId);
        if(p!=null && t!=null){
            if(task.getTitle()!=null){
                t.setTitle(task.getTitle());
            }
            if(task.getDetails()!=null){
                t.setDetails(task.getDetails());
            }
            if(task.getStatus()!=0){
                if(task.getStatus()<0) {
                    t.setStatus(0);
                }
                else if(task.getStatus()>3){
                    t.setStatus(3);
                }
            }
            t.setProject(p);
            return taskRepository.save(t);
        }
        return null;
    }
    @Override
    public boolean deleteTask(Long id){
        Task task=getTask(id);
        if(task!=null){
            taskRepository.deleteById(id);
            return true;
        }
        return false;
    }
    @Override
    public List<Task> getTaskByProjectId(Long projectId){
        Project p=projectService.getProject(projectId);
        if(p==null){
            return null;
        }
        return taskRepository.findByProjectId(p.getId());
    }
    @Override
    public List<Task> getTasksByProjectId(Long projectId){
        Project p=projectService.getProject(projectId);
        if(p==null){
            return null;
        }
        return taskRepository.findAllByProjectId(p.getId());
    }
}
