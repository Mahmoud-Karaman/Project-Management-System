package Models;
import java.util.ArrayList;
import Services.UserService;

public abstract class UserModel {

    private ArrayList<UserModel> usersList = new ArrayList<UserModel>();
    private String Name;
    private String UserName;
    private String Email;
    private String Password;
    private String Id;
    
    public UserModel(){
    }
    
    public UserModel(String name, String username, String email, String password, String id) {
        this.Name = name;
        this.UserName = username;
        this.Email = email;
        this.Password = password;
        this.Id = id;
    }

    public void copy(UserService userService) {
        usersList = userService.getArraylist();
    }

    public String getName() {
        return Name;
    }

    public String getUsername() {
        return UserName;
    }

    public String getEmail() {
        return Email;
    }

    public String getPassword() {
        return Password;
    }

    public String getId() {
        return Id;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public void setUsername(String username) {
        for(UserModel user : usersList) {
            if(user.getUsername().equals(username)) {
                System.out.println(" Please choose a different username because Username already exists.");
                return;
            }
        }
        this.UserName = username;
    }

    public void setEmail(String email) {
        this.Email = email;
    }

    public void setPassword(String password) {
        this.Password = password;
    }

    public void setId(String id) {
        for(UserModel user : usersList) {
            if(user.getId().equals(id)) {
                System.out.println(" Please choose a different ID because ID already exists..");
                return;
            }
        }
        this.Id = id;
    }
    
    public abstract void ShowMenu(); 
    }