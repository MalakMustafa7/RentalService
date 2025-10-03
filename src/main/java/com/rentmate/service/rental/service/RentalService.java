package com.rentmate.service.rental.service;

import com.rentmate.service.rental.domain.entity.Rental;
import com.rentmate.service.rental.domain.enumuration.Status;

import java.util.List;
import java.util.UUID;

public interface RentalService {
    Rental createRental(Rental rental , UUID idempotencyKey);
    Rental approveRental(Long ownerId,Long rentalId);
    Rental rejectRental(Long ownerId,Long rentalId);
    Rental findById(Long rentalId);
    List<Rental> findByRenterId(Long renterId);
    List<Rental>  findByOwnerId(Long ownerId);
    List<Rental>  findByStatus(Status status);
    List<Rental> findByRenterIdAndStatus(Long renterId, Status status);
}
