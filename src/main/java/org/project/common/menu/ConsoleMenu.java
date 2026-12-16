package org.project.common.menu;

import org.project.common.BusinessException;
import org.project.common.ConsoleDesign;
import org.project.common.InputMethods;

import java.util.ArrayList;
import java.util.List;

public class ConsoleMenu {
    private final String title;
    private final List<MenuOption> options = new ArrayList<>();

    public ConsoleMenu(String title){
        this.title = title;
    }

    public ConsoleMenu add(String label, Runnable action){
        MenuOption menuOption = new MenuOption(label, action);
        this.options.add(menuOption);
        return this;
    }

    public void show(){
        boolean playAgain = true;
        int choice;
        while (true){
            ConsoleDesign.header(title);
            for (int i=0 ; i< options.size() ; i++){
                System.out.println("PRESS " + (i+1) + " -> " + options.get(i).label());
            }
            System.out.println("PRESS 0 -> EXIT");
            choice = InputMethods.readIntInput("Enter your Choice",0, options.size());
            if(choice == 0){
                return;
            }
            try{
                options.get(choice - 1).action().run();
            }catch (BusinessException e) {
                ConsoleDesign.error(e.getMessage());
            }
        }
    }
}
