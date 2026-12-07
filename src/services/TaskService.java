
package services;

import java.util.ArrayList;

import models.Task;
import models.TheStatus;
import models.ThePriority;


public class TaskService {

    private final ArrayList<Task> Tasks;

    public TaskService() {
        Tasks = new ArrayList<>();
    }

    public Task CreateTask(String id, String title, String description,TheStatus status, ThePriority priority, int progress,String projectId, String teamId) {

        Task task = new Task();

        task.setId(id);
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(status);
        task.setPriority(priority);
        task.setProgress(progress);
        task.setProjectId(projectId);
        task.setTeamId(teamId);

        Tasks.add(task);

        return task;
    }

    public Task DeleteTask(String id) {

        if (id == null) {
            return null;
        }

        for (int index = 0; index < Tasks.size(); index++) {

            if (id.equals(Tasks.get(index).getId())) {
                return Tasks.remove(index);
            }
        }

        return null;
    }
    
     public boolean SearchTaskById(String id) {

        if (id == null) {
            return false;
        }

        for (int i = 0; i < Tasks.size(); i++) {

            if (id.equals(Tasks.get(i).getId())) {
                return true;
            }
        }

        return false;
    }

 public boolean UpdateTaskStatus(String taskId, String teamId, TheStatus status) {

        if (taskId == null || teamId == null || status == null) {
            return false;
        }

        for (int index = 0; index < Tasks.size(); index++) {

            if (taskId.equals(Tasks.get(index).getId())
                    && teamId.equals(Tasks.get(index).getTeamId())) {

                Tasks.get(index).setStatus(status);

                return true;
            }
        }
                return false;

 }
 
    public void AssignTaskToTeam(String taskId, String teamId) {

        if (taskId == null || teamId == null) {
            return;
        }

        for (int index = 0; index < Tasks.size(); index++) {

            if (taskId.equals(Tasks.get(index).getId())) {

                Tasks.get(index).setTeamId(teamId);
               
                return;
            }
        }

        
    }
public void ViewTasks(String teamId) {

    if (Tasks.isEmpty()) {
        System.out.println("No tasks assigned.");
        return;
    }

    for (Task task : Tasks) {

        if (task.getTeamId() != null &&  task.getTeamId().equals(teamId)) {

            System.out.println("Task ID: " + task.getId());
            System.out.println("Title: " + task.getTitle());
            System.out.println("Description: " + task.getDescription());
            System.out.println("Status: " + task.getStatus());
            System.out.println("Priority: " + task.getPriority());
            System.out.println("Progress: " + task.getProgress() + "%");
            System.out.println("------------------------");
        }
    }
}



public void ViewTasks(String projectId, int a) {

    if (Tasks.isEmpty()) {  System.out.println("No tasks assigned.");
        return;
    }

    for (Task task : Tasks) {

        if (task.getProjectId() != null && task.getProjectId().equals(projectId)) {

            System.out.println("Task ID: " + task.getId());
            System.out.println("Title: " + task.getTitle());
            System.out.println("Description: " + task.getDescription());
            System.out.println("Status: " + task.getStatus());
            System.out.println("Priority: " + task.getPriority());
            System.out.println("Progress: " + task.getProgress() + "%");
            System.out.println("------------------------");
        }
    }
}
    public void ShowMostLoadTeam(String projectId) {

        if (Tasks.isEmpty()) {
            
            return;
        }

        String mostLoadTeam = null;
        int maxTasks = 0;

        for (int i = 0; i < Tasks.size(); i++) {
            if (projectId != null && !projectId.equals(Tasks.get(i).getProjectId())) {
                continue;
            }
            String teamId = Tasks.get(i).getTeamId();
            int count = 0;

            for (int j = 0; j < Tasks.size(); j++) {

                if (teamId != null &&  teamId.equals(Tasks.get(j).getTeamId())) {

                    count++;
                }
            }

            if (count > maxTasks) {
                maxTasks = count;
                mostLoadTeam = teamId;
            }
        }

      if (mostLoadTeam != null) {
    System.out.println("Most Loaded Team: " + mostLoadTeam);
    System.out.println("Number of Tasks: " + maxTasks);
}
    }
public int CountTasksByStatus(TheStatus status , String projectId) {

        if (status == null) {
            return 0;
        }

        int count = 0;

        for (int index = 0; index < Tasks.size(); index++) {

            if (status.equals(Tasks.get(index).getStatus()) && projectId.equals(Tasks.get(index).getProjectId())) {
                count++;
            }
        }

        return count;
    }

    public void ViewTasksByStatus(TheStatus status , String projectId) {

        if (status == null) {
            return;
        }

        for (int index = 0; index < Tasks.size(); index++) {

            if (status.equals(Tasks.get(index).getStatus()) && projectId.equals(Tasks.get(index).getProjectId())) {
                System.out.println("Task ID: " + Tasks.get(index).getId());
                System.out.println("Title: " + Tasks.get(index).getTitle());
                System.out.println("Description: " + Tasks.get(index).getDescription());
                System.out.println("Priority: " + Tasks.get(index).getPriority());
                System.out.println("Progress: " + Tasks.get(index).getProgress());
                System.out.println("Project ID: " + Tasks.get(index).getProjectId());
                System.out.println("Team ID: " + Tasks.get(index).getTeamId());
                System.out.println("---------------------------");
            }
        }
    }


    public int CountTasks(String projectId) {

        if (projectId == null) {
            return 0;
        }

        int count = 0;

        for (int index = 0; index < Tasks.size(); index++) {

            if (projectId.equals(Tasks.get(index).getProjectId())) {
                count++;
            }
        }

        return count;
    }


    public void ViewDoneProjects(String projectId) {

        if (projectId == null) {
            return;
        }

        boolean Check = true;

        for (int index = 0; index < Tasks.size(); index++) {

            if (projectId.equals(Tasks.get(index).getProjectId())) {

                if (!TheStatus.DONE.equals(Tasks.get(index).getStatus())) {
                    Check = false;
                    break;
                }
            }
        }

        if (Check) {
            System.out.println("All tasks in project " + projectId + " are completed.");
        } else {
            System.out.println("Not all tasks in project " + projectId + " are completed.");
        }
    }
}
