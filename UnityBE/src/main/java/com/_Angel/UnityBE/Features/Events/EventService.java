package com._Angel.UnityBE.Features.Events;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com._Angel.UnityBE.Config.ExceptionHandler.UnityCustomException;
import com._Angel.UnityBE.Features.Address.AddressService;
import com._Angel.UnityBE.Features.Events.Dtos.CreateEventDto;
import com._Angel.UnityBE.Features.Events.Dtos.EventDto;
import com._Angel.UnityBE.Features.Events.Entities.EventEntity;
import com._Angel.UnityBE.Features.EventsTypes.EventsTypeService;

@Service
public class EventService {
    
    private final EventsRepository eventsRepository;
    public EventService(EventsRepository eventsRepository, EventMapper eventMapper, AddressService addressService,
            EventsTypeService eventsTypeService) {
        this.eventsRepository = eventsRepository;
        this.eventMapper = eventMapper;
        this.addressService = addressService;
        this.eventsTypeService = eventsTypeService;
    }

    private final EventMapper eventMapper;
    private final AddressService addressService;
    private final EventsTypeService eventsTypeService;


    public void Create(CreateEventDto createEventDto){
        EventEntity new_event = eventMapper.ToEntity(createEventDto);
        var event = eventsRepository.save(new_event);

        //maybe use events to do this, instead of Dependency Injection
        addressService.Create(createEventDto.getAddress(), event);
        eventsTypeService.Create(createEventDto.getTypes(), event);
    }

    public Page<EventDto> findAll(int pageSize, int pageNumber, String sort, String order){

        Sort.Direction sortDirection = Sort.Direction.fromString(order);
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by(sortDirection, sort));

        return eventsRepository.findAll(pageable).map(eventMapper::ToDto);
    }

    public EventDto findById(Long id){
        return eventsRepository.findById(id)
        .map(eventMapper::ToDto)
        .orElseThrow(()-> new UnityCustomException("NOT_FOUND", HttpStatus.NOT_FOUND));
    }
}
