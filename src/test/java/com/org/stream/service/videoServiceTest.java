package com.org.stream.service;

import com.org.stream.entity.videoEntity;
import com.org.stream.exception.ResourceNotFoundException;
import com.org.stream.repository.videoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class videoServiceTest {

    @Mock
    private videoRepository videoRepo;

    @InjectMocks
    private videoServiceImpl service;

    @Test
    void getAllVideos(){
        videoEntity video= new videoEntity();
        video.setId(1);
        video.setTitle("Java basics");

        when(videoRepo.findAll()).thenReturn(List.of(video));

        List<videoEntity> list= service.giveAllVideosDetails();
        assertEquals(1,list.size());
    }
    @Test
    void getAllVideoException(){
         videoEntity video= new videoEntity();

         when(videoRepo.findAll()).thenReturn(Collections.emptyList());

        ResourceNotFoundException ex=
                assertThrows(ResourceNotFoundException.class, ()-> service.giveAllVideosDetails());
        assertEquals("No video Found",ex.getMessage());
    }


}
