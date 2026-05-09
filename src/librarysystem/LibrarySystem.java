/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package librarysystem;

/**
 *
 * @author asd
 */
public class LibrarySystem {

    /**
     * @param args the command line arguments
     */
public static void main(String[] args) {
        Library lib = new Library("City library");
        addBooks(lib);
        Member m1 = new Member("Ahmad", "ahmad@email.com", 1, "0599000000");
        lib.addMember(m1);
        m1.borrowBook(lib.books.get(0));
        lib.printAllBooks();
        double totalValue = lib.calculateTotalValue();
        System.out.println("Total value : " + totalValue);
        m1.printInfo();
    }

    private static void addBooks(Library lib) {
        Book b1 = new Book("Java programming", "Mohammed", 350, 45.99);
        Book b2 = new Book("Data structures", "Ali", 400, 55.00);
        Book b3 = new Book("Algorithms", "Haya", 500, 60.00);
        lib.addBook(b1);
        lib.addBook(b2);
        lib.addBook(b3);
    }
    
}
