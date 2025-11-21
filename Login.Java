public class Login {

    // -----------------------------
    // Instance variables
    // -----------------------------
    private String username;
    private String password;
    private String cellNumber;

    private String registeredUsername;
    private String registeredPassword;

    private String firstName;
    private String lastName;

    // -----------------------------
    // Constructor
    // -----------------------------
    public Login(String username, String password, String cellNumber, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // -----------------------------------------------------------
    // 1. checkUserName()
    // -----------------------------------------------------------
    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    // -----------------------------------------------------------
    // 2. checkPasswordComplexity()
    // -----------------------------------------------------------
    public boolean checkPasswordComplexity() {
        boolean lengthOK = password.length() >= 8;
        boolean hasCapital = password.matches(".*[A-Z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*");

        return lengthOK && hasCapital && hasNumber && hasSpecial;
    }

    // -----------------------------------------------------------
    // 3. checkCellPhoneNumber()
    // REGEX created using ChatGPT → +27 followed by 9 digits
    // -----------------------------------------------------------
    public boolean checkCellPhoneNumber() {
        return cellNumber.matches("\\+27\\d{9}");
    }

    // -----------------------------------------------------------
    // 4. registerUser()
    // Returns the EXACT messages from the task
    // -----------------------------------------------------------
    public String registerUser() {

        if (!checkUserName()) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }

        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }

        if (!checkCellPhoneNumber()) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }

        registeredUsername = username;
        registeredPassword = password;

        return "Registration successful!";
    }

    // -----------------------------------------------------------
    // 5. loginUser()
    // -----------------------------------------------------------
    public boolean loginUser(String username, String password) {
        return username.equals(registeredUsername) && password.equals(registeredPassword);
    }

    // -----------------------------------------------------------
    // 6. returnLoginStatus()
    // -----------------------------------------------------------
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        }
        return "Username or password incorrect, please try again.";
    }
}
