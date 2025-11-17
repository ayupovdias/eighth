package tyre.example.dem.services;

import tyre.example.dem.entities.Project;
import tyre.example.dem.entities.Task;

import java.util.List;

public interface TaskService {
    List<Task> getTasks();
    Task getTask(Long id);
    Task addTask(Long projectId,Task task);
    List<Task> addTasks(Long projectId, List<Task> tasks);
    Task updateTask(Long id,Long projectId, Task task);
    boolean deleteTask(Long id);
    List<Task> getTaskByProjectId(Long projectId);
    List<Task> getTasksByProjectId(Long projectId);
}
