package com.data.cloner.femme.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

import com.data.cloner.femme.R;

public class MainActivity extends AppCompatActivity {
    ConstraintLayout mehndiDesign,hairStyle,clothDesign,makeUp,favorite;
    TextView textView;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_main);
        textView=findViewById(R.id.textView);
        String text = "<font color=#F8924A>FE</font>"+"<font color=#352E29>MM</font>"+
                "<font color=#F8924A>E</font>";
        textView.setText(Html.fromHtml(text));
        mehndiDesign=findViewById(R.id.mehndiLayout);
        hairStyle=findViewById(R.id.hairStyleLayout);
        clothDesign=findViewById(R.id.dressLayout);
        makeUp=findViewById(R.id.makeupLayout);
        favorite=findViewById(R.id.favorite);
        mehndiDesign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, CategoryActivity.class);
                intent.putExtra("mehndi","mehndi");
                startActivity(intent);
            }
        });
        hairStyle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,CategoryActivity.class);
                intent.putExtra("hair","hair");
                startActivity(intent);
            }
        });
        clothDesign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,CategoryActivity.class);
                intent.putExtra("cloth","cloth");
                startActivity(intent);
            }
        });
        makeUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, MakeupCategory.class);
                startActivity(intent);
            }
        });
        favorite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this,AllFavoriteItems.class);
                startActivity(intent);
            }
        });
    }
    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }
}