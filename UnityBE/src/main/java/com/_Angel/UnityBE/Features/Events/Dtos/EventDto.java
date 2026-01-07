package com._Angel.UnityBE.Features.Events.Dtos;

import java.util.Date;
import java.util.List;

import com._Angel.UnityBE.Features.Address.AddressDto;
import com._Angel.UnityBE.Features.EventsTypes.EventTypeDto;

public record EventDto(

      Long id,

      String title,

      String description,

      String webUrl,

      AddressDto addressEntity,

      List<EventTypeDto> eventType,

      Date CreatedDate,

      Date UpdatedDate

) {}
