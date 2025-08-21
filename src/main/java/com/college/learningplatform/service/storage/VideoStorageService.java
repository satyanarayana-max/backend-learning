package com.college.learningplatform.service.storage;

import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

public interface VideoStorageService {
    String store(MultipartFile file) throws IOException;
    File load(String filePath);
}
