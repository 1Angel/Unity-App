package com._Angel.UnityBE.Features.Address;

import org.springframework.stereotype.Component;

@Component
public class AddressMapper {
    
    public AddressEntity ToEntity(CreateAddressDto addressDto){
        return AddressEntity.builder()
        .location(addressDto.getLocation())
        .latitude(addressDto.getLatitude())
        .longitude(addressDto.getLongitude())
        .build();
    }

    public AddressDto ToDto(AddressEntity entity){
        return new AddressDto(entity.getLocation(), entity.getLatitude(), entity.getLongitude());
    }
}
