package com.bomfim.spring.controller;

import com.bomfim.spring.model.Application;
import com.bomfim.spring.service.ApplicationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
public class ApplicationParallelController {

    private final ApplicationService applicationService;

    public ApplicationParallelController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping(value = "/app-parallel", version = "v1")
    public List<Application> getAppParallel(@RequestParam(value = "elements", defaultValue = "20") int elements) {
        List<Application> applications = new ArrayList<>();
        try (ExecutorService executorService = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < elements; i++) {
                executorService.execute(() -> {
                    List<Application> values = applicationService.findAll().join();
                    applications.addAll(values);
                });
            }
        }
        return applications;
    }

}
