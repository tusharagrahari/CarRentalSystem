package com.CarRentalSystem.model;

import com.CarRentalSystem.enums.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Booking {
    private String bookingId;
    private User user;
    private Car car;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalPrice;
    private BookingStatus status;
}
