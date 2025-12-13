package com.mindvault.my_memory.config;

import com.mindvault.my_memory.model.Category;
import com.mindvault.my_memory.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class CategorySeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) throws Exception {
        List<String> categories = Arrays.asList(
                "Tour", "Party", "Love", "Family", "Friends", "Study", "Personal");

        for (String name : categories) {
            categoryRepository.findByName(name).orElseGet(() -> {
                Category category = new Category();
                category.setName(name);
                return categoryRepository.save(category);
            });
        }

        System.out.println(" Categories seeded successfully!");
    }
}
