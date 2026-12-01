package fr.fms.spring_shop_jpa.entities;

import jakarta.persistence.*;

@Entity
public class Article {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private String brand;
    private double price;

    @ManyToOne
    private Category category;

    public Article() {}

    public Article(String name, String brand, double price, Category category){
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.category = category;
    }

}
