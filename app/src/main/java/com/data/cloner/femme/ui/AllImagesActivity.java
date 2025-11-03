package com.data.cloner.femme.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;

import com.data.cloner.femme.Adapters.Adapter;
import com.data.cloner.femme.Adapters.AdapterForAllImages;
import com.data.cloner.femme.Constant.Constant;
import com.data.cloner.femme.ItemClickListener;
import com.data.cloner.femme.R;
import com.data.cloner.femme.favorite.AppPreference;
import com.data.cloner.femme.favorite.PreferenceManagers;

public class AllImagesActivity extends AppCompatActivity {
    //AllImagesAdapter allImagesAdapter;
    AdapterForAllImages adapter;
    RecyclerView recyclerView;
    ItemClickListener itemClickListener;
    AppPreference appPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_images);
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("MyPref", 0);
        PreferenceManagers preferenceManager = new PreferenceManagers(sharedPreferences);
        appPreferences = new AppPreference(preferenceManager);
        recyclerView = findViewById(R.id.recyclerAllImages);

        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(this, 2);

        recyclerView.setLayoutManager(mLayoutManager);
        Intent intent = getIntent();
        String categoryName = intent.getStringExtra("simple");
        Log.i("category", "category we got is :" + categoryName);


        switch (categoryName) {
            case "Simple Design":
                adapter = new AdapterForAllImages(this, Constant.simpleMehndi, appPreferences, "Simple Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Unique and Elegant":
                adapter = new AdapterForAllImages(this, Constant.uniqueMehndi, appPreferences, "Unique and Elegant", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Bridal Design":
                adapter = new AdapterForAllImages(this, Constant.bridalMehndi, appPreferences, "Bridal Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Front Hand":
                adapter = new AdapterForAllImages(this, Constant.frontMehndi, appPreferences, "Front Hand", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Back Hand":
                adapter = new AdapterForAllImages(this, Constant.backMehndi, appPreferences, "Back Hand", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Gol Tikki":
                adapter = new AdapterForAllImages(this, Constant.tikkiMehndi, appPreferences, "Gol Tikki", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Foot Design":
                adapter = new AdapterForAllImages(this, Constant.footMehndi, appPreferences, "Foot Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Finger Design":
                adapter = new AdapterForAllImages(this, Constant.fingerMehndi, appPreferences, "Finger Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Short Hair":
                adapter = new AdapterForAllImages(this, Constant.shortHair, appPreferences, "Short Hair", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Long Hair":
                adapter = new AdapterForAllImages(this, Constant.longHair, appPreferences, "Long Hair", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Party Hair":
                adapter = new AdapterForAllImages(this, Constant.partyHair, appPreferences, "Party Hair", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Eazy Hair":
                adapter = new AdapterForAllImages(this, Constant.eazyHair, appPreferences, "Eazy Hair", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "School Hair":
                adapter = new AdapterForAllImages(this, Constant.schoolHair, appPreferences, "School Hair", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Work Hair":
                adapter = new AdapterForAllImages(this, Constant.workHair, appPreferences, "Work Hair", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Bridal Hair":
                adapter = new AdapterForAllImages(this, Constant.bridalHair, appPreferences, "Bridal Hair", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Wedding Dress":
                adapter = new AdapterForAllImages(this, Constant.weddingCloth, appPreferences, "Wedding Dress", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Trouser Design":
                adapter = new AdapterForAllImages(this, Constant.trouser, appPreferences, "Trouser Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Formal Dress":
                adapter = new AdapterForAllImages(this, Constant.foral, appPreferences, "Formal Dress", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Kurti Design":
                adapter = new AdapterForAllImages(this, Constant.kurti, appPreferences, "Kurti Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Long Dress":
                adapter = new AdapterForAllImages(this, Constant.longClothes, appPreferences, "Long Dress", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Gown Design":
                adapter = new AdapterForAllImages(this, Constant.gown, appPreferences, "Gown Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Kid Dress Design":
                adapter = new AdapterForAllImages(this, Constant.kids, appPreferences, "Kid Dress Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Neck Design":
                adapter = new AdapterForAllImages(this, Constant.neck, appPreferences, "Neck Design", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
            case "Sleeves":
                adapter = new AdapterForAllImages(this, Constant.sleeves, appPreferences, "Sleeves", itemClickListener);
                recyclerView.setAdapter(adapter);
                break;
        }
    }
}