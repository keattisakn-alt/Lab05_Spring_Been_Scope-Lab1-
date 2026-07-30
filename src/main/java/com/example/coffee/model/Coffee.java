package com.example.coffee.model;

/**
 * ชั้น Model — เก็บ "โครงสร้างข้อมูล" อย่างเดียว ไม่มี logic
 * Jackson (ตัวแปลง JSON <-> Java ของ Spring) ต้องการ:
 *   1. constructor เปล่า
 *   2. getter/setter ของทุก field
 */
public class Coffee {

    private Long id;
    private String name;
    private double price;

    // constructor เปล่า — Jackson ใช้ตอนแปลง JSON ที่ client ส่งมาให้เป็น object
    public Coffee() {
    }

    public Coffee(Long id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Coffee{id=" + id + ", name='" + name + "', price=" + price + "}";
    }
}
