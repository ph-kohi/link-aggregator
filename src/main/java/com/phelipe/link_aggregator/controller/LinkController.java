package com.phelipe.link_aggregator.controller;

import com.phelipe.link_aggregator.dto.LinkRequest;
import com.phelipe.link_aggregator.dto.LinkResponse;
import com.phelipe.link_aggregator.service.LinkService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/links")
@RequiredArgsConstructor
public class LinkController {

    private final LinkService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LinkResponse create(@Valid @RequestBody LinkRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<LinkResponse> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public LinkResponse findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public LinkResponse update(@PathVariable Long id, @Valid @RequestBody LinkRequest request) {
        return service.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}