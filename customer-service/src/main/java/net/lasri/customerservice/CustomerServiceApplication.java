package net.lasri.customerservice;

import net.lasri.customerservice.entities.Customer;
import net.lasri.customerservice.repository.CustomerReopsitory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {

        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner start(CustomerReopsitory customerReopsitory){
        return args -> {
            customerReopsitory.save(Customer.builder()
                    .firstName("John").lastName("Doe").email("mail@gmail.com").build());
            customerReopsitory.save(Customer.builder()
                    .firstName("Jane").lastName("Doe").email("mail@gmail.com").build());
            customerReopsitory.save(Customer.builder()
                    .firstName("Ilyas").lastName("Aziz").email("mail@gmail.com").build());
        };
    }
}
