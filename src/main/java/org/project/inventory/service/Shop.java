package org.project.inventory.service;

import org.project.common.IdGenerator;
import org.project.common.InputMethods;
import org.project.common.repository.CsvMapper;
import org.project.common.repository.FileRepository;
import org.project.common.repository.InMemoryRepository;
import org.project.inventory.model.ProductCategory;
import org.project.inventory.exception.InvalidArgumentException;
import org.project.inventory.exception.InventoryException;
import org.project.inventory.exception.ProductCategoryUnknown;
import org.project.inventory.exception.ProductNotFoundException;
import org.project.inventory.model.Product;
import org.project.common.repository.Repository;
import org.project.inventory.repository.ProductCsvMapper;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Shop {
    private final static Path MAIN_PATH = Paths.get("data/inventory.txt");
//    Map<String, Product> productMap = new HashMap<>();
    CsvMapper<Product> productCsvMapper = new ProductCsvMapper();
    Repository<Product, String> productRepository = new FileRepository<>(MAIN_PATH, productCsvMapper);
//    Repository<Product, String> productRepository = new InMemoryRepository<>();

    private final IdGenerator idGenerator = new IdGenerator("P", 1001);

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

    public void loadDataFromDB(){
        for (Product p : productRepository.getAll()){
            String id = p.getId();
            long count = Long.parseLong(id.split("P")[1]);
            System.out.println("counter: " + count);
            idGenerator.continueFrom(count);
        }
//        try {
//            if (Files.notExists(MAIN_PATH)) {
//                Files.createDirectories(MAIN_PATH.getParent());
//                Files.writeString(MAIN_PATH, "");
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        try (BufferedReader BR = new BufferedReader(new FileReader(MAIN_PATH.toFile()))) {
//            String line;
//            while((line = BR.readLine()) != null){
//                if(line.isBlank()){
//                    continue;
//                }
//                if(line.trim().equalsIgnoreCase(productCsvMapper.header())){
//                    continue;
//                }
////                System.out.println("Line: |" + line + "|");
////                String[] parts = line.split(",");
//                Product product = productCsvMapper.fromLine(line);
////                productRepository.add(product);
////                loadProductsFromDB(parts[0], parts[1], Integer.parseInt(parts[2]), Double.parseDouble(parts[3]), ProductCategory.valueOf(parts[4]));
//            }
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        productRepository;
    }

    public Product addProductInShop(String name, int quantity, double price, String category)
            throws InventoryException {
        checkProduct(name, quantity, price);
        ProductCategory productCategory = defineAndValidateProductCategory(category);
        String id = idGenerator.next();
        System.out.println("id: " + id);
        Product newProduct = new Product(id, name, quantity, price, productCategory);
        productRepository.add(newProduct);
        return newProduct;
    }

    public void restockOrSellProduct(String productId, int choice, int quantity) throws InventoryException{
        Product product = getProductById(productId);
        switch (choice){
            case 1 ->{
                //Restock i.e. increase the quantity
                product.restock(quantity);
                //product is restocked
            }
            case 2 -> {
                //Sell
                if(!product.sell(quantity)) throw new InvalidArgumentException(product.getName(), product.getQuantity() , quantity);
                //product is sold
            }
            default -> {
                //Invalid Case...
                throw new InvalidArgumentException("The variable choice is invalid...!");
            }
        }
    }

    public void removeProduct(String productId) throws ProductNotFoundException{
        getProductById(productId);
        productRepository.remove(productId);
    }

    public double getTotalInventoryValue(){
        double totalValue = 0;
        for(Product p : productRepository.getAll()){
            totalValue += (p.getQuantity() * p.getPrice());
        }
        return totalValue;
    }

    public List<Product> listOfLowStockReport(int minCount){
        List<Product> productList = new ArrayList<>();
        for (Product p: productRepository.getAll()){
            if(p.getQuantity() < minCount){
                productList.add(p);
            }
        }
        return productList;
    }

    private Product getProductById(String productId) throws ProductNotFoundException{
        if(!productRepository.contains(productId)) throw new ProductNotFoundException(productId);
        return productRepository.findById(productId);
    }

    public List<Product> getAllProducts(){
        List<Product> productList = productRepository.getAll().stream().toList();
        return productList;
    }

    public Integer getProductsCount(){
        return productRepository.getAll().size();
    }

    public List<Product> sortProductsAndGetList(int choice) throws InventoryException{
        List<Product> productList = new ArrayList<>(productRepository.getAll());
        switch (choice){
            case 1 -> {
                // Sort By NAME
                productList.sort(Comparator.comparing(Product::getName));
            }
            case 2 -> {
                //Sory by Price
                productList.sort(Comparator.comparingDouble(Product::getPrice));
            }
            case 3 -> {
                //Sort by QUANTITY
                productList.sort(Comparator.comparingInt(Product::getQuantity));
            }
            default -> {
                throw new InvalidArgumentException("The choice " + choice + " is invalid argument...!");
            }
        }
        return productList;
    }

    public List<Product> searchProduct(int choice, String value) throws InventoryException{
//        1 -> Search by product id, 2 -> Search by product Name
        List<Product> searchedProducts = new ArrayList<>();
        if(choice == 1){
            Product product = getProductById(value);
            searchedProducts.add(product);
        } else if (choice == 2) {
            for (Product p : productRepository.getAll()){
                if(p.getName().toLowerCase().contains(value.toLowerCase())){
                    searchedProducts.add(p);
                }
            }
        }else throw new InvalidArgumentException("The choice " + choice + " is invalid argument...!");
        return searchedProducts.stream().toList();
    }

//    public void loadProductsFromDB(String id, String name, int quantity, double price, ProductCategory productCategory){
//        long currentCounter = Long.parseLong(id.split("P")[1]);   //==> P1001 => ["","1001"]
//        System.out.println("CurrentCounter: " + currentCounter);
//        idGenerator.continueFrom(currentCounter);
//        Product product = new Product(id, name, quantity, price, productCategory);
//        productRepository.add(product);
//    }

    private void checkProduct(String name, int quantity, double price) throws InvalidArgumentException{
        if(name.isEmpty() || quantity <= 0 || price < 0){
            throw new InvalidArgumentException(name, quantity, price);
        }
    }

    public ProductCategory defineAndValidateProductCategory(String category) throws ProductCategoryUnknown{
        if(category.equalsIgnoreCase(ProductCategory.ELECTRONICS.toString())){
            return ProductCategory.ELECTRONICS;
        }else if(category.equalsIgnoreCase(ProductCategory.GROCERY.toString())){
            return ProductCategory.GROCERY;
        }else if(category.equalsIgnoreCase(ProductCategory.CLOTHING.toString())){
            return ProductCategory.CLOTHING;
        }else if(category.equalsIgnoreCase(ProductCategory.STATIONERY.toString())){
            return ProductCategory.STATIONERY;
        }else {
            throw new ProductCategoryUnknown(String.format("Product with category %s is not under allowed categories..!", category));
        }
//            return true;
//        }else return false;
    }
}
