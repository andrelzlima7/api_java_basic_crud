package br.com.basiccrud.model;

public class ProductModel {

    private int id;
    private String name;
    private int quantity;
    private boolean bought;

    public ProductModel() {
    }

    public ProductModel(int id, String name, int quantity, boolean bought) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.bought = bought;
    }

    // Getters e setters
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isBought() {
        return bought;
    }

    public void setBought(boolean bought) {
        this.bought = bought;
    }


}
