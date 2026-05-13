package com.CarRentalSystem.service;

import com.CarRentalSystem.enums.CarType;
import com.CarRentalSystem.model.Car;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface CarService {
    List<Car> searchByType(CarType type);
    List<Car> searchByBrand(String brand);
    List<Car> searchByPriceRange(BigDecimal minAmount, BigDecimal maxAmount);
    List<Car> getAllAvailableCars(LocalDate startDate, LocalDate endDate);
}
