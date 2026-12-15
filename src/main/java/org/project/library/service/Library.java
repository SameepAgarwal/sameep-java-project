package org.project.library.service;

import org.project.library.exception.*;
import org.project.library.model.Book;
import org.project.library.model.Member;
import org.project.common.InputMethods;

import java.util.ArrayList;

import static org.project.common.ConsoleDesign.*;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    private ArrayList<Member> getMembers() {
        return members;
    }

    public void addBookToLibrary(Book book) throws DuplicateISBNException {
        if(!isISBNUnique(book.getISBN())){
            throw new DuplicateISBNException("Duplicate ISBN, Book addition failed...!");
        }
        //add to books arraylist
        books.add(book);
        System.out.println("Book Added Successfully...!");
    }

    public void registerMember(Member member) throws MemberNotAddedException {
        boolean addition = members.add(member);
        if(!addition) throw new MemberNotAddedException("Member registration is failed...!");
    }

    public void showAllBooks() throws BookNotFoundException {
        if(books.isEmpty()) {
            throw new BookNotFoundException("No Books found in Library");
        }
        for(Book book : books){
            System.out.println(book);
        }
    }

    public void showMembers() throws MemberNotAddedException{
        if(members.isEmpty()) throw new MemberNotAddedException("No Members registered till now..!");
        for (Member member : members){
            System.out.println(member);
        }
    }

    public void showAvailableBooks() throws BookNotAvailableException {
        int availableBooksCount = 0;
        for (Book book : books){
            if(book.isAvailable()){
                availableBooksCount++;
                System.out.println(book);
            }
        }
        if(availableBooksCount == 0){
            throw new BookNotAvailableException("Books are not Available...!");
        }
    }

    public void searchBookByTitle() throws BookNotFoundException{
        String enteredWord = InputMethods.readStringInput("Enter the Title/part of Title to Search Book").trim();
        int fetchedResults = 0;
        for(Book book : books){
            if(book.getTitle().toLowerCase().contains(enteredWord.toLowerCase())){
                fetchedResults++;
                System.out.println(book);
            }
        }
        if(fetchedResults == 0) {
            throw new BookNotFoundException("Book with provided title: " + enteredWord + ", not found... !");
        }
    }

    public void borrowBook(String memberId, String bookId) throws MemberNotFoundException, LimitExceededException,
            BookNotFoundException, BookNotAvailableException{
        //search member who want to markBorrowed and validate member.
        Member searchMember = findMember(memberId);
        if(searchMember == null){
            throw new MemberNotFoundException("Member with id: " + memberId + " not found..!");
        }
        if(!searchMember.canBorrowMore()){
            throw new LimitExceededException("Member " + memberId + ", Can't markBorrowed book now...!");
        }
        //search book if book is there and available
        Book searchBook = findBook(bookId);
        if(searchBook == null) {
            throw new BookNotFoundException("Book with id: " + bookId + " not Found...!");
        }
        if(!searchBook.isAvailable()){
            throw new BookNotAvailableException("Book " + searchBook.getTitle() + " not available to markBorrowed");
        }
        //Member is legit, and not holding 3 or more books and Book is also legit and available too.
        searchMember.borrowBook(searchBook);
        System.out.println(green("Member " + underline(memberId) + " Borrowed Book " + underline(bookId) + " successfully..!"));
    }

    public void returnBook(String memberId, String bookId) throws MemberNotFoundException, BookNotFoundException,
            BookNotAbleToReturn, BookNotBorrowedException{
        Member searchMember = findMember(memberId);
        if(searchMember == null) {
            throw new MemberNotFoundException("Member " + underline(memberId) + " Not Found");
        }
        //search book if book is there and available
        Book searchBook = findBook(bookId);
        if(searchBook == null) throw new BookNotFoundException("Book with id: " + bookId + " Not Found...!");
        if(searchBook.isAvailable()) throw new BookNotAbleToReturn("Book " + searchBook.getTitle() + " is not borrowed...!");
        try {
            searchMember.returnBook(searchBook);
            searchBook.markReturned();
            System.out.println(green("Book " + searchBook.getTitle() + " => returned successfully..!"));
        }catch (BookNotBorrowedException e){
            throw e;
        }
    }

    public void showBorrowedBooks(String memberId) throws MemberNotFoundException, BookNotBorrowedException{
        //search member who want to markBorrowed and validate member.
        Member searchMember = findMember(memberId);
        if(searchMember == null)
            throw new MemberNotFoundException("Member " + memberId + " Not Found..!");
        try {
            searchMember.showBorrowedBooks();
        } catch (BookNotBorrowedException e) {
            throw e;
        }
    }

    private Member findMember(String id){
        for(Member member : members){
            if(member.getMemberId().equalsIgnoreCase(id)){
                return member;
            }
        }
        return null;
    }

    private Book findBook(String id){
        for(Book book : books){
            if(book.getBookId().equalsIgnoreCase(id)){
                return book;
            }
        }
        return null;
    }

    private boolean isISBNUnique(String isbn){
        for(Book book : books){
            if(book.getISBN().equals(isbn)){
                return false;
            }
        }
        return true;
    }
}
