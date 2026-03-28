package com.ctbe.melatwoldegiorgis;

import com.ctbe.melatwoldegiorgis.model.Product;
import com.ctbe.melatwoldegiorgis.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class melatwoldegiorgisApplication {
    public static void main(String[] args) {
        SpringApplication.run(melatwoldegiorgisApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Laptop", 1200.00));
            repo.save(new Product("Monitor", 350.00));
            repo.save(new Product("Keyboard", 85.00));
        };
    }
}
