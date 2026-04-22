import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n=============================");
            System.out.println("      LIBRARY MENU");
            System.out.println("=============================");
            System.out.println("1. View All Books");
            System.out.println("2. View All Members");
            System.out.println("3. Add a Book");
            System.out.println("4. Add a Member");
            System.out.println("5. Issue a Book");
            System.out.println("6. Return a Book");
            System.out.println("0. Exit");
            System.out.println("=============================");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    bookDAO.displayAllBooks();
                    break;
                case 2:
                    memberDAO.displayAllMembers();
                    break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    bookDAO.addBook(new Book(bookId, title, author));
                    break;
                case 4:
                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    memberDAO.addMember(new Member(memberId, name));
                    break;
                case 5:
                    System.out.print("Enter Book ID to issue: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    bookDAO.issueBook(bId, mId);
                    break;
                case 6:
                    System.out.print("Enter Book ID to return: ");
                    bookDAO.returnBook(sc.nextInt());
                    break;
                case 0:
                    System.out.println("Goodbye! 👋");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}