package com.data.cloner.femme.favorite;

import com.data.cloner.femme.Model.Model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AppPreference {
    private PreferenceManagers preferenceManager;

    public AppPreference(PreferenceManagers preferenceManager) {
        this.preferenceManager = preferenceManager;
    }

    public void saveFavouriteCard(Model story) {
        preferenceManager.saveDataInMap(PreferenceKeys.FAVOURITE_CONTENT_LIST, story.getCategoryName(), story.toString());
        List<Model> favouriteCardList = getFavouriteCardList();

        /*
        this code will limit the number of card stored in list if you want to limit the storing of number of cards
        then do this code. Now limit is set 10
         */
//        if (favouriteCardList != null && favouriteCardList.size() > 0) {
//            if (favouriteCardList.size() >= 10) {
//                deleteCard(favouriteCardList.get(0).getIdStory());
//            }
//        }
    }


    public void clear() {
        preferenceManager.removeAll();
    }


    public ArrayList<Model> getFavouriteCardList() {
        JsonHashMap jsonHashMap = preferenceManager.getMapData(PreferenceKeys.FAVOURITE_CONTENT_LIST);
        if (jsonHashMap == null || jsonHashMap.isEmpty())
            return null;
        ArrayList<Model> favouriteCardList = new ArrayList<>();
        for (Map.Entry<String, Object> entry : jsonHashMap.entrySet()) {
            Model favouriteCard = null;
            try {
                favouriteCard = GsonUtil.convertToObject(entry.getValue().toString(), Model.class);
            } catch (Exception e) {
                e.printStackTrace();
            }
            favouriteCardList.add(favouriteCard);
        }
        return favouriteCardList;
    }



    public void deleteCard(String contentID) {
        if (contentID != null) {
            preferenceManager.deleteDataInMap(PreferenceKeys.FAVOURITE_CONTENT_LIST, contentID);
        }
    }


}

