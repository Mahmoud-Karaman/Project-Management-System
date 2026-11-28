package models;

public abstract class UserModel {
    private final String id;
    private final String name;
    private final String password;
    private final String email;

    protected UserModel() {
        this(null, null, null, null);
    }

    protected UserModel(String id, String name, String password, String email) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public abstract void ShowMenu();
}
