package com.example.service.impl;

import com.aliyun.oss.OSS;
import com.aliyun.oss.model.PutObjectResult;
import com.example.common.Result;
import com.example.config.OssConfig;
import com.example.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
public class UploadServiceImpl implements UploadService {

    @Autowired private OssConfig ossConfig;
    @Autowired private OSS ossClient;

    @Override
    public Result<?> uploadImage(MultipartFile file) {
        return doUpload(file, "images/");
    }

    @Override
    public Result<?> uploadFile(MultipartFile file) {
        return doUpload(file, "files/");
    }

    private Result<?> doUpload(MultipartFile file, String prefix) {
        try {
            String original = file.getOriginalFilename();
            String ext = original != null ? original.substring(original.lastIndexOf(".")) : ".jpg";
            String key = prefix + UUID.randomUUID() + ext;
            PutObjectResult result = ossClient.putObject(ossConfig.getBucketName(), key, file.getInputStream());
            String url = "https://" + ossConfig.getBucketName() + "." + ossConfig.getEndpoint() + "/" + key;
            return Result.success(new HashMap<String, Object>(){{put("url", url); put("key", key);}});
        } catch (IOException e) {
            return Result.error("上传失败: " + e.getMessage());
        }
    }
}
