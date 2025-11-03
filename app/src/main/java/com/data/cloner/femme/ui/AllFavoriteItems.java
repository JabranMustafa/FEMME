package com.data.cloner.femme.ui;

import static com.data.cloner.femme.Constant.Constant.getMyQuoteItem;
import static com.data.cloner.femme.Constant.Constant.lastIndex;
import static com.data.cloner.femme.ui.DetailActivity.EXTRA_DRAWABLE_ID;
import static com.data.cloner.femme.ui.DetailActivity.LIST_NAME;
import static com.data.cloner.femme.ui.DetailActivity.start;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;

import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.data.cloner.femme.Adapters.Adapter;
import com.data.cloner.femme.Constant.Constant;
import com.data.cloner.femme.ItemClickListener;
import com.data.cloner.femme.Model.Model;
import com.data.cloner.femme.R;
import com.data.cloner.femme.favorite.AppPreference;
import com.data.cloner.femme.favorite.PreferenceManagers;

import java.util.ArrayList;

public class AllFavoriteItems extends AppCompatActivity {
    private RecyclerView recyclerView;
    private TextView noFavtsTV;
    Adapter adapter;
    AppPreference appPreferences;
    ArrayList<Model> modelArrayList;
    private int currentIndex;
   ImageView imageView;
    ItemClickListener itemClickListener;
    static String listName;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_all_favorite_items);
        recyclerView = findViewById(R.id.recycler_view);
        noFavtsTV = findViewById(R.id.no_favt_text);
        imageView=findViewById(R.id.imageView2);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AllFavoriteItems.this,MainActivity.class);
                startActivity(intent);
            }
        });
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("MyPref", 0);
        PreferenceManagers preferenceManager = new PreferenceManagers(sharedPreferences);
        appPreferences = new AppPreference(preferenceManager);

        itemClickListener=new ItemClickListener() {
            @Override
            public void onClick(int position, String value) {

                switch (value) {
                    case "Simple Design":
                    case "Unique and Elegant":
                    case "Bridal Design":
                    case "Front Hand":
                    case "Back Hand":
                    case "Gol Tikki":
                    case "Foot Design":
                    case "Finger Design":
                    case "Short Hair":
                    case "Long Hair":
                    case "Party Hair":
                    case "Eazy Hair":
                    case "School Hair":
                    case "Work Hair":
                    case "Bridal Hair":
                    case "Wedding Dress":
                    case "Trouser Design":
                    case "Formal Dress":
                    case "Kurti Design":
                    case "Long Dress":
                    case "Gown Design":
                    case "Kid Dress Design":
                    case "Neck Design":
                    case "Sleeves":
                    case "Simple":
                    case "Wedding":
                    case "Summer":
                    case "Festival":
                    case "Manicure":
                    case "Eye makeup":
                    case "Face makeup":
                    case "Lip makeup":
                        Intent intent = new Intent(AllFavoriteItems.this, AllImagesActivity.class);
                        intent.putExtra("simple", value);
                     startActivity(intent);
                        break;
                    default:
                      DetailActivity.start(AllFavoriteItems.this,position, listName);


                        break;
                }

            }

        /*    @Override
            public void onClick2(int position, String listName) {
                DetailActivity.start(AllFavoriteItems.this, position, listName);
            }*/
        };
        modelArrayList = appPreferences.getFavouriteCardList();
        adapter = new Adapter( this,(ArrayList<Model>) modelArrayList, appPreferences,itemClickListener);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));

        fetchData();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void fetchData() {

        if (modelArrayList != null && modelArrayList.size() > 0) {
            showNoFavtText(false);
            recyclerView.setAdapter(adapter);
            adapter.notifyDataSetChanged();
        }
        else {
            showNoFavtText(true);
        }
    }

    private void showNoFavtText(boolean show) {
        noFavtsTV.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerView.setVisibility(show ? View.GONE : View.VISIBLE);
    }
}
