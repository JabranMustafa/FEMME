package com.data.cloner.femme.ui;

import static com.data.cloner.femme.Constant.Constant.getMyQuoteItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.method.Touch;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.data.cloner.femme.Constant.Constant;
import com.data.cloner.femme.Model.Model;
import com.data.cloner.femme.R;
import com.github.chrisbanes.photoview.PhotoView;

import java.io.File;

import java.io.FileOutputStream;
import java.io.IOException;

public class DetailActivity extends AppCompatActivity {
    PhotoView imageView;
    ImageView favor;
    public static final String EXTRA_DRAWABLE_ID = "Image";
    public static final String LIST_NAME = "Name";
    private String listName;
    AppCompatButton save, share;
    ImageView arrow_back;
    private ImageView ivNext;

    private static String DIR_SAVE = "/Femme";
    private int currentIndex;

    public static void start(Context context, int drawableId, String listName) {
        Intent intent = new Intent(context, DetailActivity.class);
        intent.putExtra(EXTRA_DRAWABLE_ID, drawableId);
        intent.putExtra(LIST_NAME, listName);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        imageView = findViewById(R.id.imageDetail);
//        favor=findViewById(R.id.favor);

        ivNext = findViewById(R.id.arrow_next);
        share = findViewById(R.id.share);
        save = findViewById(R.id.save);
        arrow_back =findViewById(R.id.arrow_back);

        setCurrentItem();
        ivNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (Constant.hasNextItem(currentIndex, listName)) {
//                    ivNext.setClickable(true);
                    showNextItem();
                } else {
                    ivNext.setClickable(false);
                    Toast.makeText(DetailActivity.this, "Last Image", Toast.LENGTH_SHORT).show();
                }
            }
        });
        share.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Drawable mDrawable = imageView.getDrawable();
                Bitmap mBitmap = ((BitmapDrawable) mDrawable).getBitmap();

                String path = MediaStore.Images.Media.insertImage(getContentResolver(), mBitmap, "Image Description", null);
                Uri uri = Uri.parse(path);

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("image/jpeg");
                intent.putExtra(Intent.EXTRA_STREAM, uri);
                startActivity(Intent.createChooser(intent, "Share Image"));

            }
        });


            ActivityCompat.requestPermissions(DetailActivity.this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
        ActivityCompat.requestPermissions(DetailActivity.this, new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 1);


        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveToGallery();
            }
        });

        arrow_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ivNext.setClickable(true);
                if (Constant.hasPreviousItem(currentIndex))
                    showPreviousItem();
            }
        });
    }

    private void setCurrentItem() {
        currentIndex = getIntent().getIntExtra(EXTRA_DRAWABLE_ID, 0);
        setPreview();
    }

    private void setPreview() {
        listName = getIntent().getStringExtra(LIST_NAME);
        Model myQuoteItem = getMyQuoteItem(currentIndex, listName);

        Glide.with(this)
                .load(myQuoteItem.getCategoryImage())
                .into(imageView);
    }



    private void showNextItem () {
        currentIndex++;
        setPreview();
    }

    private void showPreviousItem () {
        currentIndex--;
        setPreview();
    }
    private void saveToGallery() {

        BitmapDrawable bitmapDrawable = (BitmapDrawable) imageView.getDrawable();
        Bitmap bitmap = bitmapDrawable.getBitmap();

        String root = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).toString()+ "/Camera/"+DIR_SAVE;
        File myDir = new File(root);
        myDir.mkdirs();
//    String fname = new SimpleDateFormat("yyyyMModem'_report.jpg'").format(new Date());

        String fname = "Image-" + System.currentTimeMillis() +".png";
        File file = new File(myDir, fname);
        System.out.println(file.getAbsolutePath());
        if (file.exists()) file.delete();
        Log.i("LOAD", root + fname);
        try {
            FileOutputStream out = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 90, out);
            out.flush();
            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        MediaScannerConnection.scanFile(this, new String[]{file.getPath()}, new String[]{"image/jpeg"}, null);
        Toast.makeText(this,"Image Saved Successfully",Toast.LENGTH_LONG).show();

    }
}
