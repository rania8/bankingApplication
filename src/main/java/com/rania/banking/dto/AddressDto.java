package com.rania.banking.dto;

import com.rania.banking.models.Address;
import com.rania.banking.models.User;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class AddressDto {

    private Integer id;
    private String street;
    private Integer houseNumber;
    private Integer zipCode;
    private String city;
    private String counrty;
    private Integer userId;

    public static AddressDto fromEntity(Address address) {
        return AddressDto.builder()
                .id(address.getId())
                .street(address.getStreet())
                .houseNumber(address.getHouseNumber())
                .zipCode(address.getZipCode())
                .city(address.getCity())
                .counrty(address.getCountry())
                .userId(address.getUser().getId())
                .build();
    }

    public static Address toEntity(AddressDto address) {
        return Address.builder()
                .id(address.getId())
                .street(address.getStreet())
                .houseNumber(address.getHouseNumber())
                .zipCode(address.getZipCode())
                .city(address.getCity())
                .country(address.getCounrty())
                .user(User.builder().id(address.getUserId()).build())
                .build();
    }
}
