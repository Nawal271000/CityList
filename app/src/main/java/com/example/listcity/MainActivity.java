package com.example.listcity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;

    ArrayList<String>  dataList;

    EditText cityInput;

    Button addCity, deleteCity;

    int pos = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        cityList = findViewById(R.id.city_list);
        addCity = findViewById(R.id.add_city);
        deleteCity = findViewById(R.id.delete_city);
        cityInput = findViewById(R.id.city_input);


        String []cities = {"Edmonton" ,"Vancouver", "Moscow", "Sydney", "Berlin", "Vienna", "Tokyo", "Beijing", "New Delhi", "Osaka" };

        dataList = new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter = new ArrayAdapter<>( this, R.layout.content, dataList);
        cityList.setAdapter(cityAdapter);

        cityList.setOnItemClickListener((parent,view,position,id)->{pos = position;});

        addCity.setOnClickListener(v ->{
            String cityName = cityInput.getText().toString().trim();
            if(!cityName.isEmpty()){
                dataList.add(cityName);
                cityAdapter.notifyDataSetChanged();
                cityInput.setText("");
            }
        });

        deleteCity.setOnClickListener(v ->{
            if(pos != -1){
                dataList.remove(pos);
                cityAdapter.notifyDataSetChanged();
                pos = -1;
            }
        });

//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
    }
}