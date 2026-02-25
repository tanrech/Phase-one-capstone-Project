package Enrollment;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AuthManager {

    private static final String USER_FILE = "users.txt";

    private static Map<String, String> loadUsers() {
        Map<String, String> users = new HashMap<>();
        File file = new File(USER_FILE);

        if (!file.exists()) return users;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                users.put(data[0], data[1]);
            }
        } catch (IOException ignored) {}

        return users;
    }

    public static boolean signUp(String username, String password) {
        Map<String, String> users = loadUsers();

        if (users.containsKey(username)) return false;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE, true))) {
            writer.write(username + "," + password);
            writer.newLine();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static boolean login(String username, String password) {
        Map<String, String> users = loadUsers();
        return password.equals(users.get(username));
    }
}
