package com.example.resilience.Foult.component;
import com.example.resilience.Foult.model.Product;
import com.example.resilience.Foult.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(ProductRepository productRepository) {
        return args -> {
            productRepository.save(new Product("Laptop", 80000.0));
            productRepository.save(new Product("Mobile", 25000.0));
            productRepository.save(new Product("Headphones", 2000.0));
            productRepository.save(new Product("Monitor", 15000.0));
            productRepository.save(new Product("Keyboard", 1200.0));
            productRepository.save(new Product("Mouse", 800.0));
            productRepository.save(new Product("Tablet", 18000.0));
        };
    }
}
