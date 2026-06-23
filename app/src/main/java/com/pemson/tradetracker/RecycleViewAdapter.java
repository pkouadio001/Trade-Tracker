package com.pemson.tradetracker;

import static android.provider.Settings.System.getString;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Objects;


public class RecycleViewAdapter extends RecyclerView.Adapter<RecycleViewAdapter.MyViewHolder> {

    Context context;
    ;
    private static final String TABLE_NAME = "my_trade";
    private ArrayList <String> symbol;
    private ArrayList <Double> buyP, sellP,duration, mProfit;




    public RecycleViewAdapter(ArrayList<String> symbol,ArrayList<Double> bPrice, ArrayList<Double> sPrice, ArrayList<Double>  duration, ArrayList<Double>  mProfit, Context context) {
        this.symbol = symbol;
        this.buyP = bPrice;
        this.sellP =sPrice;
        this.duration = duration;
        this.context = context;
        this.mProfit = mProfit;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.one_line_trade,parent,false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, @SuppressLint("RecyclerView") int position) {

        Dialog deleteDialog = new Dialog(context);
        deleteDialog.setContentView(R.layout.delete_layout);
        Objects.requireNonNull(deleteDialog.getWindow()).setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        deleteDialog.getWindow().setBackgroundDrawable(AppCompatResources.getDrawable(context, R.drawable.dialog_cust));
        deleteDialog.setCancelable(false);

        Button btn_yes = deleteDialog.findViewById(R.id.button_yes);
        Button btn_no = deleteDialog.findViewById(R.id.button_no);
        TextView textView = deleteDialog.findViewById(R.id.textView4);

        btn_yes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int position = holder.getAdapterPosition();
                try{
                    MyDatabaseHelper myDB = new MyDatabaseHelper(context);
                    myDB.deleteTrade(symbol.get(position), mProfit.get(position));
                    symbol.remove(position);
                    buyP.remove(position);
                    sellP.remove(position);
                    duration.remove(position);
                    mProfit.remove(position);
                    notifyItemRemoved(position);
                    deleteDialog.dismiss();
                }
                catch (Exception e){
                    Toast.makeText(context, "Try again", Toast.LENGTH_SHORT).show();
                    deleteDialog.dismiss();
                }
            }
        });

        btn_no.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteDialog.dismiss();
            }
        });
        String p;

        holder.symbol.setText(String.valueOf(symbol.get(position)));
        holder.buy_price.setText(String.valueOf( buyP.get(position)));
        holder.sell_price.setText(String.valueOf(sellP.get(position)));
        holder.duration.setText(String.valueOf(duration.get(position)));
        holder.duration.setText(String.valueOf(duration.get(position)));
        holder.pft.setText(String.valueOf(mProfit.get(position)));
        holder.parentLayout.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View view) {
                try{
                    int position = holder.getAdapterPosition();

                    textView.setText("Delete "+ symbol.get(position) + " with a profit of $" + mProfit.get(position) + " ?");
                    deleteDialog.show();

                }
                catch (Exception e){
                    Toast.makeText(view.getContext(), "failed", Toast.LENGTH_SHORT).show();
                }

                return false;
            }


        });
        if(mProfit.get(position) < 0){
            holder.pft.setTextColor(Color.RED);
        }
        else{
            holder.pft.setTextColor(Color.GREEN);
        }

    }

    @Override
    public int getItemCount() {
        return symbol.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder{
        TextView symbol;
        TextView buy_price;
        TextView sell_price;
        TextView duration;
        TextView pft;
        ConstraintLayout parentLayout;


        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            symbol = itemView.findViewById(R.id.textView27);
            buy_price = itemView.findViewById(R.id.textView26);
            sell_price = itemView.findViewById(R.id.textView25);
            duration = itemView.findViewById(R.id.textView23);
            pft = itemView.findViewById(R.id.textView24);
            parentLayout = itemView.findViewById(R.id.oneLine);

        }
    }


}

