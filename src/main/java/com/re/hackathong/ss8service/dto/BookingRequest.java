package com.re.hackathong.ss8service.dto;

import jakarta.validation.constraints.NotBlank;

public class BookingRequest {

    @NotBlank(message = "Flight number không được trống")
    private String flightNumber;

    @NotBlank(message = "Passenger name không được trống")
    private String passengerName;

    // getter setter
}