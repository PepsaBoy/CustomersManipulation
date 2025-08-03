import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class User {
    private int id;
    private String name;
    private String email;
    public User(int id, String name, String email){
        this.id = id;
        this.name = name;
        this.email = email;
    }
    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getEmail(){
        return this.email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}
class UserRepository {
    private List<User> users = Arrays.asList(
            new User(1, "Phoenix", "Phoenix@gmail.com"),
            new User(2, "Lina", "Lina@gmail.com"),
            new User(3, "Maiden", "Maiden@gmail.com"),
            new User(4, "Magnus", "Magnus@gmail.com")
    );

    public Optional<User> findUserById(int id) {
        return users.stream().filter(user -> user.getId() == id).findFirst();
    }

    public Optional<User> findUserByEmail(String email) {
        return users.stream().filter(user -> user.getEmail().equals(email)).findFirst();
    }

    public  Optional<List<User>> findAllUsers() {
        if (users == null || users.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(users);
    }
}