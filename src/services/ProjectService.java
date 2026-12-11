package services;

import java.util.ArrayList;

import models.Project;

public class ProjectService {
    private final ArrayList<Project>projects;
    private TaskService taskService;
    public ProjectService(){
        projects=new ArrayList<>();
    }
    public ProjectService(TaskService taskService,String id, String name, String description, String deadLine, String managerId){
        this.taskService=taskService;
        projects=new ArrayList<>();
    }
    public ArrayList<Project> getProjects() {
        return projects;
    }
    public void CreateProject(String name, String id, String description, String deadline, String managerId) {
        AddProject(new Project(this,id,name,description,deadline,managerId));
    }

    public void AddProject(Project project) {
        if (project != null && project.getId() != null && !project.getId().isEmpty()&& !SearchProjectById(project.getId())) {
            projects.add(project);
        }
    }

    public Project DeleteProject(String id) {
        if (id == null) {
            return null;
        }

        for (int index = 0; index < projects.size(); index++) {
            if (id.equals(projects.get(index).getId())) {
                taskService.DeleteTasksByProjectId(id); // Delete tasks associated with the project
                return projects.remove(index);
            }
        }   
        return null;
    }

    public boolean SearchProjectById(String id) {
        if(id==null){
            return false;
        }
        for (int index = 0; index < projects.size(); index++) {
            if (id.equals(projects.get(index).getId())) {
                return true;
            }

    }
    return false;
    
}


}
