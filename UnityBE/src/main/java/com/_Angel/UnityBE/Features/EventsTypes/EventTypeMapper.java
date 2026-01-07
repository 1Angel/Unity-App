package com._Angel.UnityBE.Features.EventsTypes;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Component;

@Component
public class EventTypeMapper {
    
    public List<EventTypeDto> ToDto(Set<EventTypeEntity> entity){
        return entity
        .stream()
        .map(x->  new EventTypeDto(x.getId(), x.getName()))
        .toList();
    }

    public EventTypeEntity ToEntity(CreateEventTypesDto createEventTypesDto){
        return EventTypeEntity
            .builder()
            .name(createEventTypesDto.name())
            .build();
    }
}
