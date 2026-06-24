package com.example.service;

import com.example.common.Result;
import org.springframework.web.multipart.MultipartFile;

public interface UploadService {
    Result<?> uploadImage(MultipartFile file);
    Result<?> uploadFile(MultipartFile file);
}
