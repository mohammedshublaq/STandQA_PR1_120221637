/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author asd
 */
import java.util.ArrayList;

public class Library {

  private String name;
  ArrayList<Book> books = new ArrayList<Book>();
  ArrayList<Member> members = new ArrayList<Member>();

  public Library(String name) {
    this.name = name;
  }

  public void addBook(Book b) {
    books.add(b);
  }

  public void addMember(Member m) {
    members.add(m);
  }

  public Book searchBook(String title) {
    Book found = null;
    for (int i = 0; i < books.size(); i++) {
      if (books.get(i).title.equals(title)) {
        found = books.get(i);
      }
    }
    return found;
  }

public boolean checkTitle(String title) {
    String stored = "Java programming";
    if (stored.equals(title)) {
        return true;
    }
    return false;
}

  public void printAllBooks() {
    for (int i = 0; i < books.size(); i++) {
      System.out.println(books.get(i).getBookInfo());
    }
  }

  public double calculateTotalValue() {
    double total = 0;
    for (int i = 0; i < books.size(); i++) {
      total = total + books.get(i).price;
    }
    return total;
  }

    /**
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * @param name the name to set
     */
    public void setName(String name) {
        this.name = name;
    }
}