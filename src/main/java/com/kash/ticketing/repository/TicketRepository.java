package com.kash.ticketing.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.kash.ticketing.entity.Ticket;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    
    Page<Ticket> findByCreatedByUsername(String username, Pageable pageable);
}
