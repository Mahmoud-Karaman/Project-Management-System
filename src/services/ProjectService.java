package services;

import java.util.ArrayList;

import models.Project;

public class ProjectService {
    private final ArrayList<Project>projects;
    public ProjectService(){
        projects=new ArrayList<>();
    }


    public void CreateProject(String name, String id, String description, String deadline, String managerId) {
        AddProject(new Project(this,id,name,description,deadline,managerId));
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
