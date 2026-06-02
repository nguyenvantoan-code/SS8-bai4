package com.re.hackathong.ss8service.service;

import com.re.hackathong.ss8service.entity.Flight;
import com.re.hackathong.ss8service.entity.Ticket;
import com.re.hackathong.ss8service.repository.FlightRepository;
import com.re.hackathong.ss8service.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final FlightRepository flightRepository;
    private final TicketRepository ticketRepository;

    public Ticket bookTicket(
            String flightNumber,
            String passengerName) {

        Flight flight =
                flightRepository
                        .findByFlightNumber(flightNumber)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Flight not found"));

        if(flight.getAvailableSeats() <= 0){
            throw new RuntimeException("No seats available");
        }

        flight.setAvailableSeats(
                flight.getAvailableSeats() - 1);

        flightRepository.save(flight);

        Ticket ticket = new Ticket();

        ticket.setPassengerName(passengerName);
        ticket.setFlightId(flight.getId());
        ticket.setStatus("BOOKED");

        return ticketRepository.save(ticket);
    }
    public void cancelTicket(Long ticketId) {

        Ticket ticket =
                ticketRepository.findById(ticketId)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Ticket not found"));

        ticket.setStatus("CANCELED");

        ticketRepository.save(ticket);
    }
}