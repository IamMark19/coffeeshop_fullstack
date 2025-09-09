package com.coffeeshop;

import com.coffeeshop.model.Product;
import com.coffeeshop.model.Role;
import com.coffeeshop.repository.ProductRepository;
import com.coffeeshop.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CoffeeShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoffeeShopApplication.class, args);
    }

    @Bean
    CommandLineRunner run(RoleRepository roleRepository, ProductRepository productRepository) {
        return args -> {
            // Add roles
            if (roleRepository.findByName("ROLE_USER").isEmpty()) {
                roleRepository.save(new Role("ROLE_USER"));
            }
            if (roleRepository.findByName("ROLE_MANAGER").isEmpty()) {
                roleRepository.save(new Role("ROLE_MANAGER"));
            }

            // Add products
            if (productRepository.count() == 0) {
                Product p1 = new Product();
                p1.setName("Espresso");
                p1.setDescription("A strong, full-bodied coffee.");
                p1.setPrice(2.50);
                p1.setImageUrl("https://images.unsplash.com/photo-1511920183353-3c9c354320d1");
                p1.setStock(100);
                productRepository.save(p1);

                Product p2 = new Product();
                p2.setName("Latte");
                p2.setDescription("Espresso with steamed milk.");
                p2.setPrice(3.50);
                p2.setImageUrl("https://images.unsplash.com/photo-1561882468-91101f2e5f87");
                p2.setStock(100);
                productRepository.save(p2);

                Product p3 = new Product();
                p3.setName("Cappuccino");
                p3.setDescription("Espresso, hot milk, and a steamed milk foam.");
                p3.setPrice(3.50);
                p3.setImageUrl("https://images.unsplash.com/photo-1557006029-765c5d38b696");
                p3.setStock(100);
                productRepository.save(p3);
            }
        };
    }
}
