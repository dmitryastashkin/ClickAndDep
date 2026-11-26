package com.example.test261119;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.test261119.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    int count = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.btnInc.setOnClickListener(new CounterListener(binding.tvCounter, true, binding.btnInc));
//        binding.btnDec.setOnClickListener(new CounterListener(binding.tvCounter, false, binding.btnDec));
        binding.btnDep10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CounterListener.deposit(10, binding.getRoot(), binding.tvCounter);
            }
        });
        binding.btnDepAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CounterListener.count -= 10;
                CounterListener.deposit(CounterListener.count, binding.getRoot(), binding.tvCounter);
            }
        });
        Log.d("MainActivity", "Стартанул onCreate");
    }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d("MainActivity", "Стартанул onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("MainActivity", "Стартанул onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("MainActivity", "Стартанул onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("MainActivity", "Стартанул onDestroy");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d("MainActivity", "Стартанул onRestart");
    }
}