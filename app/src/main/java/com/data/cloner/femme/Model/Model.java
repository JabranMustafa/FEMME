package com.data.cloner.femme.Model;

import com.data.cloner.femme.favorite.GsonUtil;

public class Model{
    String categoryName;
    int categoryImage;
    private int isLiked;
//    private String idStory;

//    public String getIdStory() {
//        return idStory;
//    }
//
//    public void setIdStory(String idStory) {
//        this.idStory = idStory;
//    }

    public int getIsLiked() {
        return isLiked;
    }

    public void setIsLiked(int isLiked) {
        this.isLiked = isLiked;
    }

    public Model(String categoryName, int categoryImage) {
        this.categoryName = categoryName;
        this.categoryImage = categoryImage;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getCategoryImage() {
        return categoryImage;
    }

    public void setCategoryImage(int categoryImage) {
        this.categoryImage = categoryImage;
    }
    @Override
    public String toString() {
        return GsonUtil.convertToJSON(this);
    }
}


/* {
    String name;

    int image;

    public boolean isLiked() {
        return liked;
    }

    public void setLiked(boolean liked) {
        this.liked = liked;
    }

    private boolean liked ;
    public Model(String name, int image) {
        this.name = name;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }
    @Override
    public String toString() {
        return GsonUtil.convertToJSON(this);
    }
}
*/