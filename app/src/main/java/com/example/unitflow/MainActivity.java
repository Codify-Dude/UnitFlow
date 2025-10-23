package com.example.unitflow;

import android.os.Bundle;



import androidx.appcompat.app.AppCompatActivity;



import androidx.core.splashscreen.SplashScreen;

import com.example.unitflow.databinding.ActivityMainBinding;


public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SplashScreen splashScreen = SplashScreen.installSplashScreen(this);

        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

    }


}