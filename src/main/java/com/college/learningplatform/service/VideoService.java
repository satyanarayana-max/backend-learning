package com.college.learningplatform.service;

import com.college.learningplatform.dto.VideoDTO;
import com.college.learningplatform.entity.Video;
import com.college.learningplatform.entity.Course;
import com.college.learningplatform.repository.VideoRepository;
import com.college.learningplatform.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import com.college.learningplatform.mapper.VideoMapper;

@Service
public class VideoService {
    @Autowired
    private VideoRepository videoRepository;
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private com.college.learningplatform.service.storage.VideoStorageService videoStorageService;

    public List<VideoDTO> getVideosByCourse(Long courseId) {
        return videoRepository.findByCourseId(courseId).stream().map(VideoMapper::toDTO).collect(Collectors.toList());
    }

    public VideoDTO uploadVideo(Long courseId, MultipartFile file, String title, String description) throws IOException {
        Optional<Course> courseOpt = courseRepository.findById(courseId);
        if (courseOpt.isEmpty()) throw new RuntimeException("Course not found");
        String filePath = videoStorageService.store(file);
        Video video = new Video();
        video.setTitle(title);
        video.setDescription(description);
        video.setFilePath(filePath);
        video.setCourse(courseOpt.get());
        return VideoMapper.toDTO(videoRepository.save(video));
    }

    public File getVideoFile(Long videoId) {
        Video video = videoRepository.findById(videoId).orElseThrow(() -> new RuntimeException("Video not found"));
        return videoStorageService.load(video.getFilePath());
    }

    // Mapping now handled by VideoMapper
}
