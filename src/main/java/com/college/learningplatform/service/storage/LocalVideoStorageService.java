package com.college.learningplatform.service.storage;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

@Service
public class LocalVideoStorageService implements VideoStorageService {
    private static final String VIDEO_STORAGE_PATH = "C:/LearningPlatform/videos/";

    @Override
    public String store(MultipartFile file) throws IOException {
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        File dest = new File(VIDEO_STORAGE_PATH + fileName);
        dest.getParentFile().mkdirs();
        file.transferTo(dest);
        return dest.getAbsolutePath();
    }

    @Override
    public File load(String filePath) {
        return new File(filePath);
    }
}
