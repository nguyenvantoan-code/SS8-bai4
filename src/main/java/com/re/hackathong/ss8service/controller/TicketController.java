package com.re.hackathong.ss8service.controller;

import com.re.hackathong.ss8service.dto.BookingRequest;
import com.re.hackathong.ss8service.entity.Ticket;
import com.re.hackathong.ss8service.service.TicketService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;

    @PostMapping("/book")
    public Ticket bookTicket(
            @Valid
            @RequestBody
            BookingRequest request) {

        return ticketService.bookTicket(
                request.getFlightNumber(),
                request.getPassengerName());
    }

    @PostMapping("/cancel/{ticketId}")
    public String cancelTicket(
            @PathVariable Long ticketId) {

        ticketService.cancelTicket(ticketId);

        return "Ticket canceled";
    }
}