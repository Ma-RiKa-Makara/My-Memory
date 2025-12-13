package com.mindvault.my_memory.repository;

import com.mindvault.my_memory.model.Memory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemoryRepository extends JpaRepository<Memory, Long> {
    Page<Memory> findByUserId(Long userId, Pageable pageable);

    Optional<Memory> findByUserIdAndId(Long userId, Long id);
}
