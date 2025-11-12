package main;

import service.AlbumsService;
import service.SingersService;

import java.io.IOException;
import java.net.URISyntaxException;

import static AppUtills.AppUtills.intScanner;

public class Main {
    public static void run() throws URISyntaxException, IOException, InterruptedException {
       w: while(true) {
           System.out.println("""
                   1.SingersService
                   2.AlbumsSerice
                   3.Exit
                   
                   """);
           switch (intScanner.nextInt()) {
               case 1 ->{
                   SingersService.run();
               }
               case 2 ->{
                   AlbumsService.run();
               }
               case 3 ->{
                   System.out.println("Exit");
                   break w;
               }
               default ->
                   System.out.println("Error");

           }
       }
    }
}
