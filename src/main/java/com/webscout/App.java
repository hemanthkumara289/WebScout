package com.webscout;

import java.io.IOException;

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

        Elements books = document.select("article.product_pod");

        System.out.println("\nTotal books found: " + books.size());

        Element firstBook = books.first();

        if (firstBook != null) {
            String title = firstBook.select("h3 a").attr("title");
            String price = firstBook.select(".price_color").text();

            System.out.println("\nFirst book:");
            System.out.println("Title: " + title);
            System.out.println("Price: " + price);
        }
    }
}
