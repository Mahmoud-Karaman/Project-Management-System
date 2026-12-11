import models.Admin;
import models.TheStatus;
import models.ThePriority;
import models.ProjectManager;
import models.TeamMember;
import services.TaskService;
import services.UserService;
import services.ProjectService;

public class main {
public static void main(String[] args) {
        // Create services
        UserService userService = new UserService();
        ProjectService projectService = new ProjectService();
        TaskService taskService = new TaskService(projectService);

        // Create an admin user
    userService.AddMember(new Admin("admin1", "Admin User", "adminuser", "adminpass", "admin@example.com", userService, projectService));

   Admin admin = (Admin) userService.LogIn("admin1", "adminpass");
    //admin.ShowMenu();
    admin.AddMember(new ProjectManager("Project Manager", "projectmanager", "pm@example.com", "pmpass", "pm1", taskService, projectService));
    admin.AddMember(new TeamMember(taskService, "Team1 Member", "teammember1", "tm@example1.com", "tmpass1", "tm1"));
    admin.AddMember(new TeamMember(taskService, "Team2 Member", "teammember2", "tm@example2.com", "tmpass2", "tm2"));
    admin.AddMember(new TeamMember(taskService, "Team3 Member", "teammember3", "tm@example3.com", "tmpass3", "tm3"));
    
    ProjectManager pm = (ProjectManager) userService.LogIn("pm1", "pmpass");
    TeamMember tm1 = (TeamMember) userService.LogIn("tm1", "tmpass1");
    TeamMember tm2 = (TeamMember) userService.LogIn("tm2", "tmpass2");
    TeamMember tm3 = (TeamMember) userService.LogIn("tm3", "tmpass3");


    pm.AddProject("proj1", "Project 1", "Description of Project 1", "2024-12-31");
    pm.AddProject("proj2", "Project 2", "Description of Project 2", "2024-11-30");
  
    pm.CreateTask("task1", "Task 1 for Project 1", "Description of Task 1", TheStatus.TODO, ThePriority.HIGH, 0, "proj1", "");
    pm.CreateTask("task2", "Task 2 for Project 1", "Description of Task 2", TheStatus.TODO, ThePriority.MEDIUM, 0, "proj1", "");
    pm.CreateTask("task3", "Task 1 for Project 2", "Description of Task 3", TheStatus.TODO, ThePriority.LOW, 0, "proj2", "");
    pm.CreateTask("task4", "Task 2 for Project 2", "Description of Task 4", TheStatus.TODO, ThePriority.LOW, 0, "proj2", "");
  
    pm.AssignTaskToTeam("task1", "tm1");
    pm.AssignTaskToTeam("task2", "tm1");
    pm.AssignTaskToTeam("task3", "tm2");
    pm.AssignTaskToTeam("task4", "tm2");
  
    tm1.ViewTasks();
  
    tm1.UpdateTaskStatus("task1", TheStatus.IN_PROGRESS,44);
    tm1.UpdateTaskStatus("task2", TheStatus.DONE,88);
    tm2.UpdateTaskStatus("task3", TheStatus.IN_PROGRESS,76);
    tm2.UpdateTaskStatus("task4", TheStatus.DONE,99);
  
    tm1.ViewTasks();
  
    pm.ViewTasksByStatus(TheStatus.DONE, "proj1");
  
    pm.ShowMostLoadTeam("proj1");
  
    System.out.println("Count of tasks in Project 1: " + pm.CountTasks("proj1"));
  
    tm1.UpdateTaskStatus("task1", TheStatus.DONE, 0);
  
    pm.ShowDoneProjects();

    pm.CreateTask("task5", "Task 5 for Project 1", "Description of Task 5", TheStatus.TODO, ThePriority.HIGH, 0, "proj1", "");
    pm.CreateTask("task6", "Task 6 for Project 1", "Description of Task 6", TheStatus.TODO, ThePriority.HIGH, 0, "proj1", "");
    pm.CreateTask("task7", "Task 7 for Project 1", "Description of Task 7", TheStatus.TODO, ThePriority.HIGH, 0, "proj1", "");

    pm.AssignTaskToTeam("task5", "tm3");
    pm.AssignTaskToTeam("task6", "tm3");
    pm.AssignTaskToTeam("task7", "tm3");
    pm.ShowMostLoadTeam("proj1");
}
}