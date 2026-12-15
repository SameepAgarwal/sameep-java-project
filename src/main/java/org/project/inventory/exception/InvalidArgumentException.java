package org.project.inventory.exception;

public class InvalidArgumentException extends InventoryException {
    public InvalidArgumentException(String message) {
        super(message);
    }

    public InvalidArgumentException(String name, int quantity, double price){
        super(String.format("Product name: %s OR quantity: %d OR price: %.2f are either Empty, non-positive or negative respectively", name, quantity, price));
    }

    public InvalidArgumentException(String name, int quantity, int sellQuantity){
        super(String.format("Product [%s] with quantity: %d got invalid argument %d..!", name, quantity, sellQuantity));
    }
}
