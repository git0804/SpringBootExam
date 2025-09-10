package com.smhrd.board.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
    @NoArgsConstructor
    @AllArgsConstructor

public class Board {

    private int uid;
    private String b_title;
    private String b_writer;
    private String b_content;
    private String b_img;
    private LocalDateTime b_created_at; // String -> LocalDateTime 으로 변경
}