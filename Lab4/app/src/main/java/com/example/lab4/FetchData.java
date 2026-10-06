package com.example.lab4;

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



public class FetchData {

    public final List<String> CategoryList = new ArrayList<>();
    private final List<String> ProductList = new ArrayList<>();
    public List<String> loadProductList(){
        return new ArrayList<>(ProductList);
    }
    private final String Key = "h2s269nsMn012NASi2537bsA9dBSa2";
    private final String API_GetProducts =
            String.format("https://informatik-webbkurser.hotell.kau.se/WebAPI/v1/products?limit=10&apikey=%s",Key);
    private final String API_GetCategory =
            String.format("https://informatik-webbkurser.hotell.kau.se/WebAPI/v1/categories?limit=10&apikey=%s",Key);
    private final MainActivity main;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public FetchData(MainActivity main) {
        this.main = main;
    }

    public void asyncTask(Consumer<List<String>> callback){
        executor.execute(() -> {
            getCategories("");
            main.runOnUiThread(() -> callback.accept(new ArrayList<>(CategoryList)));
        });
    }

    public List<String> loadCategoryList(){
        return new ArrayList<>(CategoryList);
    }

    public void getCategories(String category){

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
                Scanner scanner = new Scanner(url.openStream());
                while(scanner.hasNext()){
                    inline.append(scanner.nextLine());
                }
                scanner.close();
                JSONObject obj = new JSONObject(String.valueOf(inline));
                JSONArray categoryArray = obj.getJSONArray("categories");

                for(int i = 0; i < categoryArray.length(); i++){
                    JSONObject categoryItem = categoryArray.getJSONObject(i);
                    category = categoryItem.getString("name");

                    //använd id för CartLogic när det ska uppdateras
                    //id = categoryItem.getInt("id");
                    CategoryList.add(category);
                }
            }
        }catch (Exception e){
            System.out.println("Error is :" + e);
        }
    }

    public void getProducts(
            int id,
            String product,
            String description,
            String category,
            String company,
            double price){
        try{
            URL url = new URL(API_GetProducts);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            int response = connection.getResponseCode();
            if(response != HttpURLConnection.HTTP_OK){
                throw new RuntimeException(String.valueOf(response));
            }else {
                //Parse JSON here
                //JSONArray productArray = object.getJSONArray("products");

                //Kanske bättre att lägga id i en lista för att sedan "displaya" efterfrågad produkt
                //genom att kolla vad id är, if id == getProducts.id{ cell = getProducts.product }
                /*

                //Krav: Max 10 varor/categorier per API anrop
                for(int i = 0; i < 10; i++){
                    JSONObject productItem = productArray.getJSONObject(i);
                    id = productItem.getInt("id");
                    product = productItem.getString("name");
                    description = productItem.getString("description");
                    category = productItem.getString("category");
                    company = productItem.getString("company");
                    price = productItem.getDouble("price");

                    //ProductList.add(product);
                }
                 */
            }
        }catch (Exception e){
            System.out.println("Error is: " + e);
        }
    }
}
