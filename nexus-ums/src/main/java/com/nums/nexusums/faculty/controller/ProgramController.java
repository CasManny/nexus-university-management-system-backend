package com.nums.nexusums.faculty.controller;

import com.nums.nexusums.faculty.service.ProgramService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/programs")
public class ProgramController {
    private final ProgramService programService;
}
