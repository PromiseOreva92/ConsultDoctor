package com.example.consultdoctor;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ResultActivity extends AppCompatActivity {

    TextView result,back;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }
        setContentView(R.layout.activity_result);
        result = findViewById(R.id.result);
        back = findViewById(R.id.back);

        Intent intent = getIntent();
        String malariaValue = intent.getStringExtra("malariaProbability");
        String typhoidValue = intent.getStringExtra("typhoidProbability");

        String result_statement = "Based on the questions you answered you might have a"+ malariaValue + " malaria and "+typhoidValue+" typhoid Fever Please see a doctor for proper diagnosis and treatment";
        result.setText(result_statement);
        saveToDB(malariaValue,typhoidValue);

        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ResultActivity.this,HomeActivity.class);
                startActivity(intent);
            }
        });



    }

    private void saveToDB(String malaria,String typhoid) {
        SQLiteDatabase database = new SampleSQLiteDBHelper(this).getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(SampleSQLiteDBHelper.RESULT, "Malaria Result: "+malaria+", Typhoid Result: "+typhoid);
        // Create a SimpleDateFormat object with the desired format
        SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm dd-MM-yyyy");
        // Get the current date and time
        Date currentDate = new Date();
        // Format the current date and time using the SimpleDateFormat
        String formattedDate = dateFormat.format(currentDate);
        values.put(SampleSQLiteDBHelper.CREATED_AT, ""+formattedDate);
        double randomDouble = Math.random();
        // Convert the random double to an integer in a desired range
        int min = 1000;  // Minimum value
        int max = 9999;  // Maximum value
        int rangeRandom = (int) ((max - min + 1) * randomDouble) + min;
        values.put(SampleSQLiteDBHelper.LOG,"dgn-"+rangeRandom);
        long newRowId = database.insert(SampleSQLiteDBHelper.TABLE_NAME, null, values);
        Toast.makeText(this, "The new Row Id is " + newRowId, Toast.LENGTH_LONG).show();
    }
}