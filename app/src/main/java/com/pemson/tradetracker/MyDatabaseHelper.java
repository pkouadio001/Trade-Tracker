package com.pemson.tradetracker;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class MyDatabaseHelper extends SQLiteOpenHelper {

    private final Context context;

    private static final String DATABASE_NAME = "TradeTracker.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "my_trade";
    private static final String COLUMN_ID = "id";

    private static final String COLUMN_SYMBOL = "stock_symbol";
    private static final String COLUMN_BUY = "buy_price";
    private static final String COLUMN_SELL = "sell_price";
    private static final String COLUMN_DURATION = "duration";
    private static final String COLUMN_PROFIT = "profit";


    public MyDatabaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String query = "CREATE TABLE " + TABLE_NAME +
                " (" + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_SYMBOL + " TEXT, " +
                COLUMN_BUY + " DOUBLE, " +
                COLUMN_SELL + " DOUBLE, " +
                COLUMN_DURATION + " DOUBLE, " +
                COLUMN_PROFIT + " DOUBLE);";
        db.execSQL(query);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);

    }

    void addTrade(String stock_symbol, double buy_price, double sell_price, double duration, double profit) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUMN_SYMBOL, stock_symbol);
        cv.put(COLUMN_BUY, buy_price);
        cv.put(COLUMN_SELL, sell_price);
        cv.put(COLUMN_DURATION, duration);
        cv.put(COLUMN_PROFIT, profit);

        long result = db.insert(TABLE_NAME, null, cv);
        if (result == -1) {
            Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(context, "Added successfully", Toast.LENGTH_SHORT).show();
        }


    }

    void deleteTrade(String stock_symbol, double profit) {
        SQLiteDatabase db = this.getWritableDatabase();

        try {
            int result = db.delete(
                    TABLE_NAME,
                    COLUMN_SYMBOL + " = ? AND " + COLUMN_PROFIT + " = ?",
                    new String[]{stock_symbol, String.valueOf(profit)}
            );

            if (result == 0) {
                Toast.makeText(context, "No matching trade found", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Deleted successfully", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Toast.makeText(context, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
        } finally {
            db.close();
        }
    }

    Cursor readAllData() {
        String query = "SELECT * FROM " + TABLE_NAME;
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = null;
        if (db != null) {
            cursor = db.rawQuery(query, null);
        }
        return cursor;

    }

}
