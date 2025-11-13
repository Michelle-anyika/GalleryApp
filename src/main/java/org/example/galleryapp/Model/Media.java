package org.example.galleryapp.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "media") // MongoDB collection name
public class Media {

    @Id
    private String id; // MongoDB ObjectId as String

    private String fileName;
    private String fileType;
    private String fileUrl;
}

