package org.acme;

public class Flower {
    public String name;
    public double price;
    public int quantity;

    public Flower() {} // Порожній конструктор обов'язковий

    public Flower(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}