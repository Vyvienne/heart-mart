package com.example.shopping;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class cartAdapter extends RecyclerView.Adapter<cartAdapter.MyViewHolder2>{


    Context context2;
    static ArrayList<cartModel> cartmodelslist;

    public cartAdapter(Context context2, ArrayList<cartModel> cartmodelslist){
            this.context2 = context2;
            this.cartmodelslist = cartmodelslist;
    }


    @NonNull
    @Override
    public cartAdapter.MyViewHolder2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        LayoutInflater inflater = LayoutInflater.from(context2);
        View view = inflater.inflate(R.layout.cart_rv_row, parent,false);
        return new cartAdapter.MyViewHolder2(view);
    }

    @Override
    public void onBindViewHolder(@NonNull cartAdapter.MyViewHolder2 holder, int position) {
        holder.name.setText(cartmodelslist.get(position).getName());
        holder.qty.setText(cartmodelslist.get(position).getQty());
        holder.price.setText(cartmodelslist.get(position).getPrice());
        holder.img.setImageResource(cartmodelslist.get(position).getMainImage());
    }

    @Override
    public int getItemCount() {
        return cartmodelslist.size();
    }


    public class MyViewHolder2 extends RecyclerView.ViewHolder{

        ImageView img;
        TextView qty,price,name;
        ImageView delBtn;

        public MyViewHolder2 (@NonNull View itemView){
            super(itemView);
            name = itemView.findViewById(R.id.cItemName);
            img = itemView.findViewById(R.id.imageView3);
            qty = itemView.findViewById(R.id.Cqty);
            price = itemView.findViewById(R.id.price);
            delBtn = itemView.findViewById(R.id.delBtn);

            delBtn.setOnClickListener(new View.OnClickListener(){
                @Override
                public void onClick(View v) {
                    // get position
                    int pos = getAdapterPosition();
                    // check if item still exists
                    if(pos != RecyclerView.NO_POSITION){
                        cartModel clickedDataItem = cartmodelslist.get(pos);
                        cartmodelslist.remove(pos);
                        notifyItemRemoved(pos);
                        Toast.makeText(v.getContext(), "Removed " + clickedDataItem.getName(), Toast.LENGTH_SHORT).show();
                    }
                }
            });

        }



    }


}
