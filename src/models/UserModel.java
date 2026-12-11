package models;

public abstract class UserModel {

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
        this.UserName = username;
    }

    public void setEmail(String email) {
        this.Email = email;
    }

    public void setPassword(String password) {
        this.Password = password;
    }

    public void setId(String id) {
        this.Id = id;
    }
    
    public abstract void ShowMenu(); 
    }
