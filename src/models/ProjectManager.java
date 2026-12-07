package models;

import services.ProjectService;
import services.TaskService;

public class ProjectManager extends UserModel {

    private TaskService taskService;
    private ProjectService projectService;

    public ProjectManager() {
    }

    public ProjectManager(TaskService taskService, ProjectService projectService) {
        this.taskService = taskService;
        this.projectService = projectService;
    }

    public ProjectManager(String name, String username, String email, String password, String id,
                          TaskService taskService, ProjectService projectService) {
        super(name, username, email, password, id);
        this.taskService = taskService;
        this.projectService = projectService;
    }

    @Override
    public void ShowMenu() {
        System.out.println("Project Manager Menu:");
        System.out.println("1. Create Project");
        System.out.println("2. Delete Project");
        System.out.println("3. Search Project By ID");
        System.out.println("4. Show Done Projects");
        System.out.println("5. Create Task");
        System.out.println("6. Delete Task");
        System.out.println("7. Assign Task To Team");
        System.out.println("8. View Tasks By Status");
        System.out.println("9. Count Tasks By Status");
        System.out.println("10. Count Tasks");
        System.out.println("11. Show Most Loaded Team");
        System.out.println("12. Exit");
    }

 

    public void CreateProject(String id, String name, String description, String deadLine) {
        projectService.CreateProject(name, id, description, deadLine, getId());
    }

    public Project DeleteProject(String projectId) {
        return projectService.DeleteProject(projectId);
    }

    public boolean SearchProjectById(String projectId) {
        return projectService.SearchProjectById(projectId);
    }

    public void ShowDoneProjects() {
        taskService.ViewDoneProjects(getId());
    }

    public void ViewTasks() {
        taskService.ViewTasks(getId(),0);
    }

    public Task CreateTask(String id, String title, String description, TheStatus status,
                           ThePriority priority, int progress, String projectId, String teamId) {
        return taskService.CreateTask(id, title, description, status, priority, progress, projectId, teamId);
    }

    public Task DeleteTask(String taskId) {
        return taskService.DeleteTask(taskId);
    }

    public void AssignTaskToTeam(String taskId, String teamId) {
        taskService.AssignTaskToTeam(taskId, teamId);
    }

    public void ViewTasksByStatus(TheStatus status) {
        taskService.ViewTasksByStatus(status, getId());
    }

    public int CountTasksByStatus(TheStatus status) {
        return taskService.CountTasksByStatus(status, getId());
    }

    public int CountTasks() {
        return taskService.CountTasks(getId());
    }

    public void ShowMostLoadTeam() {
        taskService.ShowMostLoadTeam(getId());
    }
}