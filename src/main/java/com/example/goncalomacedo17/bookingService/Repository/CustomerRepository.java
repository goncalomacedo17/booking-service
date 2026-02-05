package com.example.goncalomacedo17.bookingService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.goncalomacedo17.bookingService.Domain.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
