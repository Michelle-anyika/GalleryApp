package org.example.galleryapp.Controller;

import lombok.RequiredArgsConstructor;
import org.example.galleryapp.Model.Media;
import org.example.galleryapp.Service.MediaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/gallery")
@RequiredArgsConstructor
public class MediaController {

    private final MediaService mediaService;

    // ✅ Upload file (image, video, doc)
    @PostMapping("/upload")
    public ResponseEntity<?> uploadMedia(@RequestParam("file") MultipartFile file) {
        try {
            Media media = mediaService.uploadMedia(file);
            return ResponseEntity.ok(media);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Upload failed: " + e.getMessage());
        }
    }

    // 📜 List all uploaded media
    @GetMapping
    public ResponseEntity<List<Media>> getAllMedia() {
        return ResponseEntity.ok(mediaService.getAllMedia());
    }

    // 🗑️ Delete media by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMedia(@PathVariable String id) {
        try {
            boolean deleted = mediaService.deleteMedia(id);
            if (deleted) {
                return ResponseEntity.ok("Media deleted successfully");
            } else {
                return ResponseEntity.status(404).body("Media not found");
            }
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Error deleting media: " + e.getMessage());
        }
    }
}

