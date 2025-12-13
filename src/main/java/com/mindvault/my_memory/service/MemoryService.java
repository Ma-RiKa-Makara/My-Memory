package com.mindvault.my_memory.service;

import com.mindvault.my_memory.dto.MemoryRequest;
import com.mindvault.my_memory.dto.MemoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MemoryService {

    MemoryResponse create(MemoryRequest request);

    Page<MemoryResponse> findAll(Pageable pageable);

    MemoryResponse findById(Long id);

    MemoryResponse update(Long id, MemoryRequest request);

    void delete(Long id);
}
