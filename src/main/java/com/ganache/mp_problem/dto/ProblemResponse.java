package com.ganache.mp_problem.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ProblemResponse {

    private Long id;
    private String title;
    private String description;
    private String difficulty;
    private Integer timeLimitSeconds;
    private String boilerplate;
    private String editorial;
    private String solution;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}