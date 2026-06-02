package com.nexora.backend.content.config;

import com.nexora.backend.content.entity.Category;
import com.nexora.backend.content.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {

        List<Category> defaultCategories = List.of(

                Category.builder()
                        .name("Programming")
                        .description("Programming books and resources")
                        .build(),

                Category.builder()
                        .name("Artificial Intelligence")
                        .description("AI books and materials")
                        .build(),

                Category.builder()
                        .name("Machine Learning")
                        .description("Machine learning resources")
                        .build(),

                Category.builder()
                        .name("Mathematics")
                        .description("Mathematics books and papers")
                        .build(),

                Category.builder()
                        .name("Physics")
                        .description("Physics books and papers")
                        .build(),

                Category.builder()
                        .name("Research Papers")
                        .description("Academic and research papers")
                        .build()
        );

        for (Category category : defaultCategories) {

            if (categoryRepository.findByName(category.getName()).isEmpty()) {
                categoryRepository.save(category);
            }
        }
    }
}