import java.io.RandomAccessFile;

public class UserFileHandler {
     private static final String FILE = "users.txt";

    public static void addUser(User u) {
        try {
            RandomAccessFile f = new RandomAccessFile(FILE, "rw");
            f.seek(f.length());
            f.writeBytes(
                u.getUserId() + "," +
                u.getUsername() + "," +
                u.getPhoneNumber() + "\n"
            );
            f.close();
        } catch (Exception e) {
            System.out.println("User file write error");
        }
    }
}
