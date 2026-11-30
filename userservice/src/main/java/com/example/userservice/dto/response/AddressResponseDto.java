package com.example.userservice.dto.response;

import com.example.userservice.entity.UserAddress;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class AddressResponseDto {

    private Long id;

    private String label;

    private String houseInfo;

    private String area;

    private String city;

    private String state;

    private String country;

    private String pincode;

    private String landmark;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public static AddressResponseDto response(UserAddress address) {
        return new AddressResponseDto(
                address.getId(),
                address.getLabel(),
                address.getHouseInfo(),
                address.getArea(),
                address.getCity(),
                address.getState(),
                address.getCountry(),
                address.getPincode(),
                address.getLandmark(),
                address.getCreatedAt(),
                address.getUpdatedAt()
        );
    }
}
