package com.mindvault.my_memory.service;

import com.mindvault.my_memory.dto.MemoryRequest;
import com.mindvault.my_memory.dto.MemoryResponse;
import com.mindvault.my_memory.model.Memory;
import com.mindvault.my_memory.model.User;
import com.mindvault.my_memory.repository.MemoryRepository;
import com.mindvault.my_memory.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional

public class MemoryServiceImpl implements MemoryService {

    private final MemoryRepository memoryRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
    }

    @Override
    public MemoryResponse create(MemoryRequest request) {
        User user = getCurrentUser();

        Memory memory = Memory.builder()
                .title(request.getTitle())
                .content(request.getDescription())
                .user(user)
                .build();

        return mapToResponse(memoryRepository.save(memory));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MemoryResponse> findAll(Pageable pageable) {
        User user = getCurrentUser();

        return memoryRepository.findByUserId(user.getId(), pageable)
                .map(this::mapToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public MemoryResponse findById(Long id) {
        User user = getCurrentUser();

        Memory memory = memoryRepository
                .findByUserIdAndId(user.getId(), id)
                .orElseThrow(() -> new EntityNotFoundException("Memory not found"));

        return mapToResponse(memory);
    }

    @Override
    public MemoryResponse update(Long id, MemoryRequest request) {
        User user = getCurrentUser();

        Memory memory = memoryRepository
                .findByUserIdAndId(user.getId(), id)
                .orElseThrow(() -> new EntityNotFoundException("Memory not found"));

        memory.setTitle(request.getTitle());
        memory.setContent(request.getDescription());

        return mapToResponse(memory);
    }

    @Override
    public void delete(Long id) {
        User user = getCurrentUser();

        Memory memory = memoryRepository
                .findByUserIdAndId(user.getId(), id)
                .orElseThrow(() -> new EntityNotFoundException("Memory not found"));

        memoryRepository.delete(memory);
    }

    private MemoryResponse mapToResponse(Memory memory) {
        return MemoryResponse.builder()
                .id(memory.getId())
                .title(memory.getTitle())
                .content(memory.getContent())
                .createdAt(memory.getCreatedAt())
                .updatedAt(memory.getUpdatedAt())
                .build();
    }
}
