package com.webscout;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class App {
    public static void main(String[] args)
            throws IOException, InterruptedException {

        HttpClientService httpClient = new HttpClientService();

        var response = httpClient.fetch(
                "https://books.toscrape.com/"
        );

        System.out.println("Status: " + response.statusCode());
        System.out.println("Page url: " + response.uri());
        System.out.println("HTML length: " + response.body().length());
        System.out.println("\nHTML Preview:");
        System.out.println(response.body().substring(0, 500));

        Document document = Jsoup.parse(response.body());

        Element nextPage = document.selectFirst("li.next a");

        if (nextPage != null) {
            System.out.println("Next page exists!");
            System.out.println("Next page URL: " + nextPage.attr("href"));
        } else {
            System.out.println("No more pages!");
        }

        Elements books = document.select("article.product_pod");

        List<Book> bookList = new ArrayList<>();

        System.out.println("\nTotal books found: " + books.size());

        Element firstBook = books.first();

        if (firstBook != null) {
            for ( Element book : books){
                String title = book.select("h3 a").attr("title");
                String price = book.select(".price_color").text();

                Book scrapeBook = new Book(title,price);
                
                bookList.add(scrapeBook);

            }
            System.out.println("Books stored: " + bookList.size());

            for( Book book : bookList){
               System.out.println("Title : " + book.getTitle());
               System.out.println("Price : " + book.getPrice());
               System.out.println("-----------------------------------");
            }
        }
    }
}
