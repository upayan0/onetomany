package com.example;

import com.example.entity.Order;
import com.example.entity.OrderItems;
import com.example.repository.ItemRepository;
import com.example.repository.OrderRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Set;
import java.util.stream.Collectors;

@SpringBootApplication
@AllArgsConstructor
public class OnetomanyApplication implements CommandLineRunner {

    private OrderRepository orderRepository;

    private ItemRepository itemRepository;

    public static void main(String[] args) {
        SpringApplication.run(OnetomanyApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Order order = new Order();
        order.setOrderName("amazon");
        order.setStatus("sent");
        OrderItems i1 = new OrderItems();
        i1.setItemname("a");
        i1.setPrice(100.2);
        i1.setOrder(order);
        OrderItems i2 = new OrderItems();
        i2.setItemname("aa");
        i2.setPrice(200.2);
        i2.setOrder(order);
        OrderItems i3 = new OrderItems();
        i3.setItemname("aaa");
        i3.setPrice(300.2);
        i3.setOrder(order);

        order.setOrderItems(Set.of(i1,i2,i3));

        orderRepository.save(order);

        System.out.println("1st Order has been saved");

        System.out.println("---------------------------2nd order---------------------------------");
        Order order2 = new Order();
        order2.setOrderName("flipkart");
        order2.setStatus("delivered");
        OrderItems i11 = new OrderItems();
        i11.setItemname("f");
        i11.setPrice(500.2);
        OrderItems i22 = new OrderItems();
        i22.setItemname("ff");
        i22.setPrice(600.2);
        OrderItems i33 = new OrderItems();
        i33.setItemname("fff");
        i33.setPrice(700.2);

        order2.setOrderItems(Set.of(i11,i22,i33));

        orderRepository.save(order2);
        System.out.println("2nd Order has been saved");

        System.out.println("---------------------------one to many-----------------------------------");



        orderRepository.findById(2).get().getOrderItems().stream().filter((r)->r.getPrice()>600.00).
                collect(Collectors.toSet()).forEach(System.out::println);

        System.out.println("---------------------------many to one-----------------------------------");

        System.out.println(itemRepository.findAll().get(0).getOrder());







    }
}