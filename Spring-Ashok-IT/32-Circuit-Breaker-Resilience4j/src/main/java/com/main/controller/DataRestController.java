package com.main.controller;

import com.main.service.DataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DataRestController {

    private final DataService dataService;

    public DataRestController(DataService dataService) {
        this.dataService = dataService;
    }

    @GetMapping("/data")
    public String getData() {

        return dataService.getData();
    }
}