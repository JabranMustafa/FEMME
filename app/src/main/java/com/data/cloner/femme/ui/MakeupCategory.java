package com.data.cloner.femme.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import com.data.cloner.femme.R;

public class MakeupCategory extends AppCompatActivity {
     ConstraintLayout eyeMakeup,faceMakeup,festivalMakeup,lipMakeup,manicure,simpleMakeup,summerMakeup,weddingMakeup;
    ImageView imageView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_makeup_category);
        eyeMakeup=findViewById(R.id.eyeMakeup);
        faceMakeup=findViewById(R.id.faceMakeup);
        festivalMakeup=findViewById(R.id.festival);
        imageView=findViewById(R.id.imageView5);

        lipMakeup=findViewById(R.id.lipMakeup);
        manicure=findViewById(R.id.manicur);
        simpleMakeup=findViewById(R.id.simpleMakeup);
        summerMakeup=findViewById(R.id.summerMakeup);
        weddingMakeup=findViewById(R.id.weddingMakeup);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this, MainActivity.class);
                startActivity(intent);
            }
        });
        lipMakeup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this, SubMakeupCategory.class);
                intent.putExtra("lip","lip");
                startActivity(intent);
            }
        });
        eyeMakeup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this,SubMakeupCategory.class);
                intent.putExtra("eye","eye");
                startActivity(intent);
            }
        });
        faceMakeup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this,SubMakeupCategory.class);
                intent.putExtra("face","face");
                startActivity(intent);
            }
        });
        weddingMakeup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this, DetailActivityForMakeup.class);
                intent.putExtra("wMakeup","wMakeup");
                startActivity(intent);
            }
        });
        summerMakeup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this,DetailActivityForMakeup.class);
                intent.putExtra("summerMakeup","summerMakeup");
                startActivity(intent);
            }
        });
        simpleMakeup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this,DetailActivityForMakeup.class);
                intent.putExtra("simpleMakeup","simpleMakeup");
                startActivity(intent);
            }
        });
        manicure.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this,DetailActivityForMakeup.class);
                intent.putExtra("manicure","manicure");
                startActivity(intent);
            }
        });
        festivalMakeup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MakeupCategory.this,DetailActivityForMakeup.class);
                intent.putExtra("festivalMakeup","festivalMakeup");
                startActivity(intent);
            }
        });
    }
}