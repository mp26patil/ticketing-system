package com.kash.ticketing.service.impl;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.kash.ticketing.dto.TicketRequestDto;
import com.kash.ticketing.dto.TicketResponseDto;
import com.kash.ticketing.entity.Ticket;
import com.kash.ticketing.entity.User;
import com.kash.ticketing.exception.TicketNotFoundException;
import com.kash.ticketing.repository.TicketRepository;
import com.kash.ticketing.service.TicketService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TicketServiceImpl implements TicketService {

    private final TicketRepository ticketRepository;
    private final com.kash.ticketing.repository.UserRepository userRepository;

    @Override
    public TicketResponseDto createTicket(TicketRequestDto ticketRequestDto) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found with username: " + username));
        
        Ticket ticket = Ticket.builder()
                .title(ticketRequestDto.getTitle())
                .description(ticketRequestDto.getDescription())
                .status(com.kash.ticketing.entity.enums.TicketStatus.OPEN)
                .priority(ticketRequestDto.getPriority())
                .createdBy(user)
                .createdAt(LocalDateTime.now())
                .build();

        // Save the ticket to the database
        Ticket savedTicket = ticketRepository.save(ticket);
        return toResponseDto(savedTicket);
    }

    @Override
    public TicketResponseDto getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id).orElseThrow(() -> new TicketNotFoundException("Ticket not found with id: " + id));    
        return new TicketResponseDto(id, ticket.getTitle(), ticket.getDescription(), ticket.getPriority().name(), ticket.getStatus().name(), null, ticket.getCreatedAt());    
    }

    @Override
    public Page<TicketResponseDto> getAllTickets(int page, int size) {

        org.springframework.security.core.Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_ADMIN"));

        Page<Ticket> ticketPage;        
        
        if (isAdmin) {
            ticketPage = ticketRepository.findAll(org.springframework.data.domain.PageRequest.of(page, size));
        } else {
            ticketPage = ticketRepository.findByCreatedByUsername(username, org.springframework.data.domain.PageRequest.of(page, size));
        }

        return ticketPage.map(this::toResponseDto);
    }

    @Override
    public TicketResponseDto updateTicket(Long id, TicketRequestDto ticketRequestDto) {
        
        throw new UnsupportedOperationException("Unimplemented method 'updateTicket'");
    }

    @Override
    public void deleteTicket(Long id) {
        
        throw new UnsupportedOperationException("Unimplemented method 'deleteTicket'");
    }

    private TicketResponseDto toResponseDto(Ticket ticket) {
        return new TicketResponseDto(
                ticket.getId(),
                ticket.getTitle(),
                ticket.getDescription(),
                ticket.getPriority().name(),
                ticket.getStatus().name(),
                ticket.getCreatedBy().getUsername(),
                ticket.getCreatedAt()
        );
    }

}
