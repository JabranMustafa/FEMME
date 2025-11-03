package com.data.cloner.femme.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.data.cloner.femme.Adapters.Adapter;
import com.data.cloner.femme.ItemClickListener;
import com.data.cloner.femme.Model.Model;
import com.data.cloner.femme.R;
import com.data.cloner.femme.favorite.AppPreference;
import com.data.cloner.femme.favorite.PreferenceManagers;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity {
    Adapter adapter;
    RecyclerView recyclerView;
    ArrayList<Model> mehndiCategory = new ArrayList<>();
    ArrayList<Model> hairCategory = new ArrayList<>();
    ArrayList<Model> clothCategory = new ArrayList<>();
    ArrayList<Model> makeupCategory = new ArrayList<>();
    ItemClickListener itemClickListener;
    AppPreference appPreferences;
    ImageView imageView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category);
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("MyPref", 0);
        PreferenceManagers preferenceManager = new PreferenceManagers(sharedPreferences);
        appPreferences = new AppPreference(preferenceManager);
        recyclerView = findViewById(R.id.recyclerCategory);
        Intent intent = getIntent();
        String mehndi = intent.getStringExtra("mehndi");
        String hair = intent.getStringExtra("hair");
        String cloth = intent.getStringExtra("cloth");
        String makeup = intent.getStringExtra("makeup");
        imageView=findViewById(R.id.imageView2);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(CategoryActivity.this,MainActivity.class);
                startActivity(intent1);
            }
        });
        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(this, 2);
        itemClickListener=new ItemClickListener() {
            @Override
            public void onClick(int position, String value) {
                Intent intent = new Intent(CategoryActivity.this, AllImagesActivity.class);
                intent.putExtra("simple",value);
                startActivity(intent);
//                Toast.makeText(view.getContext(), "position we got is :" + modelArrayList.get(position).getCategoryName(), Toast.LENGTH_SHORT).show();

                // Display toast

            }

         /*   @Override
            public void onClick2(int position, String listName) {
                Toast.makeText(CategoryActivity.this, "listname we got is :" + listName, Toast.LENGTH_SHORT).show();
               DetailActivity.start(CategoryActivity.this, position, listName);
            }*/
        };
        recyclerView.setLayoutManager(mLayoutManager);
        mehndiCategory.add(new Model("Simple Design", R.drawable.sm1));
        mehndiCategory.add(new Model("Unique and Elegant", R.drawable.ue1));
        mehndiCategory.add(new Model("Bridal Design", R.drawable.bm1));
        mehndiCategory.add(new Model("Front Hand", R.drawable.fh1));
        mehndiCategory.add(new Model("Back Hand", R.drawable.bh1));
        mehndiCategory.add(new Model("Gol Tikki", R.drawable.gol1));
        mehndiCategory.add(new Model("Foot Design", R.drawable.fmd1));
        mehndiCategory.add(new Model("Finger Design", R.drawable.fm1));
        hairCategory.add(new Model("Short Hair", R.drawable.s1));
        hairCategory.add(new Model("Long Hair", R.drawable.l1));
        hairCategory.add(new Model("Party Hair", R.drawable.p1));
        hairCategory.add(new Model("Eazy Hair", R.drawable.e1));
        hairCategory.add(new Model("School Hair", R.drawable.sh1));
        hairCategory.add(new Model("Work Hair", R.drawable.work1));
        hairCategory.add(new Model("Bridal Hair", R.drawable.br1));
        clothCategory.add(new Model("Wedding Dress", R.drawable.weddingm));
        clothCategory.add(new Model("Trouser Design", R.drawable.trouserm));
        clothCategory.add(new Model("Formal Dress", R.drawable.formalm));
        clothCategory.add(new Model("Kurti Design", R.drawable.kurtim));
        clothCategory.add(new Model("Long Dress", R.drawable.longm));
        clothCategory.add(new Model("Gown Design", R.drawable.gown));
        clothCategory.add(new Model("Kid Dress Design", R.drawable.kidm));
        clothCategory.add(new Model("Neck Design", R.drawable.neckm));
        clothCategory.add(new Model("Sleeves", R.drawable.sleeves1));
        makeupCategory.add(new Model("Simple", R.drawable.ic_launcher_background));
        makeupCategory.add(new Model("Wedding", R.drawable.ic_launcher_background));
        makeupCategory.add(new Model("Summer", R.drawable.ic_launcher_background));
        makeupCategory.add(new Model("Festival", R.drawable.ic_launcher_background));
        makeupCategory.add(new Model("Manicure", R.drawable.ic_launcher_background));
        makeupCategory.add(new Model("Eye makeup", R.drawable.ic_launcher_background));
        makeupCategory.add(new Model("Face makeup", R.drawable.ic_launcher_background));
        makeupCategory.add(new Model("Lip makeup", R.drawable.ic_launcher_background));
        if (mehndi != null) {
            adapter = new Adapter(this, mehndiCategory,appPreferences,itemClickListener);
            recyclerView.setAdapter(adapter);
        } else if (hair != null) {
            adapter = new Adapter(this, hairCategory,appPreferences,itemClickListener);
            recyclerView.setAdapter(adapter);
        } else if (cloth != null) {
            adapter = new Adapter(this, clothCategory,appPreferences,itemClickListener);
            recyclerView.setAdapter(adapter);
        } else if (makeup != null) {
            adapter = new Adapter(this, makeupCategory,appPreferences,itemClickListener);
            recyclerView.setAdapter(adapter);
        }


    }
}