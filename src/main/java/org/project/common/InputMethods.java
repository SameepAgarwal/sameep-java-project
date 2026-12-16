package org.project.common;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

import static org.project.common.ConsoleDesign.*;

public class InputMethods {
    static Scanner scanner = new Scanner(System.in);

    //Rectified....but not Tested!
    public static int readIntInput(String inputMessage){
        do {
            try {
                String entry = scanner.nextLine();
                String createRegexPattern = "\\d+";
                if(entry.trim().toLowerCase().equals("exit")){
                    System.out.println(red("Exiting Now...!"));
                }else if(!entry.trim().matches(createRegexPattern)){
                    System.out.println(red("Enter valid input..!"));
                }else {
                    System.out.print(inputMessage + ": ");
                    int number = Integer.parseInt(entry.trim());
                    scanner.nextLine();  ///Utilizes the leftover spaces after integer entry ....
                    if (number >= Integer.MIN_VALUE && number <= Integer.MAX_VALUE) {
                        return number;
                    } else {
                        System.out.println("Value doesn't line in the provided range.");
                    }
                }
            }catch (InputMismatchException e){
                System.out.println("Please enter a valid input....!");
                scanner.next();
            }catch (NoSuchElementException e){
                System.out.println("Input is exhausted, " + e.getMessage());
            }catch (IllegalStateException e){
                System.out.println("Scanner is closed, " +  e.getMessage());
            }
        }while (true);
    }

    //Rectified....!
    public static int readIntInput(String inputMessage, int minValue, int maxValue, int exitValue){
        do {
            try {
                System.out.print(inputMessage + ": ");
                String entry = scanner.nextLine();
                if(!entry.trim().matches("[\\+\\-]?\\d+")){
                    System.out.println("Not Matches the regex");
                }else {
                    int number = Integer.parseInt(entry.trim());
//                scanner.nextLine();  ///Utilizes the leftover spaces after integer entry ....
                    if (number == exitValue) return -1;
                    if (number >= minValue && number <= maxValue) {
                        return number;
                    } else {
                        System.out.println("Value doesn't line in the provided range.");
                    }
                }
            }catch (InputMismatchException e){
                System.out.println("Please enter a valid input....!");
                scanner.next();
            }catch (NoSuchElementException e){
                System.out.println("Input is exhausted, " + e.getMessage());
            }catch (IllegalStateException e){
                System.out.println("Scanner is closed, " +  e.getMessage());
            }
        }while (true);
    }

    //Rectified....!
    public static int readIntInput(String inputMessage, int exitValue){
        return readIntInput(inputMessage, Integer.MIN_VALUE, Integer.MAX_VALUE, exitValue);
    }

    // Rectified....!
    public static int readIntInput(String inputMessage, int minValue, int maxValue){
        do {
            try {
                System.out.print(inputMessage + ": ");
                String entry = scanner.nextLine();
//                String createRegexPattern = "[" + minValue + "-" + maxValue + "]";
//                System.out.println("Regex Pattern: " + createRegexPattern);
                if(!entry.trim().matches("\\d+")){
                    System.out.println(red("Enter valid input..!"));
                }else {
                    int number = Integer.parseInt(entry.trim());
                    if (number >= minValue && number <= maxValue) {
                        return number;
                    } else {
                        System.out.println(red("Value doesn't line in the provided range."));
                    }
                }
            }catch (InputMismatchException e){
                System.out.println(red("Please enter a valid input....!"));
                scanner.next();
            }catch (NoSuchElementException e){
                System.out.println("Input is exhausted, " + e.getMessage());
            }catch (IllegalStateException e){
                System.out.println("Scanner is closed, " +  e.getMessage());
            } catch (NumberFormatException e) {
                //if the string does not contain a parsable integer.
                System.out.println("Please enter a valid Integer..!");
            }
        }while (true);
    }

