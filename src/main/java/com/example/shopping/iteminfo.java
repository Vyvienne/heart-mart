package com.example.shopping;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class iteminfo extends AppCompatActivity {

    public static Activity iteminfo;
    ImageView mainImage;
    TextView itemname, itemprice, qtyprice;

    String name,price,qtyPrice;
    int img;

    ArrayList<cartModel> cartitemList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_iteminfo);
        iteminfo = this;
        mainImage = findViewById(R.id.imageView2);
        itemname = findViewById(R.id.foodname);
        itemprice = findViewById(R.id.foodprice);
        qtyprice = findViewById(R.id.qtyprice);

        getData();
        setData();

    }

    private void getData(){
        if(getIntent().hasExtra("itemname") && getIntent().hasExtra("itemprice")&&
                getIntent().hasExtra("itemImage") && getIntent().hasExtra("qtyprice")){

            name = getIntent().getStringExtra("itemname");
            price = getIntent().getStringExtra("itemprice");
            img = getIntent().getIntExtra("itemImage",1);
            qtyPrice = getIntent().getStringExtra("qtyprice");

        }
        else{
            Toast.makeText(this,"No data", Toast.LENGTH_SHORT).show();
        }
    }

    private void setData(){

        itemname.setText(name);
        itemprice.setText(price);
        mainImage.setImageResource(img);

        EditText editText = (EditText) findViewById(R.id.qty);
        String inp = editText.getText().toString();

        int inpNum = Integer.parseInt(inp);
        int oriPrice = Integer.parseInt(qtyPrice);
        int mathFinal = inpNum * oriPrice;
        String finalPrice = Integer.toString(mathFinal);
        qtyprice.setText(finalPrice);

    }

    //THIS IS ADD TO CART FUNCTION WHICH WILL LEAD USER TO CART
    public void addItem(View view){

        EditText editText = (EditText) findViewById(R.id.qty);
        String inp = editText.getText().toString();

        int inpNum = Integer.parseInt(inp);
        int oriPrice = Integer.parseInt(qtyPrice);
        int mathFinal = inpNum * oriPrice;
        String finalPrice = Integer.toString(mathFinal);
        qtyprice.setText(finalPrice);

        Intent intent = new Intent(this,cartMenu.class);
        intent.putExtra("quantity",inp);
        intent.putExtra("totalVal",finalPrice);
        intent.putExtra("image",img);
        intent.putExtra("itemname",name);
        startActivity(intent);
    }

    //THIS IS GOTO CART FUNCTION FOR USER TO VIEW THE CART
    public void toCart(View view){
        Intent intent = new Intent(this,cartMenu.class);
        intent.putExtra("quantity","0");
        startActivity(intent);
    }



}