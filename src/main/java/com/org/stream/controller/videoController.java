package com.org.stream.controller;

import com.org.stream.TransactionPractice.TransactionService;
import com.org.stream.dto.videoDTO;
import com.org.stream.entity.videoEntity;
import com.org.stream.service.videoService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/video")
public class videoController {
    
    @Autowired
    private videoService videoServ;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping("/")
    public String getMessage(){
        return "hello";
    }
    
    @GetMapping("/getAll")
    public ResponseEntity<List<videoDTO>> findAllVideos(){
        List<videoEntity> result= videoServ.giveAllVideosDetails();


       List<videoDTO> list=  result.stream()
               .map(video -> modelMapper.map(video, videoDTO.class))
               .toList();
       return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PutMapping("/likevideo/{id}")
    public ResponseEntity<Integer> likesTillNow(@PathVariable Integer id){
        //System.out.println(id);
      Integer currentLikes=  videoServ.likeVideo(id);
      return new ResponseEntity<>(currentLikes, HttpStatus.OK);
    }

    @GetMapping("/watch/{id}")
    public ResponseEntity<String> showVideo(@PathVariable Integer id) {
        String currentLikes=  videoServ.showVideo(id);
      return new ResponseEntity<>(currentLikes, HttpStatus.OK);
        }


        //Watch History
    @Autowired
        TransactionService transactionService;

    @GetMapping("/transaction")
    public String ShowMesageForTransaction(){
        return transactionService.TempTransaction();
    }



}
