package com.data.cloner.femme.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.data.cloner.femme.Model.ModelForMakeup;

import com.data.cloner.femme.R;

import java.util.ArrayList;


public class ImagesAdapterForMakeup extends RecyclerView.Adapter<ImagesAdapterForMakeup.ViewHolder> {
    Context context;
    ArrayList<ModelForMakeup> modelImages = new ArrayList<>();

    public ImagesAdapterForMakeup(Context context, ArrayList<ModelForMakeup> modelImages) {
        this.context = context;
        this.modelImages = modelImages;

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        LayoutInflater inflater = LayoutInflater.from(context);

        // Inflate the custom layout
        View contactView = inflater.inflate(R.layout.detail_for_makeup, parent, false);

        // Return a new holder instance
        ImagesAdapterForMakeup.ViewHolder viewHolder = new ImagesAdapterForMakeup.ViewHolder(contactView);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
//        Model myQuoteItem = Constant.getMyQuoteItem(position, listName);
        holder.text1.setText(modelImages.get(position).getTxt1());
        holder.text2.setText(modelImages.get(position).getTxt2());
        holder.text3.setText(modelImages.get(position).getTxt3());
        holder.text4.setText(modelImages.get(position).getTxt4());
        holder.text5.setText(modelImages.get(position).getTxt5());
        holder.text6.setText(modelImages.get(position).getTxt6());
        holder.text7.setText(modelImages.get(position).getTxt7());
        holder.text8.setText(modelImages.get(position).getTxt8());
        holder.text9.setText(modelImages.get(position).getTxt9());
        holder.text10.setText(modelImages.get(position).getTxt10());
        holder.text11.setText(modelImages.get(position).getTxt11());

        holder.txt1.setText(modelImages.get(position).getText1());
        holder.txt2.setText(modelImages.get(position).getText2());
        holder.txt3.setText(modelImages.get(position).getText3());
        holder.txt4.setText(modelImages.get(position).getText4());
        holder.txt5.setText(modelImages.get(position).getText5());
        holder.txt6.setText(modelImages.get(position).getText6());
        holder.txt7.setText(modelImages.get(position).getText7());
        holder.txt8.setText(modelImages.get(position).getText8());
        holder.txt9.setText(modelImages.get(position).getText9());
        holder.txt10.setText(modelImages.get(position).getText10());
        holder.txt11.setText(modelImages.get(position).getText11());
        holder.img1.setImageResource(modelImages.get(position).getImg1());
        holder.img2.setImageResource(modelImages.get(position).getImg2());
        holder.img3.setImageResource(modelImages.get(position).getImg3());
        holder.img4.setImageResource(modelImages.get(position).getImg4());
        holder.img5.setImageResource(modelImages.get(position).getImg5());
        holder.img6.setImageResource(modelImages.get(position).getImg6());
        holder.img7.setImageResource(modelImages.get(position).getImg7());
        holder.img8.setImageResource(modelImages.get(position).getImg8());
        holder.img9.setImageResource(modelImages.get(position).getImg9());
        holder.img10.setImageResource(modelImages.get(position).getImg10());
        holder.img11.setImageResource(modelImages.get(position).getImg11());

    }

    @Override
    public int getItemCount() {
        return modelImages.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text1,text2,text3,text4,text5,text6,text7,text8,text9,text10,text11;
        TextView txt1,txt2,txt3,txt4,txt5,txt6,txt7,txt8,txt9,txt10,txt11;
        ImageView img1,img2,img3,img4,img5,img6,img7,img8,img9,img10,img11;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text1 = itemView.findViewById(R.id.text1);
            text2 = itemView.findViewById(R.id.text2);
            text3 = itemView.findViewById(R.id.text3);
            text4 = itemView.findViewById(R.id.text4);
            text5 = itemView.findViewById(R.id.text5);
            text6 = itemView.findViewById(R.id.text6);
            text7 = itemView.findViewById(R.id.text7);
            text8 = itemView.findViewById(R.id.text8);
            text9 = itemView.findViewById(R.id.text9);
            text10 = itemView.findViewById(R.id.text10);
            text11 = itemView.findViewById(R.id.text11);

            txt1 = itemView.findViewById(R.id.txt);
            txt2 = itemView.findViewById(R.id.txt2);
            txt3 = itemView.findViewById(R.id.txt3);
            txt4 = itemView.findViewById(R.id.txt4);
            txt5 = itemView.findViewById(R.id.txt5);
            txt6 = itemView.findViewById(R.id.txt6);
            txt7 = itemView.findViewById(R.id.txt7);
            txt8 = itemView.findViewById(R.id.txt8);
            txt9 = itemView.findViewById(R.id.txt9);
            txt10 = itemView.findViewById(R.id.txt10);
            txt11 = itemView.findViewById(R.id.txt11);
              img1 = itemView.findViewById(R.id.image1);
              img2 = itemView.findViewById(R.id.image2);
              img3 = itemView.findViewById(R.id.image3);
              img4 = itemView.findViewById(R.id.image4);
              img5 = itemView.findViewById(R.id.image5);
              img6 = itemView.findViewById(R.id.image6);
            img7 = itemView.findViewById(R.id.image7);
            img8 = itemView.findViewById(R.id.image8);
            img9 = itemView.findViewById(R.id.image9);
            img10 = itemView.findViewById(R.id.image10);
            img11 = itemView.findViewById(R.id.image11);
        }

    }

}
