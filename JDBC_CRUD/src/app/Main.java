package app;

import dao.UserDAO;
import model.User;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();

        // Add user
        dao.addUser(new User(0, "Alice", "alice@example.com"));

        // View users
        List<User> users = dao.getAllUsers();
        for (User u : users) {
            System.out.println(u.getId() + " " + u.getName() + " " + u.getEmail());
        }

        // Update user
        dao.updateUser(new User(1, "Alice Updated", "alice.new@example.com"));

        // Delete user
        dao.deleteUser(1);
    }
}