package com.data.cloner.femme.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;

import com.data.cloner.femme.Adapters.ImagesAdapterForMakeup;
import com.data.cloner.femme.Constant.Constant;
import com.data.cloner.femme.R;

public class DetailActivityForMakeup extends AppCompatActivity {
  RecyclerView recyclerView;
  ImagesAdapterForMakeup imagesAdapterForMakeup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_for_makeup);
        Intent intent = getIntent();
        String wed = intent.getStringExtra("wMakeup");
        String sum = intent.getStringExtra("summerMakeup");
        String sim = intent.getStringExtra("simpleMakeup");
        String fes = intent.getStringExtra("festivalMakeup");
        String manicure = intent.getStringExtra("manicure");

        String browGuide = intent.getStringExtra("browGuide");
        String cutCrease = intent.getStringExtra("cutCrease");
        String mascara = intent.getStringExtra("mascara");
        String longerLashes = intent.getStringExtra("longerLashes");
        String perfectEyebrows = intent.getStringExtra("perfectEyebrows");
        String smokey = intent.getStringExtra("smokey");
        String blush = intent.getStringExtra("blush");
        String conceal = intent.getStringExtra("conceal");
        String conturing = intent.getStringExtra("conturing");
        String evenSkin = intent.getStringExtra("evenSkin");
        String bronzer = intent.getStringExtra("bronzer");
        String strobing = intent.getStringExtra("strobing");
        String bigLips = intent.getStringExtra("bigLips");
        String perfectLips = intent.getStringExtra("perfect");
        recyclerView=findViewById(R.id.recycler);
        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(this, 1);

        recyclerView.setLayoutManager(mLayoutManager);
        if (wed!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.weddingMakeup);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (sum!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.summerMakeup);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (sim!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.simpleMakeup);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (fes!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.festivalMakeup);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (manicure!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.manicure);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (browGuide!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.browGuide);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (cutCrease!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.cutCrease);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (mascara!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.applyMascara);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (longerLashes!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.longerLashes);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (perfectEyebrows!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.perfectEyebrows);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (smokey!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.smokyEyes);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (blush!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.applyingBlush);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (conceal!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.conceal);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (conturing!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.contouring);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (evenSkin!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.evenSkin);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (bronzer!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.applyBronzer);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (strobing!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.strobing);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (bigLips!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.lipLookBigger);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }else if (perfectLips!=null){
            imagesAdapterForMakeup =new ImagesAdapterForMakeup(DetailActivityForMakeup.this, Constant.perfectLips);
            recyclerView.setAdapter(imagesAdapterForMakeup);
        }


    }
}