package com.profwild.aulaSpring.repositories;

import com.profwild.aulaSpring.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long>{ //interface que provem ferramentas do jpa para uitlizar nas classes
}
