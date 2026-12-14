package model;
public class bookList {
    
    int bookNumber; //도서번호
    String name; // 제목
    String author; //저자
    String publisher; // 출판사
    int price; // 가격

    public bookList(){}

    public bookList(int bookNumber , String name , String author, String publisher, int price)
    {
        this.bookNumber = bookNumber;
        this.name = name;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
    }

    public int getBookNumber() {return bookNumber;}
    public void setBookNumber(int bookNumber) {this.bookNumber = bookNumber;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getAuthor() {return author;}
    public void setAuthor(String author) {this.author = author;}

    public String getPublisher() {return publisher;}
    public void setPublisher(String publisher) {this.publisher = publisher;}
    
    public int getPrice() {return price;}
    public void setPrice(int price) {this.price = price;}

    

}
