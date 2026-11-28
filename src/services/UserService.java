package services;

import java.util.ArrayList;

import models.UserModel;

public class UserService {
    private final ArrayList<UserModel> users = new ArrayList<>();

    public UserModel LogIn(String id, String password) {
        if (id == null || password == null) {
            return null;
        }

        for (UserModel user : users) {
            if (id.equals(user.getId()) && password.equals(user.getPassword())) {
                return user;
            }
        }
        return null;
    }

    public void AddMember(UserModel user) {
        if (user == null || user.getId() == null || user.getId().isEmpty()) {
            return;
        }

        for (UserModel member : users) {
            if (user.getId().equals(member.getId())) {
                return;
            }
        }

        users.add(user);
    }

    public ArrayList<UserModel> getUsers() {
        return new ArrayList<>(users);
    }
}
