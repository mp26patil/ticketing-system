package com.kash.ticketing.service;

import org.springframework.data.domain.Page;

import com.kash.ticketing.dto.TicketRequestDto;
import com.kash.ticketing.dto.TicketResponseDto;

public interface TicketService {
    
    TicketResponseDto createTicket(TicketRequestDto ticketRequestDto);

    TicketResponseDto getTicketById(Long id);

    Page<TicketResponseDto> getAllTickets(int page, int size);

    TicketResponseDto updateTicket(Long id, TicketRequestDto ticketRequestDto);  

    void deleteTicket(Long id);
}
