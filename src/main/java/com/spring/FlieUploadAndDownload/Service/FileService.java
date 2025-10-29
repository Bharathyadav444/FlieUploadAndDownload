package com.spring.FlieUploadAndDownload.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.spring.FlieUploadAndDownload.Entity.FileEntity;
import com.spring.FlieUploadAndDownload.Repo.FileRepo;

@Service
public class FileService {
	

	    @Autowired
	    private FileRepo fileRepo;

	    public void saveFile(MultipartFile file) throws Exception {
	        FileEntity entity = new FileEntity();
	        entity.setName(file.getOriginalFilename());
	        entity.setType(file.getContentType());
	        entity.setData(file.getBytes());  // ✅ convert to byte array
	        fileRepo.save(entity);
	    }
	}

