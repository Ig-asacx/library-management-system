import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.title);
    }

    // Display all books
    public void displayAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            System.out.println("\n--- All Books ---");
            for (Book b : books) {
                b.displayBook();
            }
        }
    }

    // Add a member
    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member added: " + member.name);
    }

    // Display all members
    public void displayAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members found.");
        } else {
            System.out.println("\n--- All Members ---");
            for (Member m : members) {
                m.displayMember();
            }
        }
    }

    // Issue a book
    public void issueBook(int bookId, int memberId) {
        Book foundBook = null;
        Member foundMember = null;

        for (Book b : books) {
            if (b.id == bookId) {
                foundBook = b;
                break;
            }
        }

        for (Member m : members) {
            if (m.memberId == memberId) {
                foundMember = m;
                break;
            }
        }

        if (foundBook == null) {
            System.out.println("Book not found!");
        } else if (foundMember == null) {
            System.out.println("Member not found!");
        } else if (!foundBook.isAvailable) {
            System.out.println("Sorry! Book is already issued.");
        } else {
            foundBook.isAvailable = false;
            System.out.println("Book '" + foundBook.title + "' issued to " + foundMember.name);
        }
    }

    // Return a book
    public void returnBook(int bookId) {
        for (Book b : books) {
            if (b.id == bookId) {
                if (b.isAvailable) {
                    System.out.println("This book was not issued!");
                } else {
                    b.isAvailable = true;
                    System.out.println("Book '" + b.title + "' returned successfully!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }
}