package org.project.inventory.repository;

import org.project.common.repository.CsvMapper;
import org.project.inventory.model.Product;
import org.project.inventory.model.ProductCategory;

public class ProductCsvMapper implements CsvMapper<Product> {
    @Override
    public String header() {
        return "id,name,quantity,price,category";
    }

    @Override
    public String toLine(Product item) {
        return String.format("%s,%s,%d,%.2f,%s", item.getId(), item.getName(), item.getQuantity(), item.getPrice(), item.getProductCategory().toString());
    }

    @Override
    public Product fromLine(String Line) {
        String[] parts = Line.split(",");
        return new Product(parts[0], parts[1], Integer.parseInt(parts[2]), Double.parseDouble(parts[3]), ProductCategory.valueOf(parts[4]));
    }
}
