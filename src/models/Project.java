package models;

import services.ProjectService;
public class Project {
    private ProjectService projectService;
    private String id;
    private String name;
    private String description;
    private String deadLine;
    private String managerId;

    public Project() {
    }

    public Project(ProjectService projectService) {
        this.projectService = projectService;
    }
    public Project(ProjectService projectService, String id, String name, String description, String deadLine, String managerId) {
        this.projectService = projectService;
        setId(id);
        this.name = name;
        this.description = description;
        this.deadLine = deadLine;
        this.managerId = managerId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if(projectService != null && projectService.SearchProjectById(id)) 
            System.out.println(" ID already exists.");
         else 
            this.id = id;
        
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDeadLine() {
        return deadLine;
    }

    public void setDeadLine(String deadLine) {
        this.deadLine = deadLine;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }
}
