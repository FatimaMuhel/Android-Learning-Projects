package com.example.lab4;

import android.content.Context;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class CartLogic {
    private final Context context;
    private final String FILENAME = "cart.txt";
    private ArrayList<Product> items = new ArrayList<>();
    public CartLogic(Context context) {
        this.context = context;
        loadCart();
    }

    public void addToCart(Product item){
        items.add(item);
        saveCart();
    }

    public boolean removeFromCart(Product item){
        boolean removed = items.remove(item);
        if(removed){
            saveCart();
        }
        return removed;
    }

    public void removeAll(){
        items.clear();
        saveCart();
    }

    public ArrayList<Product> getItems(){
        return items;
    }

    public double getTotal(){
        double total = 0;
        for(Product item: items){
            total+= item.price;
        }
        return total;
    }
    private void saveCart(){
        try{
            FileOutputStream fos = context.openFileOutput(FILENAME, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(items);

            oos.close();
            fos.close();
        } catch (Exception e) {
            throw new IllegalStateException("Could not save file", e);
        }
    }

    private void loadCart(){
        try{
            FileInputStream fis = context.openFileInput(FILENAME);
            ObjectInputStream ois = new ObjectInputStream(fis);
            items = (ArrayList<Product>) ois.readObject();
            ois.close();
            fis.close();
        } catch (FileNotFoundException e) {
            items = new ArrayList<>();
        } catch (IOException e) {
            throw new IllegalStateException("Could not load cart ", e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Could not load cart " + e);
        }
    }
}
