package com.example.shopping;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RVadapter extends RecyclerView.Adapter <RVadapter.MyViewHolder> {

    Context context;
    ArrayList<shopitems> shopitemList;

    public RVadapter(Context context, ArrayList<shopitems> shopitemList){
        this.context = context;
        this.shopitemList = shopitemList;
    }

    @NonNull
    @Override
    public RVadapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        //CREATE LAYOUT AND DISPLAY ROWS

        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.recycler_view_row,parent,false);

        return new RVadapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RVadapter.MyViewHolder holder, @SuppressLint("RecyclerView") int position) {
        //ASSIGN VALUE TO ROWS WHEN THE ITEMS IS SCROLLED BACK TO SCREEN
        //WHICH WOULD BE DEPENDENT ON POSITION OF RECYCLER VIEW

        holder.item.setText(shopitemList.get(position).getItemname());
        holder.price.setText(shopitemList.get(position).getItemprice());
        holder.imageView.setImageResource(shopitemList.get(position).getImage());

        holder.mainLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context, iteminfo.class);
                intent.putExtra("itemname",shopitemList.get(position).getItemname());
                intent.putExtra("itemprice",shopitemList.get(position).getItemprice());
                intent.putExtra("itemImage",shopitemList.get(position).getImage());
                intent.putExtra("qtyprice",shopitemList.get(position).getQtyPrice());
                context.startActivity(intent);

            }
        });

    }

    @Override
    public int getItemCount() {
        //NUMBER OF ITEMS TO BE DISPLAYED
        return shopitemList.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{
        //GRAB VIEW FROM recycler_view_row LAYOUT, AND ASSIGN THEM TO VARIABLES

        ImageView imageView;
        TextView item, price;
        ConstraintLayout mainLayout;


        public MyViewHolder(@NonNull View itemView) {

            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
            item = itemView.findViewById(R.id.textView1);
            price = itemView.findViewById(R.id.textView2);
            mainLayout = itemView.findViewById(R.id.mainLayout);


        }

    }

}
