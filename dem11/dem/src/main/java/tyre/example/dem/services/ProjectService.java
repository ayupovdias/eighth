package tyre.example.dem.services;

import tyre.example.dem.entities.Project;

import java.util.List;

public interface ProjectService {
    List<Project> getProjects();
    Project getProject(Long id);
    Project addProject(Project project);
    Project updateProject(Long id, Project project);
    boolean deleteProject(Long id);
}
