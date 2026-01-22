public class User {
    
 private int userId;
    private String username;
    private String phoneNumber;

    public User(int userId, String username, String phoneNumber) {
        this.userId = userId;
        this.username = username;
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() { 
        return phoneNumber; 
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }
}
