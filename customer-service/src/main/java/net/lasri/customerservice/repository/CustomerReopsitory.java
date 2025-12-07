package net.lasri.customerservice.repository;

import net.lasri.customerservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface CustomerReopsitory extends JpaRepository<Customer, Long> {

}
