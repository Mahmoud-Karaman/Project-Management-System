package models;

import services.TaskService;

public class Task {
    private TaskService taskService;
    private String Id;
    private String Title;
    private String Description;
    private TheStatus Status;
    private ThePriority Priority;
    private int Progress;
    private String ProjectId;
    private String TeamId;

    public Task() {
    }

    public Task(TaskService taskService) {
        this.taskService = taskService;
    }

    public Task(TaskService taskService, String id, String title, String description, TheStatus status, ThePriority priority, int progress, String projectId, String teamId) {
        this.taskService = taskService;
        setId(id);
        this.Title = title;
        this.Description = description;
        this.Status = status;
        this.Priority = priority;
        this.Progress = progress;
        this.ProjectId = projectId;
        this.TeamId = teamId;
    }

    public String getId() {
        return Id;
    }

    public String getTitle() {
        return Title;
    }

    public String getDescription() {
        return Description;
    }

    public TheStatus getStatus() {
        return Status;
    }

    public ThePriority getPriority() {
        return Priority;
    }

    public int getProgress() {
        return Progress;
    }

    public String getProjectId() {
        return ProjectId;
    }

    public String getTeamId() {
        return TeamId;
    }

    public void setId(String id) { 
            if(taskService != null && taskService.SearchTaskById(id) ) 
                System.out.println(" ID already exists.");
            else
        this.Id = id;
    }

    public void setTitle(String title) {
        this.Title = title;
    }

    public void setDescription(String description) {
        this.Description = description;
    }

    public void setStatus(TheStatus status) {
        this.Status = status;
    }

    public void setPriority(ThePriority priority) {
        this.Priority = priority;
    }

    public void setProgress(int progress) {
        this.Progress = progress;
    }

    public void setProjectId(String projectId) {
        this.ProjectId = projectId;
    }

    public void setTeamId(String teamId) {
        this.TeamId = teamId;
    }



}
