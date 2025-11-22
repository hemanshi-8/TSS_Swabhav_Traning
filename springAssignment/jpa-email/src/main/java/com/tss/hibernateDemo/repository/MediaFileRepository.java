package com.tss.hibernateDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tss.hibernateDemo.entity.MediaFile;

public interface MediaFileRepository extends JpaRepository<MediaFile, Long> {
}
