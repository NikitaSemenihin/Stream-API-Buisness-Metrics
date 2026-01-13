package com.semenihin.dataAnalyzer;

import com.semenihin.entity.Customer;
import com.semenihin.entity.Order;
import com.semenihin.entity.OrderItem;
import com.semenihin.entity.OrderStatus;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataAnalyzerImpl implements DataAnalyzer{
    @Override
    public List<String> getUniqueCities(List<Order> orders) {
        return  orders.stream()
                .map(Order::getCustomer)
                .map(Customer::getCity)
                .distinct()
                .toList();
    }

    @Override
    public int getTotalIncome(List<Order> orders) {
        return (int) orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
                .flatMap(order -> order.getItems().stream())
                .mapToDouble(OrderItem::getTotalPrice)
                .sum();
    }

    @Override
    public String getMostPopularProduct(List<Order> orders) {
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getProductName,
                        Collectors.summingInt(OrderItem::getQuantity)
                ))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    @Override
    public double getAverageCheck(List<Order> orders) {
        List<Order> deliveredOrders = orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
                .toList();
        if (deliveredOrders.isEmpty()) {
            return 0;
        }

        double totalIncome = deliveredOrders.stream()
                .flatMap(order -> order.getItems().stream())
                .mapToDouble(OrderItem::getTotalPrice)
                .sum();

        return  totalIncome/deliveredOrders.size();
    }

    @Override
    public List<Customer> getCustomersWithFiveOrMoreOrders(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomer, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() >= 5)
                .map(Map.Entry::getKey)
                .toList();
    }
}
