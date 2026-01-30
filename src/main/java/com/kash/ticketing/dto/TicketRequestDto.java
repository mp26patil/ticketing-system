package com.kash.ticketing.dto;

import com.kash.ticketing.entity.enums.TicketPriority;
import com.kash.ticketing.entity.enums.TicketStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TicketRequestDto {
    
    @NotBlank(message = "Title is required")
    private String title;
    @NotBlank(message = "Description is required")  
    private String description; 
    @NotNull(message = "Priority is required")
    private TicketPriority priority;
}

