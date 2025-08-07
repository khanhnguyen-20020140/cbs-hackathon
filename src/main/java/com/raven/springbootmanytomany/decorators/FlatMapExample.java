package com.raven.springbootmanytomany.decorators;

import org.hibernate.mapping.Collection;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

class LineItem {
    private String product;
    private int quantity;

    public LineItem(String product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public String getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public String toString() {
        return product + " (" + quantity + ")";
    }
}

class OrderMap {
    private int orderId;
    private List<LineItem> lineItems;

    public OrderMap(int orderId, List<LineItem> lineItems) {
        this.orderId = orderId;
        this.lineItems = lineItems;
    }

    public int getOrderId() {
        return orderId;
    }

    public List<LineItem> getLineItems() {
        return lineItems;
    }
}


public class FlatMapExample {
    public static void main(String[] args) {
        // Create some line items
        List<LineItem> itemsForOrder1 = Arrays.asList(
                new LineItem("Apple", 3),
                new LineItem("Banana", 2)
        );

        List<LineItem> itemsForOrder2 = Arrays.asList(
                new LineItem("Orange", 5),
                new LineItem("Peach", 7)
        );


        // Create orders with the above line items
        OrderMap orderMap1 = new OrderMap(1, itemsForOrder1);
        OrderMap orderMap2 = new OrderMap(2, itemsForOrder2);

        // List of orders
        List<OrderMap> orderMaps = Arrays.asList(orderMap1, orderMap2);

        // Use flatMap to extract and flatten all line items into a single list
        List<LineItem> allLineItems = orderMaps.stream()
                .flatMap(orderMap -> orderMap.getLineItems().stream()) // Flatten each order's line items
                .collect(Collectors.toList());

        // Print all line items
        allLineItems.forEach(System.out::println);
    }
}
