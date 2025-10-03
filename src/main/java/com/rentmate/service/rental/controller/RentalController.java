package com.rentmate.service.rental.controller;

import com.rentmate.service.rental.domain.Mapper.RentalMapper;
import com.rentmate.service.rental.domain.dto.RentalRequestDTO;
import com.rentmate.service.rental.domain.dto.RentalResponseDTO;
import com.rentmate.service.rental.domain.entity.Rental;
import com.rentmate.service.rental.service.RentalService;
import com.rentmate.service.rental.shared.exception.UnauthorizedAccessException;
import com.rentmate.service.rental.shared.utility.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/rentals")
@RequiredArgsConstructor
public class RentalController {
    private final RentalService rentalService;
    private final RentalMapper rentalMapper;
    @PostMapping()
    public ResponseEntity<RentalResponseDTO> createRental(@Valid @RequestBody RentalRequestDTO requestDTO,
                                                          @RequestHeader(value = "Idempotency-Key",required = true) UUID idemKey,
                                                          HttpServletRequest request){

        Long renterId = getExtractedId(request);
        Rental mappedRental = rentalMapper.toEntity(requestDTO,renterId);
        Rental rental = rentalService.createRental(mappedRental,idemKey);
        RentalResponseDTO responseDTO = rentalMapper.toDto(rental);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PatchMapping("/{id}/approve")
    public ResponseEntity<RentalResponseDTO> approveRental(@PathVariable Long id,HttpServletRequest request){
        Long ownerId = getExtractedId(request);
        Rental rental =rentalService.approveRental(ownerId,id);
        RentalResponseDTO responseDTO = rentalMapper.toDto(rental);
        return ResponseEntity.ok(responseDTO);
    }
    @PatchMapping("/{id}/reject")
    public ResponseEntity<RentalResponseDTO> rejectRental(@PathVariable Long id,HttpServletRequest request){
        Long ownerId = getExtractedId(request);
        Rental rental =rentalService.rejectRental(ownerId,id);
        RentalResponseDTO responseDTO = rentalMapper.toDto(rental);
        return ResponseEntity.ok(responseDTO);
    }
    @GetMapping("/{id}")
    public ResponseEntity<RentalResponseDTO> getRentalById(@PathVariable Long id){
       Rental rental= rentalService.findById(id);
        RentalResponseDTO responseDTO = rentalMapper.toDto(rental);
        return ResponseEntity.ok(responseDTO);
    }

    private Long getExtractedId(HttpServletRequest request){
        String token = request.getHeader("Authorization");
        if (token == null || token.isEmpty()) {
            throw new UnauthorizedAccessException("Authorization header is missing");
        }

        return JwtUtils.extractUserId(token);
    }




}
