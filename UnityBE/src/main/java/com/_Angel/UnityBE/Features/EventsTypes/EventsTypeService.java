package com._Angel.UnityBE.Features.EventsTypes;

import java.util.List;

import org.springframework.stereotype.Service;

import com._Angel.UnityBE.Features.Events.EventsRepository;
import com._Angel.UnityBE.Features.Events.Entities.EventEntity;

@Service
public class EventsTypeService {

    private final EventsTypeRepository eventsTypeRepository;
    private final EventsRepository eventsRepository;
    private final EventTypeMapper eventTypeMapper;

    public EventsTypeService(EventsTypeRepository eventsTypeRepository, EventsRepository eventsRepository,
            EventTypeMapper eventTypeMapper) {
        this.eventsTypeRepository = eventsTypeRepository;
        this.eventsRepository = eventsRepository;
        this.eventTypeMapper = eventTypeMapper;
    }
    public void Create(List<CreateEventTypesDto> createEventTypesDto, EventEntity eventEntity) {
        EventEntity event = eventsRepository.findById(eventEntity.getId()).get();

        for (var types : createEventTypesDto) {
            var type = eventsTypeRepository.findByName(types.name()).orElseGet(() -> {
                EventTypeEntity entity = eventTypeMapper.ToEntity(types);
                return eventsTypeRepository.save(entity);
            });
            event.getEventTypeEntities().add(type);
        }
        eventsRepository.save(event);

    }
}
