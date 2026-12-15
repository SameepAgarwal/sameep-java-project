package org.project.inventory.exception;

public class ProductNotFoundException extends InventoryException {
    public ProductNotFoundException(String productId) {
        super(String.format("Product with id: %s not found in Shop", productId));
    }
}
