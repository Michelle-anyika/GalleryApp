package org.example.galleryapp;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GalleryAppApplication {
    public static void main(String[] args) {
        // Load .env variables
        Dotenv dotenv = Dotenv.load();
        System.setProperty("cloudinary.cloud_name", dotenv.get("cloudinary.cloud_name"));
        System.setProperty("cloudinary.api_key", dotenv.get("cloudinary.api_key"));
        System.setProperty("cloudinary.api_secret", dotenv.get("cloudinary.api_secret"));

        SpringApplication.run(GalleryAppApplication.class, args);
    }
}

