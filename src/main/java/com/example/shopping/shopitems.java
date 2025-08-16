package com.example.shopping;

public class shopitems {

    String itemname;
    String itemprice;
    int image;
    String qtyPrice;


    //Constructor
    public shopitems(String itemname, String itemprice, int image, String qtyPrice) {
        this.itemname = itemname;
        this.itemprice = itemprice;
        this.image = image;
        this.qtyPrice = qtyPrice;
    }

    //Getters
    public String getItemname() {
        return itemname;
    }

    public String getItemprice() {
        return itemprice;
    }

    public int getImage() {
        return image;
    }

    public String getQtyPrice() {
        return qtyPrice;
    }
}
