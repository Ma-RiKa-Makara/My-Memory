package com.mindvault.my_memory.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    // For future Memory relationship
    // @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    // private List<Memory> memories;

}
