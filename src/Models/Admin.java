package Models;
import java.util.ArrayList;
import Services.UserService;
import Services.ProjectService;


public class Admin extends UserModel {
    private UserService userService;
    private ProjectService projectService;
    public Admin() {
        
    }

    public Admin(UserService userService, ProjectService projectService) {
        this.userService = userService;
        this.projectService = projectService;
    }
    @Override
    public void ShowMenu() {
        System.out.println("Admin Menu:");
        System.out.println("2. Add Member");
        System.out.println("3. Add Project");
        System.out.println("4. Delete Project");
        System.out.println("5. Exit");
    }

    public void AddMember(UserModel user){
        userService.AddMember(user);
    }

    public void AddProject(Project project){
        projectService.AddProject(project);
    }

    public Project DeleteProject(int projectId){
        return projectService.DeleteProject(projectId);
    }
}
