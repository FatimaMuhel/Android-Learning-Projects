package com.example.lab4;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class FetchCategories {

    private final MainActivity main;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    public final List<Category> CategoryList = new ArrayList<>();
    public FetchCategories(MainActivity main) {
        this.main = main;
    }

    public void asyncTask(Consumer<List<Category>> onSuccess){
        executor.execute(() -> {
            getCategories();
            main.runOnUiThread(() -> onSuccess.accept(CategoryList));
        });
    }

    public void getCategories(){
        String key = "h2s269nsMn012NASi2537bsA9dBSa2";

        String API_GetCategory =
                String.format("https://informatik-webbkurser.hotell.kau.se/WebAPI/v1/categories?&apikey=%s", key);

        try{
            URL url = new URL(API_GetCategory);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            int response = connection.getResponseCode();
            if(response != HttpURLConnection.HTTP_OK){
                throw new RuntimeException(String.valueOf(response));
            }else {
                //https://medium.com/swlh/getting-json-data-from-a-restful-api-using-java-b327aafb3751
                StringBuilder inline = new StringBuilder();
                Scanner scanner = new Scanner(connection.getInputStream());
                while(scanner.hasNext()){
                    inline.append(scanner.nextLine());
                }
                scanner.close();

                JSONObject obj = new JSONObject(String.valueOf(inline));
                JSONArray categoryArray = obj.getJSONArray("categories");

                for(int i = 0; i < categoryArray.length(); i++){
                    JSONObject categoryItem = categoryArray.getJSONObject(i);

                    CategoryList.add(new Category(
                            categoryItem.getInt("id"),
                            categoryItem.getString("name").trim()
                    ));
                }
            }
        }catch (Exception e){
            Log.e("FetchCategories", "Could not load categories ", e);
        }
    }
}

class Category{
    public final int id;
    public final String category;
    Category(int id, String category){
        this.id = id;
        this.category = category;
    }
}