    // Rectified....!
    public static double readDoubleInput(String inputMessage, double minValue, double maxValue){
        do {
            try {
                System.out.print(inputMessage + ": ");
                String entry = scanner.nextLine().trim();
                /*{
                wrong REGEX: "\\d+\\.?\\d+"
                => "5" => REJECTED
                => ".5" => REJECTED
                => "-3.5" => REJECTED (can ignore as we need positive doubles only)
                correct REGEX: [+]?(\\d+\\.?\\d* | \\.\\d+)"  ==>
                => [+]? -> an optional sign
                => \\d+\\.?\\d* -> covers 5, 5., 5.25
                => | \\.\\d+ → or covers .5
                }*/
                if(!entry.matches("[\\+]?(\\d+\\.?\\d*|\\.\\d+)")){
                    System.out.println(red("Enter valid input..! you entry is: " + entry));
                }else if(entry.equalsIgnoreCase("exit")){
                    return -1d;
                }
                else {
                    double number = Double.parseDouble(entry.trim());
                    if (number >= minValue && number <= maxValue) {
                        return number;
                    } else {
                        System.out.println(red("Value doesn't line in the provided range."));
                    }
                }
            }catch (InputMismatchException e){
                System.out.println(red("Please enter a valid input....!"));
                scanner.next();
            }catch (NoSuchElementException e){
                System.out.println("Input is exhausted, " + e.getMessage());
            }catch (IllegalStateException e){
                System.out.println("Scanner is closed, " +  e.getMessage());
            } catch (NumberFormatException e) {
                //if the string does not contain a parsable integer.
                System.out.println("Please enter a valid Double datatype number..!");
            }
        }while (true);
    }

    public static String readStringInput(String inputMessage){
        do {
            try {
                System.out.print(inputMessage + ": ");
                String inputString = scanner.nextLine().trim();
                if(inputString.length() == 0){
                    System.out.println(underline("Input String can't empty...!"));
                }else {
                    return inputString;
                }
            }catch (NoSuchElementException e){
                System.out.println("No line was found," + e.getMessage());
            }catch (IllegalStateException e){
                System.out.println("Scanner is closed, " + e.getMessage());
            }
        }while (true);
    }

    public static String inputAndValidateISBN(String inputMessage){
        do {
            try {
                System.out.print( inputMessage + ": ");
                String isbn = scanner.nextLine();
                isbn = isbn.trim();
                if(!isbn.matches("\\d{10}|\\d{13}")){
                    System.out.println("Please enter a valid ISBN...!");
                }
                else{
                    return isbn;
                }
            }catch (NoSuchElementException e){
                System.out.println(e.getMessage());
            }
            catch (Exception e){
                System.out.println(e.getMessage());
                throw e;
            }
        }while (true);
    }

    public static String inputAndValidatePhoneNumber(String inputMessage){
        do {
            try {
                System.out.println( inputMessage + ": ");
                String phoneNumber = scanner.nextLine();
                phoneNumber = phoneNumber.trim();
                if(!phoneNumber.matches("[6-9]\\d{9}")){
                    System.out.println("Please enter a valid phone number...!");
                }
                else{
                    return phoneNumber;
                }
            }catch (NoSuchElementException e){
                System.out.println(e.getMessage());
            }
            catch (Exception e){
                System.out.println(e.getMessage());
                throw e;
            }
        }while (true);
    }

    public static <T extends TablePrintable> String printInTableFormat(String headline, List<Integer> widths, List<T> items){
        String result = "";
        if(items.isEmpty()) {
            System.out.println("No Records...!");
            return result;
        }
//        4, 10, 10, 8 , 15
//        String line = "+" +
//        "-".repeat(6) + "+" +
//        "-".repeat(12) + "+" +
//        "-".repeat(12) + "+" +
//        "-".repeat(10) + "+" +
//        "-".repeat(17) + "+" ;
//        System.out.println(headline);
        result += headline;
        String line = "+";
        for (int num: widths){
            line += "-".repeat(num+2) + "+";
        }
        result += "\n";
        result += "\n";
        result += line;
//        System.out.println(line);
        String header = items.getFirst().printInTableFormatHeader(widths);
//        System.out.println(header);
        result += "\n";
        result += header;
        for (T t : items){
            result += "\n";
            result += t.printInTableFormatRow(widths);
//            System.out.println();
        }
        result += "\n";
        result += line;
//        System.out.println(line);
        return result;
    }

    public static void ifFileDoesNotExist(Path path) throws IOException {
        try {
            if (Files.notExists(path)) {
                Files.createDirectories(path.getParent());
                Files.writeString(path, "");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
