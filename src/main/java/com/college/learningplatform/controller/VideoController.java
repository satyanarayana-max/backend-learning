package com.college.learningplatform.controller;

import com.college.learningplatform.dto.VideoDTO;
import com.college.learningplatform.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/videos")
public class VideoController {
    @Autowired
    private VideoService videoService;

    @GetMapping("/course/{courseId}")
    public List<VideoDTO> getVideosByCourse(@PathVariable Long courseId) {
        return videoService.getVideosByCourse(courseId);
    }

    @PostMapping("/upload/{courseId}")
    public ResponseEntity<VideoDTO> uploadVideo(
            @PathVariable Long courseId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description) throws IOException {
        return ResponseEntity.ok(videoService.uploadVideo(courseId, file, title, description));
    }

    @GetMapping("/download/{videoId}")
    public ResponseEntity<FileSystemResource> downloadVideo(@PathVariable Long videoId) {
        File file = videoService.getVideoFile(videoId);
        FileSystemResource resource = new FileSystemResource(file);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName())
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(resource);
    }
}
