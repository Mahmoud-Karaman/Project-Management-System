package models;

import services.TaskService;

public class TeamMember extends UserModel {

    private TaskService taskService;

    public TeamMember() {
    }

    public TeamMember(TaskService taskService) {
        this.taskService = taskService;
    }

    public TeamMember(TaskService taskService, String name, String username, String email, String password, String id) {
        super(name, username, email, password, id);
        this.taskService = taskService;
    }

    @Override
    public void ShowMenu() {
        System.out.println("Team Member Menu:");
        System.out.println("1. View Tasks");
        System.out.println("2. Update Task Status");
        System.out.println("3. Exit");
    }

    public void ViewTasks() {
        taskService.ViewTasksAssignedToTeam(getId());
    }

    public void UpdateTaskStatus(String taskId, TheStatus newStatus , int progress) {
            taskService.UpdateTaskStatus(taskId,getId(), newStatus, progress);
    }


}
