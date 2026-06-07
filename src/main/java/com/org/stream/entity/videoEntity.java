package com.org.stream.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "videoEntity")
@Data
public class videoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    private String title;
    private String videoDuration;
    private Integer likes;
    private  String videoULR;

}
