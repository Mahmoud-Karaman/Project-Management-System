package services;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import models.Admin;
import models.Project;
import models.ProjectManager;
import models.Task;
import models.TeamMember;
import models.ThePriority;
import models.TheStatus;
import models.UserModel;

public class FileManager {

    private final UserService userService;
    private final ProjectService projectService;
    private final TaskService taskService;

    private final String userFile;
    private final String projectFile;
    private final String taskFile;

    public FileManager(UserService userService, ProjectService projectService, TaskService taskService) {
        this(userService, projectService, taskService, "data");
    }

    public FileManager(UserService userService, ProjectService projectService, TaskService taskService, String folder) {
        this.userService = userService;
        this.projectService = projectService;
        this.taskService = taskService;

        new File(folder).mkdirs();

        this.userFile = folder + "/users.txt";
        this.projectFile = folder + "/projects.txt";
        this.taskFile = folder + "/tasks.txt";
    }

    public void SaveAll() {
        SaveUsers();
        SaveProjects();
        SaveTasks();
    }

    public void LoadAll() {
        LoadUsers();
        LoadProjects();
        LoadTasks();
    }

    public void Reset() {
        writeLines(userFile, new ArrayList<>());
        writeLines(projectFile, new ArrayList<>());
        writeLines(taskFile, new ArrayList<>());
    }

    public void SaveUsers() {
        ArrayList<String> lines = new ArrayList<>();

        for (UserModel user : userService.getUsers()) {
            lines.add(String.join("|", roleOf(user), clean(user.getId()), clean(user.getName()),
                    clean(user.getUserName()), clean(user.getEmail()), clean(user.getPassword())));
        }

        writeLines(userFile, lines);
    }

    public void LoadUsers() {
        for (String[] row : readRows(userFile)) {
            if (row.length != 6) {
                System.out.println("Skipped a bad line in " + userFile);
                continue;
            }

            UserModel user;

            if (row[0].equals("ADMIN")) {
                user = new Admin(userService, projectService);
            } else if (row[0].equals("MANAGER")) {
                user = new ProjectManager(taskService, projectService);
            } else {
                user = new TeamMember(taskService);
            }

            user.setId(blankToNull(row[1]));
            user.setName(blankToNull(row[2]));
            user.setUserName(blankToNull(row[3]));
            user.setEmail(blankToNull(row[4]));
            user.setPassword(blankToNull(row[5]));

            userService.AddMember(user);
        }
    }

    public void SaveProjects() {
        ArrayList<String> lines = new ArrayList<>();

        for (Project project : projectService.getProjects()) {
            lines.add(String.join("|", clean(project.getId()), clean(project.getName()),
                    clean(project.getDescription()), clean(project.getDeadLine()), clean(project.getManagerId())));
        }

        writeLines(projectFile, lines);
    }

    public void LoadProjects() {
        for (String[] row : readRows(projectFile)) {
            if (row.length != 5) {
                System.out.println("Skipped a bad line in " + projectFile);
                continue;
            }

            Project project = new Project(projectService);
            project.setId(blankToNull(row[0]));
            project.setName(blankToNull(row[1]));
            project.setDescription(blankToNull(row[2]));
            project.setDeadLine(blankToNull(row[3]));
            project.setManagerId(blankToNull(row[4]));

            projectService.AddProject(project);
        }
    }

    public void SaveTasks() {
        ArrayList<String> lines = new ArrayList<>();

        for (Task task : taskService.getTasks()) {
            lines.add(String.join("|", clean(task.getId()), clean(task.getTitle()), clean(task.getDescription()),
                    nameOf(task.getStatus()), nameOf(task.getPriority()), String.valueOf(task.getProgress()),
                    clean(task.getProjectId()), clean(task.getTeamId())));
        }

        writeLines(taskFile, lines);
    }

    public void LoadTasks() {
        for (String[] row : readRows(taskFile)) {
            if (row.length != 8) {
                System.out.println("Skipped a bad line in " + taskFile);
                continue;
            }

            try {
                TheStatus status = row[3].isEmpty() ? null : TheStatus.valueOf(row[3]);
                ThePriority priority = row[4].isEmpty() ? null : ThePriority.valueOf(row[4]);
                int progress = Integer.parseInt(row[5]);

                taskService.CreateTask(blankToNull(row[0]), blankToNull(row[1]), blankToNull(row[2]),
                        status, priority, progress, blankToNull(row[6]), blankToNull(row[7]));
            } catch (IllegalArgumentException e) {
                System.out.println("Skipped a bad line in " + taskFile);
            }
        }
    }

    private String roleOf(UserModel user) {
        if (user instanceof Admin) {
            return "ADMIN";
        }

        if (user instanceof ProjectManager) {
            return "MANAGER";
        }

        return "MEMBER";
    }

    private String nameOf(Enum<?> value) {
        return value == null ? "" : value.name();
    }

    private String clean(String text) {
        if (text == null) {
            return "";
        }

        // The file uses "|" and new lines as separators, so they cannot be part of the text.
        return text.replace("|", "/").replace("\r", " ").replace("\n", " ");
    }

    private String blankToNull(String text) {
        return text.isEmpty() ? null : text;
    }

    private void writeLines(String fileName, ArrayList<String> lines) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (String line : lines) {
                writer.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not write " + fileName);
        }
    }

    private ArrayList<String[]> readRows(String fileName) {
        ArrayList<String[]> rows = new ArrayList<>();

        if (!new File(fileName).exists()) {
            return rows;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    // -1 keeps empty fields at the end of the line (for example a task without a team)
                    rows.add(line.split("\\|", -1));
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read " + fileName);
        }

        return rows;
    }
}
