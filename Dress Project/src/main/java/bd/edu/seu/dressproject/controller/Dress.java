package bd.edu.seu.dressproject.controller;

public class Dress {
    private String name;
    private String type;
    private String color;
    private double price;
    private String lastPurchase;
    private int quantity;
    private boolean boosted;
    private String disCode;
    private String details;
    private String gender;
    private String size;

    public Dress() {
    }

    public Dress(String name, String type, String color, double price, String lastPurchase, int quantity, boolean boosted, String disCode, String details, String gender, String size) {
        this.type = type;
        this.name = name;
        this.color = color;
        this.price = price;
        this.lastPurchase = lastPurchase;
        this.quantity = quantity;
        this.boosted = boosted;
        this.disCode = disCode;
        this.details = details;
        this.gender = gender;
        this.size = size;
    }

    public Dress(String gender) {
        this.gender = gender;
    }


    public Dress(String name, String type, String color,
                 double price, String lastPurchase,
                 int quantity, boolean boosted) {

        this.name = name;
        this.type = type;
        this.color = color;
        this.price = price;
        this.lastPurchase = lastPurchase;
        this.quantity = quantity;
        this.boosted = boosted;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getLastPurchase() {
        return lastPurchase;
    }

    public void setLastPurchase(String lastPurchase) {
        this.lastPurchase = lastPurchase;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isBoosted() {
        return boosted;
    }

    public void setBoosted(boolean boosted) {
        this.boosted = boosted;
    }

    public String getDisCode() {
        return disCode;
    }

    public void setDisCode(String disCode) {
        this.disCode = disCode;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }
}
