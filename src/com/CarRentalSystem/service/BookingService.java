package com.CarRentalSystem.service;

import com.CarRentalSystem.model.Booking;

import java.time.LocalDate;

public interface BookingService {
    Booking createBooking(String carId, LocalDate startDate, LocalDate endDate, String userId);
    Booking modifyBooking(String bookingId, String carId, LocalDate startDate, LocalDate endDate);
    Booking cancelBooking(String bookingId);
}
