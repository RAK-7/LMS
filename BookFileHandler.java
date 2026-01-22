import java.io.RandomAccessFile;

public class BookFileHandler {
     private static final String FILE = "books.txt";

    public static void addBook(Book b) {
        try {
            RandomAccessFile f = new RandomAccessFile(FILE, "rw");
            f.seek(f.length());
            f.writeBytes(
                b.getBookId() + "," +
                b.getName() + "," +
                b.getAuthor() + "," +
                b.getTotalCopies() + "," +
                b.getAvailableCopies() + "\n"
            );
            f.close();
        } catch (Exception e) {
            System.out.println("Book file write error");
        }
    }

    public static void updateAvailableCopies(int bookId, int newCopies) {
        try {
            RandomAccessFile f = new RandomAccessFile(FILE, "rw");
            String line;
            long pointer;

            while ((line = f.readLine()) != null) {
                pointer = f.getFilePointer();
                String[] d = line.split(",");

                if (Integer.parseInt(d[0]) == bookId) {
                    f.seek(pointer - line.length() - 1);
                    f.writeBytes(
                        d[0] + "," + d[1] + "," + d[2] + "," +
                        d[3] + "," + newCopies + "\n"
                    );
                    break;
                }
            }
            f.close();
        } catch (Exception e) {
            System.out.println("Book file update error");
        }
    }
}
