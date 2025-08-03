import java.util.Optional;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();

        int serchId = 2;
        Optional<User> user = userRepository.findUserById(serchId);

        user.ifPresentOrElse(
                u -> System.out.println("Знайдено користувача: " + u),
                () -> System.out.println("Користовуча з id " + serchId + "не знайдено")
        );
        String searchEmail = "Phoenix@gmail.com";
        Optional<User> user1 = userRepository.findUserByEmail(searchEmail);

        user1.ifPresentOrElse(
                u1 -> System.out.println("Знайдено користувача: " + u1),
                () -> System.out.println("Користовуча з email " + searchEmail + "не знайдено")
        );

        Optional<List<User>> allUsers = userRepository.findAllUsers();
        allUsers.ifPresentOrElse(
                list -> list.forEach(user3 -> System.out.println(user3)),
                () -> System.out.println("Список користувачів порожній")
        );
    }
}
