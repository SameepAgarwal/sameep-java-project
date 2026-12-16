package org.project.library.model;

import org.project.common.Identifiable;
import org.project.library.exception.BookNotBorrowedException;

import java.util.ArrayList;

public class Member implements Identifiable<String> {
    private static int counter = 1001;
    private final String memberId;
    private String memberName;
    private String phoneNumber;
    private ArrayList<Book> listOfBorrowedBooks = new ArrayList<>();
    private final static int MAX_BOOKS = 3;


    public Member(){
        memberId = "M" + counter++;
    }

    public Member(String memberName, String phoneNumber) {
        memberId = "M" + counter++;
        this.memberName = memberName;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String getId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    private ArrayList<Book> getListOfBorrowedBooks() {
        return listOfBorrowedBooks;
    }

    public boolean canBorrowMore(){
        if(this.listOfBorrowedBooks.size() < MAX_BOOKS) return true;
        else return false;
    }

    public void borrowBook(Book book){
        book.markBorrowed();
        this.listOfBorrowedBooks.add(book);
    }

    public void returnBook(Book book) throws BookNotBorrowedException{
        // verify if book if borrowed by that member
        boolean removed = this.listOfBorrowedBooks.remove(book);
        if(!removed){
            throw new BookNotBorrowedException("Book " + book.getTitle() + " is Not borrowed...!");
        }
    }

    public void showBorrowedBooks() throws BookNotBorrowedException{
        if(this.listOfBorrowedBooks.isEmpty()) throw new BookNotBorrowedException("Member " + this.getMemberName() + " is not holding any Book...!");
        for (Book book : this.listOfBorrowedBooks){
            System.out.println(book);
        }
    }

    @Override
    public String toString() {
        return "Member{" +
                "memberId='" + memberId + '\'' +
                ", memberName='" + memberName + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", listOfBorrowedBooks=" + listOfBorrowedBooks +
                '}';
    }
}
