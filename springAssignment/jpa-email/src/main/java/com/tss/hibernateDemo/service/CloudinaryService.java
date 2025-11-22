package com.tss.hibernateDemo.service;

import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.tss.hibernateDemo.entity.MediaFile;
import com.tss.hibernateDemo.repository.MediaFileRepository;

@Service
public class CloudinaryService {

    @Autowired
    private Cloudinary cloudinary;

    @Autowired
    private MediaFileRepository mediaFileRepository;

    public MediaFile uploadFile(MultipartFile file) throws IOException {
        try {
            Map<String, Object> uploadResult = cloudinary.uploader().upload(
                    file.getBytes(),
                    ObjectUtils.asMap("resource_type", "auto")
            );

            MediaFile mediaFile = new MediaFile();
            mediaFile.setFileName(file.getOriginalFilename());
            mediaFile.setContentType(file.getContentType());
            mediaFile.setUrl(uploadResult.get("secure_url").toString());

            return mediaFileRepository.save(mediaFile);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Cloudinary upload failed: " + e.getMessage());
        }
    }

    public MediaFile getFile(Long id) {
        return mediaFileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found with id " + id));
    }
}
