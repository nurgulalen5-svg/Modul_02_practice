import java.util.ArrayList;
import java.util.List;

class User {
    String name;
    String email;
    String role;

    public User(String name, String email, String role) {
        this.name = name;
        this.email = email;
        this.role = role;
    }

    @Override
    public String toString() {
        return name + " (" + email + ") - " + role;
    }
}

class UserManager {
    List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    //YAGNI т.к удаление только по email, без лишних параметров
    public void removeUser(String email) { //(KISS т.к простой цикл с break
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).email.equals(email)) {
                users.remove(i);
                break;
            }
        }
    }

    //DRY т.к логика обновления сосредоточена в одном методе
    public void updateUser(String email, String newName, String newRole) {
        for (User user : users) {
            if (user.email.equals(email)) {
                user.name = newName;
                user.role = newRole;
                break;
            }
        }
    }

//KISS т.к простой цикл для вывода
    public void printAllUsers() {
        for (User user : users) {
            System.out.println(user);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        manager.addUser(new User("Nurgul", "nurgul@gmail.com", "Admin"));
        manager.addUser(new User("Aliya", "aliya@icloud.com", "User"));

        System.out.println("All users:");
        manager.printAllUsers();

        manager.updateUser("nurgul@gmail.com", "Nurgul Updated", "SuperAdmin");

        System.out.println("After update:");
        manager.printAllUsers();

        manager.removeUser("aliya@icloud.com");

        System.out.println("After removal:");
        manager.printAllUsers();
    }
}