package com.cafe.entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "menu_items")
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Menu extends BaseEntity {

    @Column(length = 100, nullable = false, unique = true)
    private String name;

    @Column(length = 255)
    private String description;

    private double price;

    @Column(length = 50)
    private String category;

    private boolean availability = true;  // true = available, false = not available

    @Column(name = "image_url", length = 255)
    private String imageUrl;

    public Menu(String name, String description, double price, String category, String imageUrl) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.imageUrl = imageUrl;
        this.availability = true;
    }
}
