package com.tss.hibernateDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.tss.hibernateDemo.entity.MediaFile;
import com.tss.hibernateDemo.service.CloudinaryService;

@RestController
@RequestMapping("/api/media")
public class MediaFileController {

    @Autowired
    private CloudinaryService cloudinaryService;

    @PostMapping("/upload")
    public ResponseEntity<MediaFile> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            return ResponseEntity.ok(cloudinaryService.uploadFile(file));
        } catch (Exception e) {
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<MediaFile> getFile(@PathVariable Long id) {
        return ResponseEntity.ok(cloudinaryService.getFile(id));
    }
}