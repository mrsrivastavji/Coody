import java.util.Scanner;

public class Main {
    public static boolean is_valid(String username, String password) {
        if (username == null) {
            return false;
        }

        if (username.equals("admin")) {
            // any password is valid for admin
            return true;
        }

        if (username.equals("user")) {
            return "qweasd".equals(password);
        }

        return false;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String user = scanner.nextLine();
            String pass = scanner.nextLine();
            boolean res = is_valid(user, pass);
            System.out.println(res);
        }
    }
}
