package org.example.galleryapp.Service;


import lombok.RequiredArgsConstructor;
import org.example.galleryapp.Model.Media;
import org.example.galleryapp.Repo.MediaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MediaService {

    private final CloudinaryService cloudinaryService;
    private final MediaRepository mediaRepository;

    // Upload and save metadata in MongoDB
    public Media uploadMedia(MultipartFile file) throws IOException {
        Map uploadResult = cloudinaryService.uploadFile(file);

        Media media = new Media();
        media.setFileName(file.getOriginalFilename());
        media.setFileType(file.getContentType());
        media.setFileUrl(uploadResult.get("url").toString());

        return mediaRepository.save(media);
    }

    // List all media files
    public List<Media> getAllMedia() {
        return mediaRepository.findAll();
    }

    // Delete media (from Cloudinary and MongoDB)
    public boolean deleteMedia(String id) throws IOException {
        Optional<Media> mediaOptional = mediaRepository.findById(id);
        if (mediaOptional.isPresent()) {
            Media media = mediaOptional.get();

            // Extract public ID from Cloudinary URL (for deletion)
            String url = media.getFileUrl();
            String publicId = url.substring(url.lastIndexOf("/") + 1, url.lastIndexOf("."));

            cloudinaryService.deleteFile(publicId);
            mediaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

