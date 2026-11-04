package com.example.lab4;

import android.app.Activity;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class FetchProducts {
    public String categoryParam;
    public String categoryFilter = categoryParam == null ? "" : "&category=" + categoryParam;
    public int page = 1;
    private final Activity activity;
    public FetchProducts(Activity activity) {
        this.activity = activity;
    }
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    public final List<Product> ProductList = new ArrayList<>();

    public void loadMore(){
        page++;
    }
    public void asyncTask(Consumer<List<Product>> onSuccess){
        executor.execute(() -> {
            ProductList.clear();
            getCategorisedProduct();
            activity.runOnUiThread(() -> onSuccess.accept(new ArrayList<>(ProductList)));

        });
    }

    public void getCategorisedProduct() {

        String Key = "h2s269nsMn012NASi2537bsA9dBSa2";
        String API_GetProducts =
                String.format("https://informatik-webbkurser.hotell.kau.se/WebAPI/v1/products?%s&limit=10&page=%d&apikey=%s",categoryFilter,page,Key);

        try{
            URL url = new URL(API_GetProducts);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            int response = connection.getResponseCode();

            if(response != HttpURLConnection.HTTP_OK){
                throw new RuntimeException(String.valueOf(response));
            }else {

                StringBuilder inline = new StringBuilder();
                Scanner scanner = new Scanner(url.openStream());
                while(scanner.hasNext()){
                    inline.append(scanner.nextLine());
                }
                scanner.close();

                JSONObject obj = new JSONObject(String.valueOf(inline));
                JSONArray productArray = obj.getJSONArray("products");

                for(int i = 0; i < productArray.length(); i++){
                    JSONObject productItem = productArray.getJSONObject(i);

                    ProductList.add(new Product(
                            productItem.getInt("id"),
                            productItem.getString("name").trim(),
                            productItem.getString("category").trim(),
                            productItem.getString("company").trim(),
                            productItem.getString("description").trim(),
                            productItem.getDouble("price")
                    ));
                }

            }
        }catch (Exception e){
            Log.e("FetchProducts", "Could not load products ", e);
        }
    }
}

class Product implements Serializable {
    public final int id;
    public final String product, category, company, description;
    public final double price;

    public Product(int id, String product, String category, String company, String description, double price){
        this.id = id;
        this.product = product;
        this.category = category;
        this.company = company;
        this.description = description;
        this.price = price;
    }

}