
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

    public void UpdateTaskStatus(String id, TheStatus status) {

        if (id == null || status == null) {
            return;
        }

        for (int index = 0; index < Tasks.size(); index++) {

            if (id.equals(Tasks.get(index).getId())) {

                Tasks.get(index).setStatus(status);
                
                return;
            }
        }

        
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

    public void ShowMostLoadTeam() {

        if (Tasks.isEmpty()) {
            
            return;
        }

        String mostLoadTeam = null;
        int maxTasks = 0;

        for (int i = 0; i < Tasks.size(); i++) {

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

}
