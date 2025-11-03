package com.data.cloner.femme.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.data.cloner.femme.R;

public class SubMakeupCategory extends AppCompatActivity {
    ConstraintLayout btn1, btn2, btn3, btn4, btn5, btn6;
    TextView eye,face,festival,lip,mehndi,dress,eye2,face2,festival2,lip2,mehndi2,dress2;

       ImageView image1,image2,image3,image4,image5,image6;
       ImageView imageView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sub_makeup_category);
        btn1=findViewById(R.id.btn1);
        btn2=findViewById(R.id.btn2);
        btn3=findViewById(R.id.btn3);
        btn4=findViewById(R.id.btn4);
        btn5=findViewById(R.id.btn5);
        btn6=findViewById(R.id.btn6);
        imageView=findViewById(R.id.imageView5);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SubMakeupCategory.this, MakeupCategory.class);
                startActivity(intent);
            }
        });
        image1=findViewById(R.id.image1);
        image2=findViewById(R.id.image2);
        image3=findViewById(R.id.image3);
        image4=findViewById(R.id.image4);
        image5=findViewById(R.id.image5);
        image6=findViewById(R.id.image6);
         eye=findViewById(R.id.eye2);
         face=findViewById(R.id.face2);
         festival=findViewById(R.id.festival2);
         lip=findViewById(R.id.lipTxt2);
         mehndi=findViewById(R.id.mehndi2);
         dress=findViewById(R.id.dress2);
        eye2=findViewById(R.id.eye);
        face2=findViewById(R.id.face);
        festival2=findViewById(R.id.festivalText);
        lip2=findViewById(R.id.lipTxt);
        mehndi2=findViewById(R.id.menicurTxt);
        dress2=findViewById(R.id.simpleMakeupTxt);
        Intent intent = getIntent();
        String eye1 = intent.getStringExtra("eye");
        String face1 = intent.getStringExtra("face");
        String lip1 = intent.getStringExtra("lip");
        if (eye1!=null){
            eye.setText("Brow guide");
            face.setText("Cut Crease");
            festival.setText("Apply Mascara");
            lip.setText("Longer Lashes");
            mehndi.setText("Perfect Eyebrows");
            dress.setText("Smokey Eyes");
              eye2.setText("Full tutorial of Brow guide");
              face2.setText("Full tutorial of Cur crease");
              festival2.setText("Full tutorial of Maskara");
              lip2.setText("Full tutorial of Long Lashes");
              mehndi2.setText("Full tutorial of eyebrows");
              dress2.setText("Full tutorial of Smokey eyes");
          image1.setImageResource(R.drawable.browguide);
            image2.setImageResource(R.drawable.cutcrease);
            image3.setImageResource(R.drawable.maskara);
            image4.setImageResource(R.drawable.lashes);
            image5.setImageResource(R.drawable.perfecteyebrow);
            image6.setImageResource(R.drawable.smokeyeyes);

            btn1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this, DetailActivityForMakeup.class);
                    intent.putExtra("browGuide","browGuide");
                    startActivity(intent);
                }
            });

            btn2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("cutCrease","cutCrease");
                    startActivity(intent);
                }
            });

            btn3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("mascara","mascara");
                    startActivity(intent);
                }
            });
            btn4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("longerLashes","longerLashes");
                    startActivity(intent);
                }
            });
            btn5.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("perfectEyebrows","perfectEyebrows");
                    startActivity(intent);
                }
            });
            btn6.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("smokey","smokey");
                    startActivity(intent);
                }
            });
        }else if (face1!=null){
            eye.setText("Blush");
            face.setText("Conceal");
            festival.setText("Conturing");
            lip.setText("Even Skin");
            mehndi.setText("Apply bronzer");
            dress.setText("Strobing");
            eye2.setText("Full tutorial of Blush");
            face2.setText("Full tutorial of Conceal");
            festival2.setText("Full tutorial of conturing");
            lip2.setText("Full tutorial of even skin");
            mehndi2.setText("Full tutorial of bronzer");
            dress2.setText("Full tutorial of strobing");
            image1.setImageResource(R.drawable.eyebroblush2);
            image2.setImageResource(R.drawable.conceal);
            image3.setImageResource(R.drawable.conturing);
            image4.setImageResource(R.drawable.evenskin);
            image5.setImageResource(R.drawable.bronzer2);
            image6.setImageResource(R.drawable.strobing);
            btn1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("blush","blush");
                    startActivity(intent);
                }
            });

            btn2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("conceal","conceal");
                    startActivity(intent);
                }
            });

            btn3.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("conturing","conturing");
                    startActivity(intent);
                }
            });
            btn4.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("evenSkin","evenSkin");
                    startActivity(intent);
                }
            });
            btn5.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("bronzer","bronzer");
                    startActivity(intent);
                }
            });
            btn6.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("strobing","strobing");
                    startActivity(intent);
                }
            });
        }else if (lip1!=null){
            btn3.setVisibility(View.GONE);
            btn4.setVisibility(View.GONE);
            btn5.setVisibility(View.GONE);
            btn6.setVisibility(View.GONE);
            eye.setText("Lip Look Bigger");
            face.setText("Perfect Lips");
            eye2.setText("Full tutorial of bigger lip");
            face2.setText("Full tutorial of perfect lips");
            image1.setImageResource(R.drawable.biggerlips);
            image2.setImageResource(R.drawable.perfectlips);
            btn1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("bigLips","bigLips");
                    startActivity(intent);
                }
            });

            btn2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(SubMakeupCategory.this,DetailActivityForMakeup.class);
                    intent.putExtra("perfect","perfect");
                    startActivity(intent);
                }
            });
        }


    }
    public int getImage(String imageName) {

        int drawableResourceId = this.getResources().getIdentifier(imageName, "drawable", this.getPackageName());

        return drawableResourceId;
    }
}