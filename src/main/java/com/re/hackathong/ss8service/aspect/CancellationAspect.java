package com.re.hackathong.ss8service.aspect;

import com.re.hackathong.ss8service.entity.Flight;
import com.re.hackathong.ss8service.entity.Ticket;
import com.re.hackathong.ss8service.repository.FlightRepository;
import com.re.hackathong.ss8service.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class CancellationAspect {

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;

    @Before(
            "execution(* com.example.service.TicketService.cancelTicket(..))"
    )
    public void validateCancel(
            JoinPoint joinPoint) {

        Long ticketId =
                (Long) joinPoint.getArgs()[0];

        Ticket ticket =
                ticketRepository.findById(ticketId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Ticket not found"));

        Flight flight =
                flightRepository.findById(
                                ticket.getFlightId())
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Flight not found"));

        long hours =
                Duration.between(
                                LocalDateTime.now(),
                                flight.getDepartureTime())
                        .toHours();

        if(hours < 24){
            throw new RuntimeException(
                    "Cannot cancel ticket within 24 hours");
        }
    }
}