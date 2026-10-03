package Lecture_12.Assignments;

import java.util.*;
import java.util.stream.*;

public class Q3 {
    public static void main(String[] args) {
        List<Product> productList = new ArrayList<>(List.of(
                new Product("Refrigerator", "Electronics", 25000.0),
                new Product("Shirt", "Clothing", 900.0),
                new Product("SmartPhone", "Electronics", 21000.0),
                new Product("Trouser", "Clothing", 1500.0),
                new Product("Fry Pan", "Kitchen Ware", 400.0)

        ));

        Map<Object, Double> catorgoryToProductMap = productList.stream()
                .collect(Collectors.groupingBy(prod -> prod.catagory, Collectors.averagingDouble(prod -> prod.price)));
        System.out.println(catorgoryToProductMap);
    }
}

class Product {
    String name;
    String catagory;
    Double price;

    public Product(String name, String catagory, Double price) {
        this.name = name;
        this.catagory = catagory;
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product [name=" + name + ", catagory=" + catagory + ", price=" + price + "]";
    }

}
