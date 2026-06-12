public class Login {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private boolean loggedIn = false;

    public String registerUser(String firstName, String lastName, String username, String password) {
        this.firstName = firstName;
        this.lastName = lastName;

        if (!checkUsername(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters before the underscore.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and a special character.";
        }
        this.username = username;
        this.password = password;
        return "Username and password successfully captured.";
    }

    public boolean checkUsername(String username) {
        if (username == null ||!username.contains("_")) return false;
        int underscoreIdx = username.indexOf("_");
        return underscoreIdx <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        if (password == null || password.length() < 8) return false;
        boolean hasUpper = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    public String loginUser(String username, String password) {
        if (this.username == null) {
            return "No registered user found. Please register first.";
        }
        if (this.username.equals(username) && this.password.equals(password)) {
            loggedIn = true;
            return "Welcome back " + firstName + " " + lastName + "! It is great to see you again.";
        }
        loggedIn = false;
        return "Username or password incorrect, please try again.";
    }

    public boolean isLoggedIn() { return loggedIn; }
}