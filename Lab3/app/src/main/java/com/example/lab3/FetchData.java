package com.example.lab3;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

/*--------Notes för lab4--------
* Lägg olika errors i en "lista" med passande sträng
* så att passande fel-meddelanden visas
*
* Återanvänd for-loopen för pagnation, ladda 10 åt gången
*
* + applicera potentiell feedback
*/

public class FetchData {
    private String getArtist;
    private final String key = "7bfa8ca5a21946e31001aeb41134d203";
    private final List<String> ArtistsList = new ArrayList<>();
    public List<String> getArtistsList(){
        return new ArrayList<>(ArtistsList);
    }
    private final MainActivity main; ExecutorService executor = Executors.newSingleThreadExecutor();
    public FetchData(MainActivity main) {this.main = main;}

    public void asyncTask(String input, Consumer<Boolean> callback){
        executor.execute(() -> {
            boolean exists = getInfo(input);
            main.runOnUiThread(() -> callback.accept(exists));
        });
    }

    public boolean getInfo(String input){

        try{
            String API_Search = String.format("https://ws.audioscrobbler.com/2.0/" +
                    "?method=artist.getinfo&artist=%s&api_key=%s", input, key);

            URL url = new URL(API_Search);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            int response = connection.getResponseCode();
            if(response != HttpURLConnection.HTTP_OK){

                throw new RuntimeException(String.valueOf(response));
            }else {

                //------------Boilerplate for XML-------------
                //https://www.geeksforgeeks.org/java/java-xml-parsers-1/
                InputStream stream = url.openStream();
                DocumentBuilderFactory factory =
                        DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();
                Document doc = builder.parse(stream);
                //--------------------------------------------

                NodeList artists = doc.getElementsByTagName("artist");
                Element artist = (Element) artists.item(0);

                getArtist = artist.getElementsByTagName("name")
                        .item(0)
                        .getTextContent();

                if(!getArtist.equalsIgnoreCase(input)){
                    return false;
                }else {
                    getSimilar();
                    return true;
                }
            }

        } catch (Exception error) {
            System.out.println("Failed to fetch artist info \n Error: " + error);
            return false;
        }
    }

    public void getSimilar(){
        ArtistsList.clear();

        String API_GetSimilar = String.format("https://ws.audioscrobbler.com/2.0/" +
                "?method=artist.getsimilar&artist=%s&api_key=%s", getArtist, key);

        try{
            URL url = new URL(API_GetSimilar);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            int response = connection.getResponseCode();
            if(response != HttpURLConnection.HTTP_OK){
                throw new RuntimeException(String.valueOf(response));
            }else{

                //------------Boilerplate for XML-------------
                //https://www.geeksforgeeks.org/java/java-xml-parsers-1/
                InputStream stream = url.openStream();
                DocumentBuilderFactory factory =
                        DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();
                Document doc = builder.parse(stream);
                //--------------------------------------------

                NodeList artists = doc.getElementsByTagName("artist");
                int length = artists.getLength();
                int count = Math.min(5, length);
                for(int i = 0; i < count ; i++){
                    Element artist = (Element) artists.item(i);

                    String artistSimilar = artist
                            .getElementsByTagName("name")
                            .item(0)
                            .getTextContent();

                    ArtistsList.add(artistSimilar);
                }
            }

        }catch (Exception error){
            System.out.println("Failed to fetch similar artists \n Error: " + error);
        }
    }
}
