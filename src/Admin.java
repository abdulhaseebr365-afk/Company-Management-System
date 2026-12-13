
public class Admin {

    String username = "admin";
    String password = "1234";

    public boolean login(String enteredUsername, String enteredPassword) {

        if (username.equals(enteredUsername) &&
                password.equals(enteredPassword)) {

            return true;

        } else {

            return false;
        }
    }
}
