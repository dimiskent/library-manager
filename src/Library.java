import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private final Map<Integer, Book> books;
    private final List<Member> members;
    public Library() {
        books = new HashMap<>();
        members = new ArrayList<>();
    }
    public void addBook(int isbn, Book book) {
        books.put(isbn, book);
    }
    public void removeBook(int isbn) {
        books.remove(isbn);
    }
    public void searchBook(String name) {
        name = name.toLowerCase();
        for(Book book : books.values()) {
            if(book.getName().toLowerCase().equals(name)) {
                book.printInfo();
                return;
            }
        }
        System.out.println("No results found!");
    }
    public void addMember(Member member) {
        members.add(member);
    }
    public void listMembers() {
        int total = 0;
        for(Member member : members) {
            System.out.printf("Member %d: %s\n", ++total, member.getName());
        }
        System.out.println("Found " + total);
    }
}
