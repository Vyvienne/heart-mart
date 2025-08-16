package com.example.shopping;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class cartMenu extends AppCompatActivity {

    public static Activity cartMenu;
    ArrayList<cartModel> cartitemList = new ArrayList<>();

    TextView qtyCounter,itemName,subPrice,totalPrice;
    Switch switchBtn;

    // constant code for runtime permissions
    private static final int PERMISSION_REQUEST_CODE = 100;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart_menu);
        cartMenu = this;
        qtyCounter = findViewById(R.id.Cqty);
        itemName = findViewById(R.id.cItemName);
        subPrice = findViewById(R.id.price);
        totalPrice = findViewById(R.id.textView3);

        loadData();
        setupCartModel();
        showRecyclerView();
        calculateTotal();

        switchBtn = findViewById(R.id.switch1);
        switchBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (switchBtn.isChecked()) {
                    deliveryFee();
                    switchBtn.setText("I need delivery (3.7% service fee)");
                } else {
                    calculateTotal();
                    switchBtn.setText("No delivery");
                }
            }
        });

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

            if (checkSelfPermission(Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED){
                    String [] permissions = {Manifest.permission.WRITE_EXTERNAL_STORAGE};
                    requestPermissions(permissions, PERMISSION_REQUEST_CODE);
            }

        }

    }


    private void setupCartModel(){
        int position = 0;
        Intent intent = getIntent();
        int img = intent.getIntExtra("image",0);
        String name = intent.getStringExtra("itemname");
        String qty = intent.getStringExtra("quantity");
        String total = intent.getStringExtra("totalVal");

        cartitemList.add(position, new cartModel(img,name,qty,total));
        cartAdapter adapter = new cartAdapter(this, cartitemList);
        adapter.notifyItemInserted(position);
        //cartitemList.add(new cartModel(img,name,qty,total));

        if(qty.equals("0")){
            clearEmptyItems();
        }
    }

    private void clearEmptyItems(){
        int position = 0;
        cartAdapter adapter = new cartAdapter(this, cartitemList);
        cartitemList.remove(position);
        adapter.notifyItemRemoved(position);
        adapter.notifyItemRangeChanged(position,cartitemList.size());
    }

    private void showRecyclerView(){
        RecyclerView recyclerView = findViewById(R.id.cartRecyclerView);
        cartAdapter adapter = new cartAdapter(this, cartitemList);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        saveData();
    }

    public void saveData(){
        SharedPreferences sharedPreferences = getSharedPreferences("shared", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(cartitemList);
        editor.putString("task",json);
        editor.apply();
    }

    public void loadData(){
        SharedPreferences sharedPreferences = getSharedPreferences("shared", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("task", null);
        Type type = new TypeToken<ArrayList<cartModel>>() {}.getType();
        cartitemList = gson.fromJson(json,type);

        if (cartitemList == null){
            cartitemList = new ArrayList<>();
        }
    }



    public void clearCart(View view){
        //CLEAR THE SHARED PREFERENCES
        SharedPreferences preferences = getSharedPreferences("shared", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.clear();
        editor.commit();
        finish();
        Toast.makeText(getApplicationContext(),"Shopping cart is cleared.", Toast.LENGTH_SHORT).show();
    }

    public void calculateTotal(){

        double sum=0;
        for(int i=0;i<cartitemList.size();i++)
        {
            cartModel cartItems = cartitemList.get(i);
            String priceVal = cartItems.getPrice();
            int price = Integer.parseInt(priceVal);
            sum += price;
        }
        String total = String.format("%.2f", sum);
        totalPrice.setText(total+"");
    }



    public void deliveryFee(){
        String current = totalPrice.getText().toString();
        double subCurrent = Double.parseDouble(current);
        double deFee = 5 + (subCurrent * 0.037);
        double withDe = subCurrent + deFee;
        String total = String.format("%.2f", withDe);
        totalPrice.setText(total+"");
    }


    public void confirmation(View view){

        AlertDialog.Builder myAlertBuilder = new AlertDialog.Builder(this);
        myAlertBuilder.setTitle("Confirmation");
        SharedPreferences sh = getSharedPreferences("profilePg", MODE_PRIVATE);
        String address = sh.getString("addressUser", "");
        String currentName = sh.getString("nameUser","");

        if (address.equals("") || currentName.equals("")){
            saveData();
            Toast.makeText(this,"Please fill in user details!",Toast.LENGTH_LONG).show();
            finish();
            iteminfo.iteminfo.finish();
            Intent intent = new Intent(this, userprofile.class);
            startActivity(intent);

        }

        else{

            String deliver = "No";
            if (switchBtn.isChecked()){
                deliver = "Yes";
            }
            myAlertBuilder.setMessage("Please confirm your order before proceeding. \n \nYour name: \n" +
                    currentName + "\n \nYour address: \n" + address + "\n \nDelivery: " + deliver);

            myAlertBuilder.setPositiveButton("Confirm Order", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    invoice();
                }
            });

            myAlertBuilder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {

                }
            });
            myAlertBuilder.show();
        }

    }


    public void invoice(){

        try {
            Document iDoc = new Document();
            String fileName = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(System.currentTimeMillis());
            String filePath = Environment.getExternalStorageDirectory() + "/" + "HeartMart invoice " + fileName + ".pdf";
            PdfWriter.getInstance(iDoc, new FileOutputStream(filePath));

            iDoc.open();

            //ENTER THE RECIPE HERE
            SharedPreferences sh = getSharedPreferences("profilePg", MODE_PRIVATE);
            String currentName = sh.getString("nameUser","");
            iDoc.add(new Paragraph("Customer name: " + currentName));

            String title = "Invoice: \n \n \n ";
            iDoc.add(new Paragraph(title));

            // Table
            PdfPTable table = new PdfPTable(3);

            PdfPCell cell1 = new PdfPCell(new Phrase("Item Name"));
            PdfPCell cell2 = new PdfPCell(new Phrase("Quantity"));
            PdfPCell cell3 = new PdfPCell(new Phrase("Subtotal (RM)"));

            table.addCell(cell1);
            table.addCell(cell2);
            table.addCell(cell3);

            for (int i = 0; i < cartitemList.size(); i++){

                cartModel cartItems = cartitemList.get(i);
                String pdfItem = cartItems.getName();
                String pdfQty = cartItems.getQty();
                String subTotal = cartItems.getPrice();

                PdfPCell cell4 = new PdfPCell(new Paragraph(pdfItem));
                PdfPCell cell5 = new PdfPCell(new Paragraph(pdfQty));
                PdfPCell cell6 = new PdfPCell(new Paragraph(subTotal));

                table.addCell(cell4);
                table.addCell(cell5);
                table.addCell(cell6);
            }

            iDoc.add(table);

            switchBtn = findViewById(R.id.switch1);

                    if (switchBtn.isChecked()) {
                        //DELIVERY IS ON
                        String address = sh.getString("addressUser", "");
                        String priceTotal = totalPrice.getText().toString();
                        iDoc.add(new Paragraph("\n \n Address: \n" + address));
                        iDoc.add(new Paragraph("\n \n Delivery fee (3.7%) is included"));
                        iDoc.add(new Paragraph("\nGrant total: RM " + priceTotal));

                    } else {
                        //NO DELIVERY
                        String priceTotal = totalPrice.getText().toString();
                        iDoc.add(new Paragraph("No delivery fee is counted"));
                        iDoc.add(new Paragraph("\nGrant total: RM " + priceTotal));

                    }

            iDoc.close();

            finish();

            Toast.makeText(this,"Invoice generated." + filePath ,Toast.LENGTH_SHORT).show();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}