package com.example.shopping;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class homepg extends AppCompatActivity {

    ArrayList<shopitems> shopitemList = new ArrayList<>();
    public static Activity home;

    int [] images = {R.drawable.apple,R.drawable.apricot,R.drawable.cola,
            R.drawable.cran,R.drawable.dutch_milk,R.drawable.fanta,
            R.drawable.garlic,R.drawable.kickapoo,R.drawable.koko,
            R.drawable.lays,R.drawable.maggi,R.drawable.oil,
            R.drawable.orange,R.drawable.pasta1,R.drawable.pasta2,
            R.drawable.plus,R.drawable.rice,R.drawable.soymilk,
            R.drawable.spaghetti,R.drawable.yogurt};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepg);
        home = this;
        RecyclerView recyclerView = findViewById(R.id.fRecyclerView);
        setupShopitem();
        RVadapter adapter = new RVadapter(this,shopitemList);
        recyclerView.setAdapter(adapter);
        GridLayoutManager layoutManager=new GridLayoutManager(this,2);
        recyclerView.setLayoutManager(layoutManager);


    }

    private void setupShopitem(){
        String[] itemname = getResources().getStringArray(R.array.itemname);
        String[] price = getResources().getStringArray(R.array.price);
        String[] qtyPrice = getResources().getStringArray(R.array.qtyP);

        for (int i=0; i<itemname.length; i++){
            shopitemList.add(new shopitems(itemname[i],price[i], images[i], qtyPrice[i]));
        }

    }

    //THIS IS GOTO CART FUNCTION FOR USER TO VIEW THE CART
    public void menuToCart(View view){
        Intent intent = new Intent(this,cartMenu.class);
        intent.putExtra("quantity","0");
        startActivity(intent);
    }

    //THIS WILL LEAD TO PROFILE PAGE
    public void profile(View view){
        Intent intent = new Intent(this,userprofile.class);
        startActivity(intent);
    }

    @Override
    public void onBackPressed() {
        moveTaskToBack(true);
    }
}