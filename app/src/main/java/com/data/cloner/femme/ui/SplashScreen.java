package com.data.cloner.femme.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toast;

import com.data.cloner.femme.R;

public class SplashScreen extends AppCompatActivity {
    TextView textView,privacyPolicy,rateus;
    ConstraintLayout constraintLayout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setFullScreen();
        setContentView(R.layout.activity_splash_screen);
        textView=findViewById(R.id.textView);
        constraintLayout=findViewById(R.id.getStarted);
        privacyPolicy=findViewById(R.id.privacyPolicy);
        rateus=findViewById(R.id.rateUS);
        String text2 = "<font color=#F8924A>P</font>"+"<font color=#352E29>rivacy</font>"+
                "<font color=#F8924A>P</font>"+"<font color=#352E29>olicy</font>";
        String textRateUS = "<font color=#F8924A>R</font>"+"<font color=#352E29>ate</font>"+
                "<font color=#F8924A>U</font>"+"<font color=#352E29>S</font>";
        String text = "<font color=#F8924A>FE</font>"+"<font color=#352E29>MM</font>"+
                "<font color=#F8924A>E</font>";
        textView.setText(Html.fromHtml(text));
        rateus.setText(Html.fromHtml(textRateUS));
        rateus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                goToMyApp(true);
            }
        });
        privacyPolicy.setText(Html.fromHtml(text2));
        privacyPolicy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Uri uri = Uri.parse("https://hamidyaqoob622.blogspot.com/2023/06/policy-infotrader-built-this-app-as-ad.html"); // missing 'http://' will cause crashed
                Intent intent1 = new Intent(Intent.ACTION_VIEW, uri);
                startActivity(intent1);
            }
        });
        constraintLayout.setOnClickListener(view -> {
            Intent intent = new Intent(SplashScreen.this,MainActivity.class);
            startActivity(intent);
        });
    }
    private void setFullScreen() {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
    }
    public void goToMyApp(boolean googlePlay) {//true if Google Play, false if Amazone Store
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse((googlePlay ? "market://details?id=" : "amzn://apps/android?p=") + getPackageName())));
        } catch (ActivityNotFoundException e1) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse((googlePlay ? "http://play.google.com/store/apps/details?id=" : "http://www.amazon.com/gp/mas/dl/android?p=") + getPackageName())));
            } catch (ActivityNotFoundException e2) {
                Toast.makeText(this, "You don't have any app that can open this link", Toast.LENGTH_SHORT).show();
            }

        }
    }

}