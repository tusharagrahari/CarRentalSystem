package com.CarRentalSystem.service;

import com.CarRentalSystem.model.User;

import java.time.LocalDate;

public interface UserService {
    public User addUser(String name, String contactNo, String email, String driverLicenceNo, LocalDate licenceExpiryDate);
}
