package com.data.cloner.femme.favorite;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.util.LinkedHashMap;

public class JsonHashMap extends LinkedHashMap<String, Object> {

    public JsonHashMap() {
        super();
    }

    public JsonHashMap(String jsonString) {
        super();
        putAll(new Gson().fromJson(jsonString, new TypeToken<LinkedHashMap<String, Object>>() {
        }.getType()));
    }


    @Override
    public String toString() {
        return GsonUtil.convertToJSON(this);
    }
}



