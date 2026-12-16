package org.project.inventory;

import org.project.common.menu.ConsoleMenu;
import org.project.common.repository.CsvMapper;
import org.project.common.repository.FileRepository;
import org.project.common.repository.Repository;
import org.project.inventory.model.ProductCategory;
import org.project.inventory.exception.InventoryException;
import org.project.inventory.model.Product;
import org.project.inventory.repository.ProductCsvMapper;
import org.project.inventory.service.Shop;
import org.project.common.InputMethods;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.project.common.ConsoleDesign.*;

public class InventoryManager {

    Shop shopOwner = new Shop();
    private final static Path TEMP_PATH = Paths.get("data/inventory_temp.txt");
    private final static Path MAIN_PATH = Paths.get("data/inventory.txt");
    public void manageInventory(){
        /*===== INVENTORY MANAGER =====
        1. Add Product
        2. View All Products
        3. Update Quantity (restock / sell)
        4. Remove Product
        5. Search Product (by id or name)
        6. Sort Products (by name / price / quantity)
        7. Low Stock Report (quantity < 5)
        8. Total Inventory Value
        9. Export Report to File
        0. Save & Exit*/
        loadDataFromDB();
        ConsoleMenu menu = new ConsoleMenu("INVENTORY MANAGER");
        menu.add("Add Product", this::addProduct)
                .add("View All Prducts", this::viewAllProducts)
                .add("Update Quantity (restock / sell)", this::updateQuantity)
                .add("Remove Product", this::removeProduct)
                .add("Search Product (by id or name)", this::searchProduct)
                .add("Sort Products (by name / price / quantity)", this::sortProducts)
                .add("Low Stock Report (quantity < 5)", this::lowStockReport)
                .add("Total Inventory Value", this::totalInventoryValue)
                .add("Export Report to File", this::exportReportToFile);
        menu.show();
//        String prompt = "=".repeat(60)+"\n" +
//                "MENU:\n" +
//                "Press 1: Add Product " + underline("Working") +  "\n" +
//                "Press 2: View All Products" + underline("Working") +  "\n" +
//                "Press 3: Update Quantity (restock / sell) " + underline("Working") +  "\n" +
//                "Press 4: Remove Product " + underline("Working") +  "\n" +
//                "Press 5: Search Product (by id or name) " + underline("Working") +  "\n" +
//                "Press 6: Sort Products (by name / price / quantity) " + underline("Working") +  "\n" +
//                "Press 7: Low Stock Report (quantity < 5) " + underline("Working") +  "\n" +
//                "Press 8: Total Inventory Value" + underline("Working") +  "\n" +
//                "Press 9: Export Report to File " + underline("Not working") +  "\n" +
//                "Press 0: Save & Exit " + underline("Not working") +  "\n" +
//                "Enter your Choice";
//        boolean playAgain = true;
//        do {
//            int choice = InputMethods.readIntInput(prompt, 0, 10);
//            switch (choice){
//                case 1 -> addProduct();
//                case 2 -> viewAllProducts();
//                case 3 -> updateQuantity();
//                case 4 -> removeProduct();
//                case 5 -> searchProduct();
//                case 6 -> sortProducts();
//                case 7 -> lowStockReport();
//                case 8 -> totalInventoryValue();
//                case 9 -> exportReportToFile();
//                case 0 -> {
//                    //saveCurrentStateAndExit();
//                    playAgain = false;
//                }
//                default ->{
//                    System.out.println("Thanks for using our Inventory Manager.. Exited..!");
//                    playAgain = false;
//                }
//            }
//        }while (playAgain);
    }

