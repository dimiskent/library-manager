public class Book {
    private final String name;
    private final String author;
    private final int year;
    public Book(String name, String author, int year) {
        this.name = name;
        this.author = author;
        this.year = Math.max(year, 1900);
    }
    public String getName() {
        return name;
    }
    public void printInfo() {
        System.out.println("--- Book Info ---");
        System.out.println("Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Year: " + year);
        System.out.println("--- Book Info ---");
    }
}
