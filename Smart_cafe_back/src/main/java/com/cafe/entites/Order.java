package com.cafe.entites;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "items")
public class Order extends BaseEntity {

    @Column(nullable = false)
    private Long userId;   // Will be replaced with User entity later if needed

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    private double totalAmount;

    @Column(length = 20)
    private String status;   // PLACED, CONFIRMED, PREPARING, READY, DELIVERED

    private LocalDateTime createdAt;

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        if (status == null) {
            status = "PLACED";
        }
    }
}
