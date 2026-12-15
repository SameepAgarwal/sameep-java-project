package org.project.library;

import org.project.library.exception.*;
import org.project.library.model.Book;
import org.project.library.service.Library;
import org.project.library.model.Member;
import org.project.common.InputMethods;
import static org.project.common.ConsoleDesign.*;


public class LibraryManagementSystem {

    public void manageLibrary(){
        // Add Book, Give Book to a member, Take back the book, Available book, ||Given Books||, show all book
        // register member, Search book by title, Show Books Borrowed by a Member, Show All Members
        Library libraryObj = new Library();
        do {
            String prompt = "MENU:\n" +
                    "Press 1: " + green("Add Book") + "\n" +
                    "Press 2: " + green("Register Member") + "\n" +
                    "Press 3: " + green("Show All Books")+ "\n" +
                    "Press 4: "+ bold(green("Show Available Books")) + "\n" +
                    "Press 5: "+ green("Search Book by Title") + "\n" +
                    "Press 6: "+ green("Borrow Book") + "\n" +
                    "Press 7: "+ green("Return Book") + "\n" +
                    "Press 8: "+ green("Show Books Borrowed by a Member") + "\n" +
                    "Press 9: " + green("Show All Members") + "\n" +
                    "Press 10: "+red("Exit") + "\n" +
                    underline("Enter you Choice");
            int choice = InputMethods.readIntInput(prompt,1, 10);
            switch (choice){
                case 1:
                    addBook(libraryObj);
                    break;
                case 2:
                    registerMember(libraryObj);
                    break;
                case 3:
                    showAllBooks(libraryObj);
                    break;
                case 4:
                    showAvailableBooks(libraryObj);
                    break;
                case 5:
                    searchBookByTitle(libraryObj);
                    break;
                case 6:
                    borrowBook(libraryObj);
                    break;
                case 7:
                    returnBook(libraryObj);
                    break;
                case 8:
                    showBooksBorrowedByMember(libraryObj);
                    break;
                case 9:
                    showAllMembers(libraryObj);
                    break;
                case 10:
                    System.out.println("\nThanks for Visiting the Library. Exit...!");
                    return;
            }
        }while (true);
    }

    //Rectified...!
    public void addBook(Library library){
        Book book = inputBookDetails();
        try {
            library.addBookToLibrary(book);
        }catch (DuplicateISBNException exception) {
            System.out.println(red(exception.getMessage()));
        }
    }

    //Rectified...!
    private Book inputBookDetails(){
        String title, author, ISBN;
        int publicationYear;

        System.out.println(underline("Enter Book Details:\n"));
        title = InputMethods.readStringInput("Title").trim();
        author = InputMethods.readStringInput("Author").trim();
        ISBN = InputMethods.inputAndValidateISBN("ISBN");
//        do {
//            if(isISBNUnique(ISBN, books)){
//                break;
//            }else {
//                System.out.println("ISBN " + ISBN + " already exists...");
//            }
//        }while (true);
        int currentYear = java.time.Year.now().getValue();
        publicationYear = InputMethods.readIntInput("Publication Year",1450, currentYear);

        Book book = new Book(title, author, ISBN, publicationYear);
        return book;
    }

    //Rectified...!
    public void showAllBooks(Library library){
        try {
            library.showAllBooks();
        }catch (BookNotFoundException exception){
            System.out.println(red(exception.getMessage()));
        }
    }

    //Rectified...!
    public void showAvailableBooks(Library library){
        try {
            library.showAvailableBooks();
        }catch (BookNotAvailableException e){
            System.out.println(red(e.getMessage()));
        }
    }

    public void showAllMembers(Library library){
        try {
            library.showMembers();
        } catch (MemberNotAddedException e) {
            System.out.println(red(e.getMessage()));
        }
    }

    public void registerMember(Library library){
        //member holderName and phone number
        String memberName = InputMethods.readStringInput("Enter Member holderName").trim();
        String memberPhoneNumber = InputMethods.inputAndValidatePhoneNumber("Enter Member phone number");
        Member member = new Member(memberName, memberPhoneNumber);
        try {
            library.registerMember(member);
            System.out.println(green("Member " + member.getMemberId() + " has been registered successfully....!"));
        }
        catch (MemberNotAddedException e){
            System.out.println(red(e.getMessage()));
        }
    }

    //Rectified...!
    public void borrowBook(Library library){
        try {
            String memberId = InputMethods.readStringInput("Enter Member Id").trim();
            String bookId = InputMethods.readStringInput("Enter Book Id").trim();
            library.borrowBook(memberId, bookId);
        }catch (MemberNotFoundException | LimitExceededException | BookNotFoundException | BookNotAvailableException e){
            System.out.println(red(e.getMessage()));
        }
    }

    public void returnBook(Library library){
        String memberId = InputMethods.readStringInput("Enter Member Id").trim();
        String bookId = InputMethods.readStringInput("Enter Book Id").trim();

        try {
            library.returnBook(memberId, bookId);
        } catch (MemberNotFoundException |BookNotFoundException | BookNotAbleToReturn | BookNotBorrowedException e) {
            System.out.println(red(e.getMessage()));
        }
    }

    public void showBooksBorrowedByMember(Library library){
        String memberId = InputMethods.readStringInput("Enter Member Id").trim();
        try {
            library.showBorrowedBooks(memberId);
        }catch (MemberNotFoundException | BookNotBorrowedException e){
            System.out.println(red(e.getMessage()));
        }
    }

    public void searchBookByTitle(Library library){
        try {
            library.searchBookByTitle();
        }catch (BookNotFoundException e) {
            System.out.println(red(e.getMessage()));
        }
    }
}
