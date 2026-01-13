package com.semenihin.dataAnalyzer;

import com.semenihin.entity.Category;
import com.semenihin.entity.Customer;
import com.semenihin.entity.Order;
import com.semenihin.entity.OrderItem;
import com.semenihin.entity.OrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyzerImplTest {

    private DataAnalyzer dataAnalyzer;
    private List<Order> orders;

    @BeforeEach
    void setUp() {
        dataAnalyzer = new DataAnalyzerImpl();

        Customer c1 = new Customer("C1", "Alice", "a@mail.com", LocalDateTime.now(), 30, "Berlin");
        Customer c2 = new Customer("C2", "Bob", "b@mail.com", LocalDateTime.now(), 25, "Paris");
        Customer c3 = new Customer("C3", "Charlie", "c@mail.com", LocalDateTime.now(), 40, "Rome");
        Customer c4 = new Customer("C4", "Diana", "d@mail.com", LocalDateTime.now(), 35, "Berlin");


        OrderItem phone = new OrderItem("Phone", 2, 500.0, Category.ELECTRONICS);
        OrderItem book = new OrderItem("Book", 3, 20.0, Category.BOOKS);
        OrderItem tShirt = new OrderItem("T-Shirt", 1, 30.0, Category.CLOTHING);
        OrderItem laptop = new OrderItem("Laptop", 1, 1200.0, Category.ELECTRONICS);


        Order o1 = new Order("O1", LocalDateTime.now(), c1, List.of(phone, book), OrderStatus.DELIVERED);
        Order o2 = new Order("O2", LocalDateTime.now(), c1, List.of(book), OrderStatus.DELIVERED);
        Order o3 = new Order("O3", LocalDateTime.now(), c2, List.of(tShirt), OrderStatus.CANCELLED);
        Order o4 = new Order("O4", LocalDateTime.now(), c1, List.of(phone), OrderStatus.DELIVERED);
        Order o5 = new Order("O5", LocalDateTime.now(), c1, List.of(book), OrderStatus.NEW);
        Order o6 = new Order("O6", LocalDateTime.now(), c1, List.of(book), OrderStatus.SHIPPED);
        Order o7 = new Order("O7", LocalDateTime.now(), c3, List.of(laptop), OrderStatus.DELIVERED);
        Order o8 = new Order("O8", LocalDateTime.now(), c3, List.of(book), OrderStatus.DELIVERED);
        Order o9 = new Order("O9", LocalDateTime.now(), c4, List.of(tShirt), OrderStatus.NEW);
        Order o10 = new Order("O10", LocalDateTime.now(), c3, List.of(book), OrderStatus.DELIVERED);
        Order o11 = new Order("O11", LocalDateTime.now(), c2, List.of(phone), OrderStatus.DELIVERED);
        Order o12 = new Order("O12", LocalDateTime.now(), c3, List.of(book, tShirt), OrderStatus.SHIPPED);
        Order o13 = new Order("O13", LocalDateTime.now(), c3, List.of(book), OrderStatus.DELIVERED);
        Order o14 = new Order("O14", LocalDateTime.now(), c4, List.of(laptop), OrderStatus.CANCELLED);
        Order o15 = new Order("O15", LocalDateTime.now(), c4, List.of(book), OrderStatus.DELIVERED);

        orders = List.of(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12, o13, o14, o15);
    }

    @Test
    void getUniqueCities_shouldReturnDistinctCities() {
        List<String> cities = dataAnalyzer.getUniqueCities(orders);


        assertEquals(3, cities.size());
        assertTrue(cities.contains("Berlin"));
        assertTrue(cities.contains("Paris"));
        assertTrue(cities.contains("Rome"));
    }


    @Test
    void getTotalIncome_shouldCalculateOnlyDeliveredOrders() {
        int totalIncome = dataAnalyzer.getTotalIncome(orders);

        // Delivered orders:
        // o1: 2*500 + 3*20 = 1060
        // o2: 3*20 = 60
        // o4: 2*500 = 1000
        // o7: 1*1200 = 1200
        // o8: 3*20 = 60
        // o10: 3*20 = 60
        // o11: 2*500 = 1000
        // o13: 3*20 = 60
        // o15: 3*20 = 60
        // Total = 4560

        assertEquals(4560, totalIncome);
    }


    @Test
    void getMostPopularProduct_shouldReturnProductWithMaxQuantity() {
        String product = dataAnalyzer.getMostPopularProduct(orders);

        // Book: 3 + 3 + 3 + 3 + 3 + 3 + 3 = 21
        // Phone: 2 + 2 + 2 = 6
        // T-Shirt: 1 + 1 = 2
        // Laptop: 1 + 1 = 2

        assertEquals("Book", product);
    }


    @Test
    void getAverageCheck_shouldReturnAverageForDeliveredOrders() {
        double avgCheck = dataAnalyzer.getAverageCheck(orders);

        // Total income = 4560
        // Delivered orders count = 9

        assertEquals(((double) 4560 / 9), avgCheck);
    }


    @Test
    void getCustomersWithFiveOrMoreOrders_shouldReturnCorrectCustomers() {
        List<Customer> customers = dataAnalyzer.getCustomersWithFiveOrMoreOrders(orders);

        assertEquals(2, customers.size());
    }
}