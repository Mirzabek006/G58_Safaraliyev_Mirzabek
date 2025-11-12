package service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import entity.Albums;
import entity.Singer;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static AppUtills.AppUtills.intScanner;
import static AppUtills.AppUtills.strScanner;
import static service.SingersService.*;

public class AlbumsService {
    public static void run() throws IOException, URISyntaxException, InterruptedException {
        w:while (true) {
            System.out.println("""
                    1.create new Albums
                    2.show Albums
                    3.show Albums Id
                    4.update Albums
                    5.delete Albums
                    6.user Name Country Albums
                    7.Back to Albums
                    """);
            switch (intScanner.nextInt()) {
                case 1->{
                    createNewAlbums();
                }
                case 2->{
                    showAlbums();
                }
                case 3->{
                    showAlbumsId();
                }
                case 4->{
                    updateAlbums();
                }
                case 5->{
                    deleteAlbums();
                }
                case 6->{
                    userNameCountryAlbums();
                }
                case 7->{
                    break w;
                }
                default -> System.out.println("Error");
            }
        }
    }

    private static void userNameCountryAlbums() {
    }


    private static void deleteAlbums() throws IOException, InterruptedException, URISyntaxException {
        System.out.println("Enter Singer's ID");
        long albumsId = intScanner.nextLong();
        String url = "http://localhost:5050/api/albums/" + albumsId;
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .DELETE()
                .build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        int status = response.statusCode();
        if (status == 204) {
            System.out.println("Deleted Singers Id");
        } else {
            System.out.println("Error");

    }
    }

    private static void updateAlbums() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter Singer's ID");
        long albumsId = intScanner.nextLong();
        System.out.println("Enter Singer's name");
        String name=strScanner.nextLine();
        System.out.println("Enter Singer's birth year");
        int birthYear=intScanner.nextInt();
        System.out.println("Enter Singer's country");
        String country=intScanner.nextLine();
        System.out.println("Enter Albums's title");
        String title=strScanner.nextLine();
        System.out.println("Enter Albums's release-year");
        String releaseYear=intScanner.nextLine();
        System.out.println("Enter Albums's price");
        double price=intScanner.nextDouble();


        Singer singer= Singer.builder()
                .name(name)
                .birthYear(birthYear)
                .country(country)
                .build();
        Albums albums= Albums.builder()
                .title(title)
                .singer(singer)
                .releaseYear(releaseYear)
                .price(price)

                .build();
        Gson gson=new GsonBuilder().create();
        String json=gson.toJson(albums,Albums.class);
        String url="http://localhost:5050/api/albums/"+albumsId;
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request= HttpRequest.newBuilder()
                .uri(new URI(url))
                .header("Content-Type","application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response= client.send(request, HttpResponse.BodyHandlers.ofString());
        String responseBody=response.body();

       Albums albums1=gson.fromJson(responseBody,Albums.class);

        System.out.println(albums1);




    }

    private static void showAlbumsId() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter Singer's ID");
        long albumsid = intScanner.nextLong();
        String url="http://localhost:5050/api/albums/"+albumsid;
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .GET()
                .build();
        HttpResponse<String> response=client.send(request, HttpResponse.BodyHandlers.ofString());
        String responseBody=response.body();
        if(responseBody==null || responseBody.isEmpty()){
            System.out.println(responseBody.isEmpty());
        }else {
            Gson gson = new GsonBuilder().create();
            Albums albums = gson.fromJson(responseBody, Albums.class);
            System.out.println(albums);
        }
    }

    private static void showAlbums() throws URISyntaxException, IOException, InterruptedException {
        String url="http://localhost:5050/api/albums";
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .GET()
                .build();
        HttpResponse<String> response=client.send(request, HttpResponse.BodyHandlers.ofString());
        String responseBody=response.body();
        Gson gson=new GsonBuilder().create();
        Albums[] albums=gson.fromJson(responseBody,Albums[].class);
        for (Albums singer:albums) {
            System.out.println(albums);
        }

    }

    private static void createNewAlbums() throws URISyntaxException, IOException, InterruptedException {

        System.out.println("Enter Singer's name");
        String name=strScanner.nextLine();
        System.out.println("Enter Singer's birth year");
        int birthYear=intScanner.nextInt();
        System.out.println("Enter Singer's country");
        String country=intScanner.nextLine();
        System.out.println("Enter Albums's title");
        String title=strScanner.nextLine();
        System.out.println("Enter Albums's release-year");
        String releaseYear=intScanner.nextLine();
        System.out.println("Enter Albums's price");
        double price=intScanner.nextDouble();


        Singer singer= Singer.builder()
                .name(name)
                .birthYear(birthYear)
                .country(country)
                .build();
        Albums albums= Albums.builder()
                .title(title)
                .singer(singer)
                .releaseYear(releaseYear)
                .price(price)
                .build();
        Gson gson=new GsonBuilder().create();
        String json=gson.toJson(albums,Albums.class);
        String url="http://localhost:5050/api/albums";
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request= HttpRequest.newBuilder()
                .uri(new URI(url))
                .header("Content-Type","application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> response= client.send(request, HttpResponse.BodyHandlers.ofString());
        String responseBody=response.body();

        Albums albums1=gson.fromJson(responseBody,Albums.class);

        System.out.println(albums1);


    }
    
}
