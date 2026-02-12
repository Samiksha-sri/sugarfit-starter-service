package com.sugarfit.template.controller;

import com.sugarfit.template.model.DataResponse;
import com.sugarfit.template.service.DataService;
import jakarta.validation.Valid;
import com.sugarfit.template.model.DataRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@Validated
@RequestMapping("/example")
public class DataController {

    private final DataService dataService;
    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    @Validated
    public DataResponse example(@Valid @RequestBody final DataRequest dataRequest) {
        return dataService.example(dataRequest);
    }

}
