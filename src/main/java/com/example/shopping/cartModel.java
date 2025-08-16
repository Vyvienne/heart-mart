package com.example.shopping;

public class cartModel {

    int mainImage;

    String qty;
    String price;
    String name;


    public cartModel(int mainImage, String name ,String qty, String price) {
        this.mainImage = mainImage;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }


    public int getMainImage() {
        return mainImage;
    }

    public String getQty() {
        return qty;
    }

    public String getPrice() {
        return price;
    }

    public String getName(){ return name;}

}