    private void addProduct() {
        String choicePrompt = "1 -> ELECTRONICS,2 -> GROCERY,3 -> CLOTHING,4 -> STATIONERY";
        String productName = InputMethods.readStringInput("Product Name");
        int quantity = InputMethods.readIntInput("Quantity", 0, Integer.MAX_VALUE);
        double price = InputMethods.readDoubleInput("Price per unit", 1.0, Double.MAX_VALUE);
        int choice = InputMethods.readIntInput(choicePrompt, 1, 4);
        String productCategory = "";
        switch (choice){
            case 1-> productCategory = "ELECTRONICS";
            case 2-> productCategory = "GROCERY";
            case 3-> productCategory = "CLOTHING";
            case 4-> productCategory = "STATIONERY";
            default -> System.out.println("Invalid category choice.");
        }
        try {
            Product addedProduct = shopOwner.addProductInShop(productName, quantity, price, productCategory);
//            saveAddedProductToDB(addedProduct);
            System.out.println("Product with id: " + green(addedProduct.getId()) + " added successfully..!");
        }catch (InventoryException e){
            System.out.println(red(e.getMessage()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

//    private void saveAddedProductToDB(Product product){
//        try {
//            InputMethods.ifFileDoesNotExist(MAIN_PATH);
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(MAIN_PATH.toFile(), true))){
//            bufferedWriter.newLine();
//            bufferedWriter.write(product.toFileString());
//            System.out.println("Writing to DB is successful...!");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    private void viewAllProducts(){
        List<Product> productList = shopOwner.getAllProducts();
        if (productList.isEmpty()) {
            System.out.println("No products in Shop Yet...!");
            return;
        }
        printProducts(productList);
    }

    private void viewAllProductsInDB(){
        try (BufferedReader BR = new BufferedReader(new FileReader("inventory.txt"))) {
            String line;
            while((line = BR.readLine()) != null){
                String[] parts = line.split(",");
                Product getProduct = new Product(parts[0], parts[1], Integer.parseInt(parts[2]), Double.parseDouble(parts[3]), ProductCategory.valueOf(parts[4]));
                System.out.println(getProduct);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadDataFromDB(){
        shopOwner.loadDataFromDB();
    }

    private void updateQuantity(){
//        (restock / sell)
            String productId = InputMethods.readStringInput("Product Id").toUpperCase();
            int choice = InputMethods.readIntInput("1 -> Restock, 2 -> Sell", 1, 2);
            int quantity = InputMethods.readIntInput("Enter Quantity", 0, Integer.MAX_VALUE);
            try{
                shopOwner.restockOrSellProduct(productId, choice, quantity);
                //update the updated product in DB as well....!
                pushUpdatedProductsToDB();

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
    }

    private void pushUpdatedProductsToDB(){
        try {
            if(Files.notExists(TEMP_PATH)){
                Files.createDirectories(TEMP_PATH.getParent());
                Files.writeString(TEMP_PATH, "");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(TEMP_PATH.toFile()))) {
            List<Product> productList = shopOwner.getAllProducts();
            for (Product p : productList) {
                bufferedWriter.write(p.toFileString());
                bufferedWriter.newLine();
//                System.out.println("Written in temp file, moving forward to copy to main file");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        try{
            Files.move(TEMP_PATH, MAIN_PATH, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("copying to main file is succeed");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void removeProduct(){
        String productId = InputMethods.readStringInput("Enter Product id you want to remove").toUpperCase();
        try {
            shopOwner.removeProduct(productId);
        }catch (InventoryException e){
            System.out.println(red(e.getMessage()));
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void searchProduct(){
//        Search Product (by id or name)
        int choice = InputMethods.readIntInput("1 -> Search by product id, 2 -> Search by product Name", 1, 2);
        String value = InputMethods.readStringInput("Enter value");
        try {
            List<Product> searchedProducts = shopOwner.searchProduct(choice, value);
            printProducts(searchedProducts);
        } catch (InventoryException e) {
            System.out.println(red(e.getMessage()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void printProducts(List<Product> products){
        for (Product p: products){
            System.out.println(p);
        }
    }

    private void sortProducts(){
        int choice = InputMethods.readIntInput("1 -> Sort by Name, 2 -> Sort by Price, 3 -> Sort by Quantity",1, 3);
        try {
            List<Product> sortedProducts = shopOwner.sortProductsAndGetList(choice);
            printProducts(sortedProducts);
        }catch (InventoryException e){
            System.out.println(red(e.getMessage()));
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void lowStockReport(){
        List<Product> productList = shopOwner.listOfLowStockReport(5);
        if(productList.isEmpty()) {
            System.out.println("No products with quantity less than " + 5);
            return;
        }
        printProducts(productList);
    }

    private void totalInventoryValue(){
        double totalValue = shopOwner.getTotalInventoryValue();
        System.out.println("Total Inventory Value is " + totalValue);
    }

    public void exportReportToFile(){
        String inventoryHeadline = String.format("INVENTORY REPORT - %s",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")));
        loadDataFromDB();
        List<Integer> widths = List.of(4, 10, 10, 8 , 15);
        List<Product> productList = shopOwner.getAllProducts();
        String table = InputMethods.printInTableFormat(inventoryHeadline, widths, productList);
//        System.out.println(table);
        int totalProducts = shopOwner.getProductsCount();
        double inventoryValue = shopOwner.getTotalInventoryValue();

        table += "\n\n";
        table += "Total products: " + totalProducts;
        table += "\n";
        table += String.format("Total stock value: Rs. %.2f", inventoryValue);
//        System.out.println(String.format("Total products: %d", totalProducts));
//        System.out.println(String.format("Total stock value: Rs. %.2f", inventoryValue));

        List<Product> lowStockProducts = shopOwner.listOfLowStockReport(10);
        if(!lowStockProducts.isEmpty()){
            table += "\n";
            table += "LOW STOCK (qty < 10)";
//            System.out.println("LOW STOCK (qty < 10)");
//            printProducts(lowStockProducts);
            String newTable = InputMethods.printInTableFormat("", widths, lowStockProducts);
            table += newTable;
//            LOW STOCK (qty < 10)
//            106   Marker       4
        }
        try {
            InputMethods.ifFileDoesNotExist(TEMP_PATH);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(TEMP_PATH.toFile()))){
            bufferedWriter.write(table);
        }catch (IOException e){
            throw new RuntimeException(e);
        }catch (Exception e){
            throw e;
        }

//        try {
//            Files.move(TEMP_PATH, MAIN_PATH, StandardCopyOption.REPLACE_EXISTING);
//        }catch (IOException e){
//            throw new RuntimeException(e);
//        }catch (Exception e){
//            throw e;
//        }
    }

    private void saveCurrentStateAndExit(){

//        try {
//            if (Files.notExists(MAIN_PATH)) {
//                Files.createDirectories(MAIN_PATH.getParent());
//                Files.writeString(MAIN_PATH, "");
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        try (BufferedWriter BW = new BufferedWriter(new FileWriter(MAIN_PATH.toFile(), true))) {
//            List<Product> productList = shopOwner.getAllProducts();
//            for (Product product : productList){
//                String formatString = product.getId() + "," + product.getName() + ","  + product.getQuantity() + "," + product.getPrice() + "," + product.getProductCategory();
//                BW.newLine();
//                BW.write(formatString);
//                System.out.println( "Writing to DB: " + formatString);
//            }
//            System.out.println("Writing is done to the file");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
    }
}
