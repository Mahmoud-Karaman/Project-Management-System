package models;

import services.ProjectService;
import services.UserService;

public class Admin extends UserModel {
    private final UserService userService;
    private final ProjectService projectService;

    public Admin() {
        this(new UserService(), new ProjectService());
    }

    public Admin(UserService userService, ProjectService projectService) {
        this(null, null, null, null,null, userService, projectService);
    }

    public Admin(String id, String name,String username, String password, String email,
                 UserService userService, ProjectService projectService) {
        super(name, username, email, password, id);
        this.userService = userService;
        this.projectService = projectService;
    }

    @Override
    public void ShowMenu() {
        System.out.println("Admin Menu:");
        System.out.println("1. Add Member");
        System.out.println("2. Add Project");
        System.out.println("3. Delete Project");
        System.out.println("4. Exit");
    }

    public void AddMember(UserModel user) {
        userService.AddMember(user);
    }

    public void AddProject(Project project) {
        projectService.AddProject(project);
    }

    public Project DeleteProject(String projectId) {
        return projectService.DeleteProject(projectId);
    }

    public Project DeleteProject(int projectId) {
        return DeleteProject(Integer.toString(projectId));
    }
}
