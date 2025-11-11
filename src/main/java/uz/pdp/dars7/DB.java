package uz.pdp.dars7;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class DB {
    private static final Map<String, User> users = new HashMap<>();
    private static final AtomicInteger idCounter = new AtomicInteger(1);

    public static boolean registerUser(User user) {
        if (users.containsKey(user.getUsername())) {
            return false;
        }

        for (User existingUser : users.values()) {
            if (existingUser.getEmail().equals(user.getEmail())) {
                return false;
            }
        }

        user.setId(idCounter.getAndIncrement());
        users.put(user.getUsername(), user);
        return true;
    }

    public static User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public static User findByUsername(String username) {
        return users.get(username);
    }

    public static User findByEmail(String email) {
        for (User user : users.values()) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }

    public static Map<String, User> getAllUsers() {
        return new HashMap<>(users);
    }

    public static boolean deleteUser(String username) {
        if (users.containsKey(username) && !"admin".equals(username)) {
            users.remove(username);
            return true;
        }
        return false;
    }

    public static boolean updateUser(User user) {
        if (users.containsKey(user.getUsername())) {
            users.put(user.getUsername(), user);
            return true;
        }
        return false;
    }

    static {
        // Admin user
        User admin = new User();
        admin.setId(idCounter.getAndIncrement());
        admin.setFirstName("Admin");
        admin.setLastName("Adminov");
        admin.setUsername("admin");
        admin.setEmail("admin@system.uz");
        admin.setPassword("admin123");
        users.put(admin.getUsername(), admin);

        // Test userlar
        User user1 = new User();
        user1.setId(idCounter.getAndIncrement());
        user1.setFirstName("Ali");
        user1.setLastName("Valiyev");
        user1.setUsername("alivali");
        user1.setEmail("ali@example.com");
        user1.setPassword("123456");

        User user2 = new User();
        user2.setId(idCounter.getAndIncrement());
        user2.setFirstName("Gulnora");
        user2.setLastName("Karimova");
        user2.setUsername("gulnora");
        user2.setEmail("gulnora@example.com");
        user2.setPassword("123456");

        users.put(user1.getUsername(), user1);
        users.put(user2.getUsername(), user2);
    }
}