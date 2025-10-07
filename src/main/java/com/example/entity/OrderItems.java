package com.example.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
@Table(name="ora23items")
public class OrderItems {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer itemid;
    private String itemname;
    private double price;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name="order_id",referencedColumnName = "orderId",updatable = true,insertable = true)
//    foreign key column in this table referencing Order
//    primary key column in the Order table being referenced
//    whether the foreign key column can be updated or inserted
//    by default true

    private Order order;
}