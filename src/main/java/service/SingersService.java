package service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import entity.Singer;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.rmi.NoSuchObjectException;

import static AppUtills.AppUtills.intScanner;
import static AppUtills.AppUtills.strScanner;

public class SingersService {
    public static void run() throws URISyntaxException, IOException, InterruptedException {
        w:while (true) {
            System.out.println("""
                    1.create new Singers
                    2.show Singers
                    3.show Singers Id
                    4.update Singers
                    5.delete Singers
                    6.user Name Country Singers
                    7.Back to Service
                    """);
            switch (intScanner.nextInt()) {
                case 1->{
                    createNewSingers();
                }
                case 2->{
                    showSingers();
                }
                case 3->{
                    showSingersId();
                }
                case 4->{
                    updateSingers();
                }
                case 5->{
                    deleteSingers();
                }
                case 6->{
                    userNameCountrySingers();
                }
                case 7->{
                    break w;
                }
                default -> System.out.println("Error");
            }
        }
    }

    private static void userNameCountrySingers() {

    }

    private static void deleteSingers() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter Singer's ID");
        long singerid = intScanner.nextLong();
        String url="http://localhost:5050/api/singers/"+singerid;
        HttpClient client = HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .build();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .DELETE()
                .build();
        HttpResponse<String> response=client.send(request, HttpResponse.BodyHandlers.ofString());
        int status=response.statusCode();
        if(status==204){
            System.out.println( "Deleted Singers Id" );
        }else {
            System.out.println( "Error");
        }


    }

    private static void updateSingers() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter Singer's ID");
        long singerid = intScanner.nextLong();
        System.out.println("Enter Singer's name");
        String name=strScanner.nextLine();
        System.out.println("Enter Singer's birth year");
        int birthYear=intScanner.nextInt();
        String country=intScanner.nextLine();
        Singer singer= Singer.builder()
                .name(name)
                .birthYear(birthYear)
                .country(country)
                .build();
        Gson gson=new GsonBuilder().create();
        String json=gson.toJson(singer,Singer.class);
        String url="http://localhost:5050/api/singers/"+singerid;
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
        Singer singer1=gson.fromJson(responseBody,Singer.class);
    }

    private static void showSingersId() throws IOException, InterruptedException, URISyntaxException {
        System.out.println("Enter Singer's ID");
        long singerid = intScanner.nextLong();
        String url="http://localhost:5050/api/singers/"+singerid;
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
          Gson gson=new GsonBuilder().create();
          Singer singer=gson.fromJson(responseBody,Singer.class);
          System.out.println(singer);
      }
        System.out.println("Singer's ID is: ");
    }

    private static void showSingers() throws URISyntaxException, IOException, InterruptedException {
        String url="http://localhost:5050/api/singers";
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
        Singer[] singers=gson.fromJson(responseBody,Singer[].class);
        for (Singer singer:singers) {
            System.out.println(singer);
        }
    }

    private static void createNewSingers() throws URISyntaxException, IOException, InterruptedException {
        System.out.println("Enter Singer's name");
        String name=strScanner.nextLine();
        System.out.println("Enter Singer's birth year");
        int birthYear=intScanner.nextInt();
        String country=intScanner.nextLine();
  Singer singer= Singer.builder()
          .name(name)
          .birthYear(birthYear)
          .country(country)
          .build();
  Gson gson=new GsonBuilder().create();
  String json=gson.toJson(singer,Singer.class);
  String url="http://localhost:5050/api/singers";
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
  Singer singer1=gson.fromJson(responseBody,Singer.class);

        System.out.println(singer1);

    }
}
