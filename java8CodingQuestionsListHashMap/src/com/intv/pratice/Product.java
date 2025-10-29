package com.intv.pratice;

public class Product {
    private int id;
    private String name;
    private String pdetails;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPdetails() {
        return pdetails;
    }

    public Product(int id, String name, String pdetails) {
        this.id = id;
        this.name = name;
        this.pdetails = pdetails;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPdetails(String pdetails) {
        this.pdetails = pdetails;
    }

    public Product() {
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", pdetails='" + pdetails + '\'' +
                '}';
    }
}
