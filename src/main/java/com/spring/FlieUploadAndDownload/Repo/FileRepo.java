package com.spring.FlieUploadAndDownload.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.FlieUploadAndDownload.Entity.FileEntity;

public interface FileRepo extends JpaRepository<FileEntity, Long> {

}
