package com.ganache.mp_problem.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProblemRequest {

    private String title;
    private String description;
    private String difficulty;
    private Integer timeLimitSeconds;
    private String boilerplate;
    private String editorial;
    private String solution;
}