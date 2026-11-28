package services;

import java.util.ArrayList;

import models.Project;
import models.TheStatus;

public class ProjectService {
    private final ArrayList<Project>projects;
    public ProjectService(){
        projects=new ArrayList<>();
    }


    public void CreateProject(String name, String id, String description, String deadline, String managerId) {
        AddProject(new Project(id, name, description, deadline, managerId));
    }

    public void AddProject(Project project) {
        if (project != null && project.getId() != null && !project.getId().isEmpty()) {
            projects.add(project);
        }
    }

    public Project DeleteProject(String id) {
        if (id == null) {
            return null;
        }

        for (int index = 0; index < projects.size(); index++) {
            if (id.equals(projects.get(index).getId())) {
                return projects.remove(index);
            }
        }   
        return null;
    }

    public void searchProjectByid(String id) {
        if(id==null){
            System.out.println("ID cannot be null !");
        }
        for (int index = 0; index < projects.size(); index++) {
            if (id.equals(projects.get(index).getId())) {
                System.out.println("Project Found ! project  Name : "+projects.get(index).getName());
            }

    }
    System.out.println("Projedt is not found !");
    }


    public void ViewTasksPerStatus(TheStatus status) {
    }

    public void CountTaskPerStatus(TheStatus status) {
    }

    public void CountTasks() {
    }

    public void ViewDoneProjects() {
    }
}
