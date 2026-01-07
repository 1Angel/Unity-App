package com._Angel.UnityBE.Features.Address;

import org.springframework.stereotype.Service;

import com._Angel.UnityBE.Features.Events.Entities.EventEntity;

@Service
public class AddressService {
    
    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;

    public AddressService(AddressRepository addressRepository) {
        this.addressRepository = addressRepository;
        this.addressMapper = new AddressMapper();
    }

    public void Create(CreateAddressDto addressDto, EventEntity eventEntity){
        AddressEntity address = addressMapper.ToEntity(addressDto);
        address.setEventEntity(eventEntity);
        addressRepository.save(address);
    }
}


