package com.college.learningplatform.mapper;

import com.college.learningplatform.dto.VideoDTO;
import com.college.learningplatform.entity.Video;

public class VideoMapper {
    public static VideoDTO toDTO(Video video) {
        VideoDTO dto = new VideoDTO();
        dto.setId(video.getId());
        dto.setTitle(video.getTitle());
        dto.setDescription(video.getDescription());
        dto.setFilePath(video.getFilePath());
        if (video.getCourse() != null) dto.setCourseId(video.getCourse().getId());
        return dto;
    }
}
