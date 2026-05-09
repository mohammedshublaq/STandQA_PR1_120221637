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

public class Member {

  public String name;         // كان  Name
  public String email;
  public int id;              // كان ID
  public String phone;
  ArrayList<Book> borrowedBooks = new ArrayList<>();

  public Member(String name, String email, int id, String phone) {
    this.name = name;
    this.email = email;
    this.id = id;
    this.phone = phone;
  }

public void borrowBook(Book b) {
    if (b.isAvailable() == true) {
        borrowedBooks.add(b);
        b.setAvailable(false);
    }
}
  public void returnBook(Book b) {
    borrowedBooks.remove(b);
    b.setAvailable(true);
  }

  public void printInfo() {
    System.out.println("Name : " + name);
    System.out.println("Email : " + email);
  }
}