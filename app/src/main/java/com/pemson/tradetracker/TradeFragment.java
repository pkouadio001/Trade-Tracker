package com.pemson.tradetracker;

import android.app.Dialog;
import android.database.Cursor;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.Objects;


public class TradeFragment extends Fragment {



    MyDatabaseHelper myDB;
    ArrayList<String> symbol;
    ArrayList<Double> buyP, sellP, duration, mProfit;
    static double countN, countP, total, gainLoss;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_trade, container, false);

        //Instruction



        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        myDB = new MyDatabaseHelper(getContext());
        symbol = new ArrayList<>();
        buyP = new ArrayList<>();
        sellP = new ArrayList<>();
        duration = new ArrayList<>();
        mProfit = new ArrayList<>();

        storeDataInArrays();

        total = symbol.size();
        RecyclerView.Adapter<RecycleViewAdapter.MyViewHolder> mAdapter =
                new RecycleViewAdapter(symbol, buyP, sellP, duration, mProfit, getContext());
        recyclerView.setAdapter(mAdapter);

        return view;
    }

    void storeDataInArrays() {
        countN = 0;
        countP = 0;
        total = 0;
        gainLoss = 0;
        Cursor cursor = myDB.readAllData();
        if (cursor.getCount() == 0) {
            Toast.makeText(getContext(), "No data", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                symbol.add(cursor.getString(1));
                buyP.add(cursor.getDouble(2));
                sellP.add(cursor.getDouble(3));
                duration.add(cursor.getDouble(4));
                mProfit.add(cursor.getDouble(5));
                gainLoss = gainLoss + cursor.getDouble(5);
                if (cursor.getInt(5) < 0) {
                    countN++;
                } else {
                    countP++;
                }
            }
        }
    }


}