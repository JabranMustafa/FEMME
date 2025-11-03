package com.data.cloner.femme.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.data.cloner.femme.ItemClickListener;
import com.data.cloner.femme.Model.Model;
import com.data.cloner.femme.R;
import com.data.cloner.femme.favorite.AppPreference;
import com.data.cloner.femme.ui.DetailActivity;

import java.util.ArrayList;

public class AdapterForAllImages extends RecyclerView.Adapter<AdapterForAllImages.ViewHolder> {
    Context context;
    ArrayList<Model> categoryList = new ArrayList<>();

    private boolean isLiked;
    private int currentIndex;
    static String listName;
    private int changedItemPosition;
    ItemClickListener itemClickListener;
    int selectedPosition = -1;
    public static final String ACTION_LIKE_IMAGE_CLICKED = "action_like_image_button";
    private AppPreference appPreferences;

    public AdapterForAllImages(Context context, ArrayList<Model> categoryList, AppPreference appPreferences, ItemClickListener itemClickListener) {
        this.context = context;
        this.categoryList = categoryList;
        this.appPreferences = appPreferences;
        this.itemClickListener = itemClickListener;
    }

    public AdapterForAllImages(Context context, ArrayList<Model> categoryList, AppPreference appPreferences, String listName, ItemClickListener itemClickListener) {
        this.context = context;
        this.categoryList = categoryList;
        this.appPreferences = appPreferences;
        this.listName = listName;
    }

    @NonNull
    @Override
    public AdapterForAllImages.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View contactView = inflater.inflate(R.layout.imagesitem, parent, false);

        // Return a new holder instance
        ViewHolder viewHolder = new ViewHolder(contactView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterForAllImages.ViewHolder holder, int position) {
//        Model myQuoteItem = Constant.getMyQuoteItem(position,listName);
        Glide.with(context).load(categoryList.get(position).getCategoryImage()).into(holder.imageCategory);
//      holder.imageCategory.setImageResource(categoryList.get(position).getCategoryImage());
        holder.textCategory.setText(categoryList.get(position).getCategoryName());

        holder.item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String pos = categoryList.get(position).getCategoryName();

                switch (pos) {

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

                        itemClickListener.onClick(position, categoryList.get(position).getCategoryName());
                        selectedPosition = position;
                        // notify
                        notifyDataSetChanged();
                        break;
                    default:
//                        Toast.makeText(context, "listname we got is :" + listName, Toast.LENGTH_SHORT).show();
                        DetailActivity.start(view.getContext(), position, listName);
//                        selectedPosition = position;
                        // notify
                        notifyDataSetChanged();
                        break;
                }
            }
        });

    }

    @Override
    public int getItemCount() {
        return categoryList.size()/*+modelImages.size()*/;
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ConstraintLayout item;
        ImageView imageCategory;
        TextView textCategory;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            item = itemView.findViewById(R.id.itemCategory);
            imageCategory = itemView.findViewById(R.id.imageView);
            textCategory = itemView.findViewById(R.id.textCategory);

        }
    }
}
