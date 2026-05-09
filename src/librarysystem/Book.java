/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librarysystem;

/**
 *
 * @author asd
 */

public class Book {

  public String title;        // كان Title
  public String author;
  public int pages;
  public double price;
  private boolean available = true;  // حطينا مسافات هنا =


  public Book(String title, String author, int pages, double price) {  // مسافات بعد الفاصلة
    this.title = title;
    this.author = author;
    this.pages = pages;
    this.price = price;
  }


  public String getBookInfo() {
    String info = "Title : " + title + " Author : " + author + " Pages : " + pages + " Price : " + price;
    return info;
  }


  public void setAvailable(boolean available) {
    this.available = available;
  }
  public boolean isAvailable() {
    return available;
}
}
