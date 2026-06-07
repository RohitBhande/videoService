package com.org.stream.service;

import com.org.stream.entity.videoEntity;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface videoService {

    public String showMessage();

    public List<videoEntity> giveAllVideosDetails();

    public Integer likeVideo(Integer id);

    public String showVideo(Integer vid);
}
