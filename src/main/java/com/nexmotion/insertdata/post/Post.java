package com.nexmotion.insertdata.post;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Post {
    private int postid;
    private int boardcode;
    private String postauthor;
    private String posttitle;
    private LocalDateTime postdate;
    private LocalDateTime postmodificationdate;
    private String postcontent;
    private int posthit;
    private String postdeleteyn;

}
