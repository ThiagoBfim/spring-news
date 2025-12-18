package com.bomfim.spring.controller;

import com.bomfim.spring.model.Application;
import com.bomfim.spring.service.ApplicationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping(value = "/app", version = "v1")
    public ResponseEntity<List<Application>> getApp() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(applicationService.findAll().join());
    }

    @GetMapping(value = "/app", version = "v2")
    public ResponseEntity<List<Application>> getAppV2() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(applicationService.findAllWithoutLimit().join());
    }
}
