package com.semenihin.dataAnalyzer;

import com.semenihin.entity.Customer;
import com.semenihin.entity.Order;
import com.semenihin.entity.OrderItem;

import java.util.List;

public interface DataAnalyzer {
    public List<String> getUniqueCities(List<Order> orders);
    public int getTotalIncome(List<Order> orders);
    public String getMostPopularProduct(List<Order> orders);
    public double getAverageCheck(List<Order> orders);
    public List<Customer> getCustomersWithFiveOrMoreOrders(List<Order> orders);
}
