package org.example.galleryapp.Repo;


import org.example.galleryapp.Model.Media;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MediaRepository extends MongoRepository<Media, String> {
}

