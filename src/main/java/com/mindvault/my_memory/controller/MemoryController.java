package com.mindvault.my_memory.controller;

import com.mindvault.my_memory.dto.MemoryRequest;
import com.mindvault.my_memory.dto.MemoryResponse;
import com.mindvault.my_memory.service.MemoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/memories")
@RequiredArgsConstructor
public class MemoryController {

    private final MemoryService memoryService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemoryResponse create(@Valid @RequestBody MemoryRequest request) {
        return memoryService.create(request);
    }

    @GetMapping
    public Page<MemoryResponse> getAll(Pageable pageable) {
        return memoryService.findAll(pageable);
    }

    @GetMapping("/{id}")
    public MemoryResponse getById(@PathVariable Long id) {
        return memoryService.findById(id);
    }

    @PutMapping("/{id}")
    public MemoryResponse update(
            @PathVariable Long id,
            @Valid @RequestBody MemoryRequest request) {
        return memoryService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        memoryService.delete(id);
    }
}
