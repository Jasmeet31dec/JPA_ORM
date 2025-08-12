package com.luv2code.cruddemo.entity;

import jakarta.persistence.*;
@Entity
@Table(name="securities")
public class Securities {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name="name")
    private String name;

    @Column(name="category")
    private String category;

    @Column(name="purchase_date")
    private String purchaseDate;

    @Column(name="purchase_price")
    private String purchasePrice;

    @Column(name="quantity")
    private int quantity;

    @ManyToOne(cascade =CascadeType.ALL )
    @JoinColumn(name="portfolio_id")
    private Portfolio portfolio;

    public Securities(){}

    public Securities(String name, String category, String purchaseDate, String purchasePrice, int quantity, Portfolio portfolio) {
        this.name = name;
        this.category = category;
        this.purchaseDate = purchaseDate;
        this.purchasePrice = purchasePrice;
        this.quantity = quantity;
        this.portfolio = portfolio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public String getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(String purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    @Override
    public String toString() {
        return "Securities{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", purchaseDate='" + purchaseDate + '\'' +
                ", purchasePrice='" + purchasePrice + '\'' +
                ", quantity=" + quantity +
                ", portfolio=" + portfolio +
                '}';
    }
}
