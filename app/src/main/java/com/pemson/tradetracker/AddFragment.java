package com.pemson.tradetracker;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddFragment extends Fragment {

    private EditText et_Symbol;
    private EditText et_Buy;
    private EditText et_Sell;
    private EditText et_Duration;
    MyDatabaseHelper myDB;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_add, container, false);
        Button validate = view.findViewById(R.id.validateButton);
        et_Symbol = view.findViewById(R.id.symbolET);
        et_Buy = view.findViewById(R.id.boughtET);
        et_Sell = view.findViewById(R.id.soldET);
        et_Duration = view.findViewById(R.id.durationET);
        myDB = new MyDatabaseHelper(getContext());

        validate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(et_Symbol.getText().toString().trim().isEmpty()
                        || et_Buy.getText().toString().trim().isEmpty()
                        || et_Sell.getText().toString().trim().isEmpty()
                        || et_Duration.getText().toString().trim().isEmpty()) {
                    Toast.makeText(getContext(), "Wrong Input", Toast.LENGTH_SHORT).show();
                    reset();
                }
                else{
                    String input1 = et_Buy.getText().toString().trim();
                    String input2 = et_Sell.getText().toString().trim();
                    String input3 = et_Duration.getText().toString().trim();
                    try{
                        double buyPrice = Double.parseDouble(input1);
                        double soldPrice = Double.parseDouble(input2);
                        double duration = Double.parseDouble(input3);

                        String symbol = et_Symbol.getText().toString();
                        double profit = isProfit(buyPrice,soldPrice);


                        myDB.addTrade(symbol,buyPrice,soldPrice,duration, profit);
                        reset();;

                    } catch (NumberFormatException e){
                        reset();
                    }
                }

            }
        });
        // Inflate the layout for this fragment
        return view;
    }
    private double isProfit(double buy, double sell){

        return (sell - buy);
    }
    private void reset(){
        et_Buy.setText(null);
        et_Sell.setText(null);
        et_Duration.setText(null);
        et_Symbol.setText(null);
    }

}