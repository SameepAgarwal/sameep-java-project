package org.project.inventory.service;

import org.project.inventory.model.ProductCategory;
import org.project.inventory.exception.InvalidArgumentException;
import org.project.inventory.exception.InventoryException;
import org.project.inventory.exception.ProductCategoryUnknown;
import org.project.inventory.exception.ProductNotFoundException;
import org.project.inventory.model.Product;
import org.project.common.Repository;

import java.util.*;

public class Shop {
//    Map<String, Product> productMap = new HashMap<>();

    Repository<Product> productRepository = new Repository<>();

    public Product addProductInShop(String name, int quantity, double price, String category)
            throws InventoryException {
        checkProduct(name, quantity, price);
        ProductCategory productCategory = defineAndValidateProductCategory(category);
        Product newProduct = new Product(name, quantity, price, productCategory);
        productRepository.add(newProduct.getId(), newProduct);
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

    public void loadProductsFromDB(String id, String name, int quantity, double price, ProductCategory productCategory){
        Product product = new Product(id, name, quantity, price, productCategory);
        productRepository.add(product.getId(), product);
    }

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
