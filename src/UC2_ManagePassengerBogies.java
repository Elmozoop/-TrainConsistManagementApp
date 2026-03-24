import java.util.ArrayList;
import java.util.List;

public class UC2_ManagePassengerBogies {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<String> bogies = new ArrayList<>();

        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        System.out.println("Initial bogies: " + bogies);

        bogies.remove("AC Chair");

        System.out.println("After removal: " + bogies);

        System.out.println("Contains Sleeper: " + bogies.contains("Sleeper"));

        System.out.println("Final bogies: " + bogies);
    }
}