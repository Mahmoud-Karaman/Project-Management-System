import java.util.ArrayList;

public class ProjectService {

    private ArrayList<Project>Projects=new ArrayList<>();
    ProjectService(){};
    public void CreateProject(String Name,String Id,String Description,String Deadline,String ManagerID){};
    public Project DeleteProject(String id){};
    public void searchProjectByid(String ID){};
    public void  ViewTasksPerStatus(TaskStatus status){};
    public void CountTaskPerStatus(TaskStatus status ){};
    public void CountTasks(){};
    public void ViewDoneProjects(){};



    
}