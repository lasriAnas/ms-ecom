package net.lasri.inventoryservice;

import net.lasri.inventoryservice.entities.Product;
import net.lasri.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder()
                    .name("laptop").price(15000).quantity(12).build());
            productRepository.save(Product.builder()
                    .name("phone").price(9000).quantity(422).build());
            productRepository.save(Product.builder()
                    .name("tablet").price(12000).quantity(112).build());
        };
    }
}
