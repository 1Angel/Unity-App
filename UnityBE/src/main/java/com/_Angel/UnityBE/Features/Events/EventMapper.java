package com._Angel.UnityBE.Features.Events;

import org.springframework.stereotype.Component;

import com._Angel.UnityBE.Features.Address.AddressMapper;
import com._Angel.UnityBE.Features.Events.Dtos.CreateEventDto;
import com._Angel.UnityBE.Features.Events.Dtos.EventDto;
import com._Angel.UnityBE.Features.Events.Entities.EventEntity;
import com._Angel.UnityBE.Features.EventsTypes.EventTypeMapper;

@Component
public class EventMapper {
    
    private final AddressMapper addressMapper;
    private final EventTypeMapper eventTypeMapper;

    public EventMapper(AddressMapper addressMapper, EventTypeMapper eventTypeMapper) {
        this.addressMapper = addressMapper;
        this.eventTypeMapper = eventTypeMapper;
    }

    public EventEntity ToEntity(CreateEventDto createEventDto){
        return EventEntity.builder()
        .title(createEventDto.getTitle())
        .description(createEventDto.getDescription())
        .webUrl(createEventDto.getWebUrl())
        .build();
    }

    public EventDto ToDto(EventEntity entity){
        return new EventDto(entity.getId(), 
        entity.getTitle(), 
        entity.getDescription(), 
        entity.getWebUrl(), 
        addressMapper.ToDto(
        entity.getAddressEntity()),
        eventTypeMapper.ToDto(entity.getEventTypeEntities()),
        entity.getCreatedDate(), 
        entity.getUpdatedDate());
    }
}
