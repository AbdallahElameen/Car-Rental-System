package carRental.entity;

// We could not name our user table in the DB "User", instead we named it UserAccount
public class User {
    private int userID;
    private String username;
    private String password;
    private String name;
    private String email;
    private String phoneNumber;
    private boolean loggedIn;

    // Creates a user account record.
    public User(int userID, String username, String password, String name, String email) {
        this.userID = userID;
        this.username = username;
        this.password = password;
        this.name = name;
        this.email = email;
        this.phoneNumber = "";
        this.loggedIn = false;
    }

    // Authenticates the user credentials.
    public boolean login(String username, String password) {
        boolean valid = this.username != null
                && this.password != null
                && this.username.equals(username)
                && this.password.equals(password);
        this.loggedIn = valid;
        return valid;
    }

    // Logs out the user.
    public void logout() {
        this.loggedIn = false;
    }

    // Updates profile details.
    public void editProfile(String value) {
        this.name = value;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }
}
