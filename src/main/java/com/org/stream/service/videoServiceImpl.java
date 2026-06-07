package com.org.stream.service;

import com.org.stream.entity.videoEntity;
import com.org.stream.exception.ResourceNotFoundException;
import com.org.stream.repository.videoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class videoServiceImpl implements videoService{

    @Autowired
    private videoRepository videoRepo;

    @Override
    public String showMessage() {
        return "hello world";
    }

    @Override
    public List<videoEntity> giveAllVideosDetails() {
        List<videoEntity> allVideos=videoRepo.findAll();

        if(allVideos.isEmpty()){
            throw new ResourceNotFoundException("No video Found");
        }
        return allVideos;
    }

    @Override
    public Integer likeVideo(Integer id) {
        videoEntity videoDetails= videoRepo.getById(id);
        Integer currentLike=videoDetails.getLikes();
        videoDetails.setLikes(currentLike+1);

        videoEntity savedLike= videoRepo.save(videoDetails);
        return savedLike.getLikes();
    }

    public String showVideo(Integer vid){
        videoEntity video= videoRepo.getById(vid);
        String videoLink=video.getTitle();
        return  videoLink;
    }

}
