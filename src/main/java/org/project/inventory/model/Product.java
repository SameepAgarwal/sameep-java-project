package org.project.inventory.model;

import org.project.common.TablePrintable;

import java.util.List;

public class Product implements TablePrintable {

    private static int counter = 101;
    private final String id;
    private String name;
    private int quantity;
    private double price;
    private ProductCategory productCategory;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public ProductCategory getProductCategory() {
        return productCategory;
    }

    public Product(String name, int quantity, double price, ProductCategory productCategory){
        this.id = String.valueOf(counter);
        counter++;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.productCategory = productCategory;
    }

    public Product(String id, String name, int quantity, double price, ProductCategory productCategory){
        this.id = id;
        counter = Math.max(counter, Integer.parseInt(this.id));
        counter++;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
        this.productCategory = productCategory;
    }

    public void restock(int newQuantity){
        this.quantity += newQuantity;
    }

    public boolean sell(int sellQuantity){
        if(sellQuantity > this.getQuantity()){
            //this much product quantity we don't have
            return false;
        }else {
            this.quantity -= sellQuantity;
            return true;
        }
    }

    public String toFileString(){
        return String.format("%s,%s,%d,%.2f,%s",
                this.getId(), this.getName(), this.getQuantity(), this.getPrice(), this.getProductCategory().toString());
    }

    @Override
    public String printInTableFormatHeader(List<Integer> numbers){
        String header = "| %-" + numbers.get(0) + "s | %-" + numbers.get(1) + "s | %-" + numbers.get(2) + "s | %-" + numbers.get(3) + "s | %-" + numbers.get(4) + "s |";
        return String.format( header, "ID","NAME","QUANTITY","PRICE","CATEGORY");
    }

    @Override
    public String printInTableFormatRow(List<Integer> numbers){
        String row = "| %-" + numbers.get(0) + "s | %-" + numbers.get(1) + "s | %-" + numbers.get(2) + "d | %,-" + numbers.get(3) + ".2f | %-" + numbers.get(4) + "s |";
        return String.format(row, this.getId(),this.getName(),this.getQuantity(),this.getPrice(),this.getProductCategory());
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", productCategory=" + productCategory +
                '}';
    }
}
