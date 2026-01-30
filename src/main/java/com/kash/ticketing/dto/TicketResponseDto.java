package com.kash.ticketing.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class TicketResponseDto {
    
    private Long id;
    private String title;
    private String description;
    private String priority;    
    private String status;
    private String createdBy;
    private LocalDateTime createdAt;
}
