package org.project.common;

public class ConsoleDesign {
    static final String UNDERLINE = "\u001B[4m";
    static final String RESET = "\u001B[0m";
    static final String BOLD = "\u001B[1m";   // bold
    static final String RED = "\u001B[31m";  // red text
    static final String GREEN = "\u001B[32m";  // green text
    static final String YELLOW = "\u001B[33m";  // yellow text


    public static String underline(String text){
        return UNDERLINE + text + RESET;
    }

    public static String bold(String text){
        return (BOLD + text + RESET);
    }

    public static String red(String text){
        return (RED + text + RESET);
    }

    public static String green(String text){
        return (GREEN + text + RESET);
    }

    public static String yellow(String text){
        return (YELLOW + text + RESET);
    }

    public static void header(String text){
        System.out.println(text);
    }

    public static void success(String message){
        System.out.println(green(message));
    }

    public static void error(String message){
        System.out.println(red(message));
    }
}
