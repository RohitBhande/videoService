package com.org.stream;

import com.org.stream.service.videoServiceImpl;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class VideoServiceApplicationTests {

    @Autowired
    videoServiceImpl videoService;

    @Test
    void getMessage(){
       String message= videoService.showMessage();
        assertEquals("hello world", message);
    }

}
