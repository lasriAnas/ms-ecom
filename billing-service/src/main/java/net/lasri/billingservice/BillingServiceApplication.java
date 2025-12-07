package net.lasri.billingservice;

import net.lasri.billingservice.entities.Bill;
import net.lasri.billingservice.entities.ProductItem;
import net.lasri.billingservice.repository.BillRepository;
import net.lasri.billingservice.repository.ProductItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@EnableFeignClients
public class BillingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BillingServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner init(BillRepository billRepository, ProductItemRepository productItemRepository) {
        return args -> {
            List<Long> customerIds = List.of(1L, 2L, 3L);
            List<Long> productIds = List.of(1L, 2L, 3L);
            customerIds.forEach(customerId -> {
                Bill bill = new Bill();
                bill.setCustomerId(customerId);
                bill.setBillDate(new Date());
                billRepository.save(bill);
                productIds.forEach(productId -> {
                    ProductItem  productItem = new ProductItem();
                    productItem.setPrice(1000*Math.random()*600);
                    productItem.setQuantity(1+new Random().nextInt(20));
                    productItem.setProductId(productId);
                    productItem.setBill(bill);
                    productItemRepository.save(productItem);
                });
            });
        };
    }

}
