import java.util.Scanner;

public class UserInput {
    private final Scanner scanner;
    public UserInput() {
        scanner = new Scanner(System.in);
    }
    public void close() {
        scanner.close();
    }
    public boolean askToContinue() {
        System.out.print("Continue? y/N");
        char letter = scanner.next().toLowerCase().charAt(0);
        return letter == 'y';
    }
    public int getNumber(int min, int max) {
        int num;
        while(true) {
            System.out.printf("Enter num. (%d-%d): ", min, max);
            if(scanner.hasNextInt()) {
                num = scanner.nextInt();
                if(num >= min && num <= max) break;
                else System.out.printf("Must be a number between %d and %d!\n", min, max);
            } else {
                scanner.next();
                System.out.println("Must be a valid whole number!");
            }
        }
        return num;
    }
    public int getNumber() {
        int num;
        while(true) {
            System.out.print("Enter number: ");
            if(scanner.hasNextInt()) {
                num = scanner.nextInt();
                break;
            } else {
                scanner.next();
                System.out.println("Must be a valid whole number!");
            }
        }
        return num;
    }
    public String getInput(String message) {
        System.out.printf("%s: ", message);
        return scanner.nextLine();
    }
    public void clear() {
        scanner.nextLine();
    }
}
