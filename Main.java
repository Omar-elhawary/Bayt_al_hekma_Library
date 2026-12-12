import java.util.Scanner;

public class Main {
    private static final Library library = new Library();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = readText("Choose an option: ");
            switch (choice) {
                case "1":
                    addItem();
                    break;
                case "2":
                    registerMember();
                    break;
                case "3":
                    library.displayItems();
                    break;
                case "4":
                    library.displayMembers();
                    break;
                case "5":
                    borrowItem();
                    break;
                case "6":
                    returnItem();
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option. Please choose 0 to 6.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("=== Bayt Al Hekma Library ===");
        System.out.println("1. Add item");
        System.out.println("2. Register member");
        System.out.println("3. Display items");
        System.out.println("4. Display members");
        System.out.println("5. Borrow item");
        System.out.println("6. Return item");
        System.out.println("0. Exit");
    }

    private static void addItem() {
        String type = readText("Type (1 = Book, 2 = Magazine, 3 = DVD): ");
        if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
            System.out.println("Unknown item type.");
            return;
        }

        int id = readNumber("Item ID: ");
        if (id <= 0) {
            System.out.println("ID must be greater than 0.");
            return;
        }
        String title = readText("Title: ");
        if (title.isBlank()) {
            System.out.println("Title cannot be blank.");
            return;
        }

        LibraryItem item;
        if (type.equals("1")) {
            String author = readText("Author: ");
            if (author.isBlank()) {
                System.out.println("Author cannot be blank.");
                return;
            }
            item = new Book(id, title, author);
        } else if (type.equals("2")) {
            int issue = readNumber("Issue number: ");
            if (issue <= 0) {
                System.out.println("Issue number must be greater than 0.");
                return;
            }
            item = new Magazine(id, title, issue);
        } else {
            int minutes = readNumber("Duration in minutes: ");
            if (minutes <= 0) {
                System.out.println("Duration must be greater than 0.");
                return;
            }
            item = new DVD(id, title, minutes);
        }

        if (library.addItem(item)) {
            System.out.println("Added: " + item.getSummary());
        }
    }

    private static void registerMember() {
        String type = readText("Type (1 = Student, 2 = Teacher): ");
        if (!type.equals("1") && !type.equals("2")) {
            System.out.println("Unknown member type.");
            return;
        }

        int id = readNumber("Member ID: ");
        if (id <= 0) {
            System.out.println("ID must be greater than 0.");
            return;
        }
        String name = readText("Name: ");
        if (name.isBlank()) {
            System.out.println("Name cannot be blank.");
            return;
        }

        Member member;
        if (type.equals("1")) {
            int grade = readNumber("Grade (1-12): ");
            if (grade < 1 || grade > 12) {
                System.out.println("Grade must be from 1 to 12.");
                return;
            }
            member = new Student(id, name, grade);
        } else {
            String department = readText("Department: ");
            if (department.isBlank()) {
                System.out.println("Department cannot be blank.");
                return;
            }
            member = new Teacher(id, name, department);
        }

        if (library.registerMember(member)) {
            System.out.println("Registered: " + member.getSummary());
        }
    }

    private static void borrowItem() {
        int memberId = readNumber("Member ID: ");
        if (memberId <= 0) {
            System.out.println("ID must be greater than 0.");
            return;
        }
        int itemId = readNumber("Item ID: ");

        if (library.borrowItem(memberId, itemId)) {
            System.out.println("Item borrowed successfully.");
        }
    }

    private static void returnItem() {
        int memberId = readNumber("Member ID: ");
        if (memberId <= 0) {
            System.out.println("ID must be greater than 0.");
            return;
        }
        int itemId = readNumber("Item ID: ");
        if (itemId <= 0) {
            System.out.println("ID must be greater than 0.");
            return;
        }
        int daysLate = readNumber("Whole days late: ");

        double fee = library.returnItem(memberId, itemId, daysLate);
        if (fee >= 0) {
            System.out.printf("Item returned. Late fee: EGP %.2f%n", fee);
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readNumber(String message) {
        System.out.print(message);
        if (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.println("Please enter a number.");
            return -1;
        }
        int number = scanner.nextInt();
        scanner.nextLine();
        return number;
    }
}