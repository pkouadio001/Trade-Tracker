package com.pemson.tradetracker;

import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.Objects;


public class ChartFragment extends Fragment {

    PieChart pieChart;
    MyDatabaseHelper myDB;
    ArrayList<String> symbol;
    ArrayList<Double> buyP, sellP, duration, mProfit;
    static double countN, countP, total, gainLoss;
    TextView gainL, totalCount;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_chart, container, false);
        pieChart = view.findViewById(R.id.pieChart);
        gainL = view.findViewById(R.id.gainLossTV);
        totalCount = view.findViewById(R.id.totalTrade);
        myDB = new MyDatabaseHelper(getContext());
        symbol = new ArrayList<>();
        buyP = new ArrayList<>();
        sellP = new ArrayList<>();
        duration = new ArrayList<>();
        mProfit = new ArrayList<>();
        countN = 0;
        countP = 0;
        readDataInArrays();
        total = symbol.size();
        setupPieChart();


        return view;
    }

    private void setupPieChart() {

        // Toast.makeText(this, "No data" + tot, Toast.LENGTH_SHORT).show();
        // Create a list of PieEntry objects representing the slices of the pie chart

        double win = getPercentageP();
        double loss = getPercentageN();

        ArrayList<PieEntry> entries = new ArrayList<>();
        if (win > 0) entries.add(new PieEntry((float) win, "Win"));
        if (loss > 0) entries.add(new PieEntry((float) loss, "Lose"));

        pieChart.getDescription().setEnabled(false);

        PieDataSet dataSet = getPieDataSet(entries);

        if (gainLoss < 1) {
            gainL.setTextColor(Color.RED);
        } else {
            gainL.setTextColor(Color.GREEN);
        }
        gainL.setText(String.valueOf(gainLoss));
        totalCount.setText(String.valueOf(countN + countP));
        PieData data = new PieData(dataSet);

        pieChart.setData(data);
        pieChart.notifyDataSetChanged(); // important
        pieChart.invalidate();

    }


    public static double getPercentageP(){

        return (countP / total) * 100;
    }

    public static double getPercentageN(){

        return (countN / total) * 100;
    }


    private @NonNull PieDataSet getPieDataSet(ArrayList<PieEntry> entries) {

       // Integer verdigris = ContextCompat.getColor(getContext(), R.color.verdigris);
        Integer lightGreen = ContextCompat.getColor(getContext(), R.color.light_green);
        ArrayList<Integer> colors = new ArrayList<>();
        colors.add(lightGreen);
        colors.add(Color.RED);

        // Change legend text color and size

        Legend legend = pieChart.getLegend();
        legend.setTextColor(Color.WHITE);
        legend.setTextSize(14f);
        // Create a PieDataSet with the entries and set the label
        PieDataSet dataSet = new PieDataSet(entries, "Categories");
        dataSet.setColors(colors);
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(14f);
        return dataSet;
    }

    void readDataInArrays(){
        countN = 0;
        countP = 0;
        total = 0;
        gainLoss = 0;
        Cursor cursor = myDB.readAllData();
        if(cursor.getCount() == 0){
            Toast.makeText(getContext(), "No data", Toast.LENGTH_SHORT).show();
        }
        else{
            while(cursor.moveToNext()){
                symbol.add(cursor.getString(1));
                buyP.add(cursor.getDouble(2));
                sellP.add(cursor.getDouble(3));
                duration.add(cursor.getDouble(4));
                mProfit.add(cursor.getDouble(5));
                gainLoss = gainLoss + cursor.getInt(5);;
                if(cursor.getInt(5) < 0){
                    countN++;
                }
                else{
                    countP++;
                }
            }
        }
    }


}