public class Book {
    private int bookId;
    private String name;
    private String author;
    private int totalCopies;
    private int availableCopies;

    public Book(int bookId, String name, String author, int totalCopies) {
        this.bookId = bookId;
        this.name = name;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getAuthor() { 
        return author;
    }
    public int getTotalCopies() { 
        return totalCopies; 
    }
    public int getAvailableCopies() { 
        return availableCopies; 
    }

    public int getBookId() {
        return bookId;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    public void reserveCopy() {
        availableCopies--;
    }

    public void returnCopy() {
        availableCopies++;
    }

    public void displayBook() {
        System.out.println(bookId + " | " + name + " | " + author +
                " | Available: " + availableCopies + "/" + totalCopies);
    }
    
}
