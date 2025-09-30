public class Main {
    public static UserInput input = new UserInput();
    public static Library library = new Library();
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("Library Manager: ");
            System.out.println("0) Exit");
            System.out.println("1) Add Book (ISBN, Name, Author, Year)");
            System.out.println("2) Remove Book (ISBN)");
            System.out.println("3) Search Book (Name)");
            System.out.println("4) Add Member (Name, Type)");
            System.out.println("5) List Members");
            choice = input.getNumber(0, 5);
            processChoice(choice);
        } while (choice != 0);
        input.close();
    }
    public static void processChoice(int choice) {
        input.clear();
        switch (choice) {
            case 1:
                String name = input.getInput("Enter name");
                String author = input.getInput("Enter author");
                System.out.println("Enter year below.");
                int year = input.getNumber();
                System.out.println("Enter ISBN below.");
                int isbn = input.getNumber();
                library.addBook(isbn, new Book(name, author, year));
                System.out.println("Book added!");
                break;
            case 2:
                System.out.println("Enter ISBN below.");
                library.removeBook(input.getNumber());
                System.out.println("Book deleted!");
                break;
            case 3:
                String search = input.getInput("Enter book name");
                library.searchBook(search);
                break;
            case 4:
                String memberName = input.getInput("Member name: ");
                System.out.println("Member types:\n1) Student\n2) Teacher");
                Member member = (input.getNumber(1, 2) == 1) ? new StudentMember(memberName) : new TeacherMember(memberName);
                library.addMember(member);
                System.out.println("Added member!");
                break;
            case 5:
                library.listMembers();
                break;
            case 0:
            default:
                break;
        }
    }
}
