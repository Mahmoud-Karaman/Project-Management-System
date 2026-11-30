package models;

import services.UserService;

public abstract class UserModel {

    private UserService userService;
    private String Name;
    private String UserName;
    private String Email;
    private String Password;
    private String Id;
    
    public UserModel(){
    }
    
    public UserModel(UserService userService) {
        this.userService = userService;
    }

    public UserModel(String name, String username, String email, String password, String id) {
        this.Name = name;
        setUserName(username);
        this.Email = email;
        this.Password = password;
        setId(id);
    }


    public String getName() {
        return Name;
    }

    public String getUserName() {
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

    public void setUserName(String username) {
        if(userService != null && userService.SearchUserByUserName(username)) 
            System.out.println(" Username already exists.");
         else
        this.UserName = username;
    }

    public void setEmail(String email) {
        this.Email = email;
    }

    public void setPassword(String password) {
        this.Password = password;
    }

    public void setId(String id) {
        if(userService != null && userService.SearchUserById(id)) 
            System.out.println(" ID already exists.");
         else
        this.Id = id;
    }
    
    public abstract void ShowMenu(); 
    }