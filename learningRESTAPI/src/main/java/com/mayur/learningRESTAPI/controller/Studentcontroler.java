package com.mayur.learningRESTAPI.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mayur.learningRESTAPI.dto.StudentDto;

@RestController
public class Studentcontroler {
    @GetMapping("/student")
    public StudentDto getStudent() {
        return new StudentDto(4l, "Mayur", "mayurpatil.emial");

    }
}