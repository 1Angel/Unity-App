package com._Angel.UnityBE.Features.Events.Dtos;


import java.util.List;

import com._Angel.UnityBE.Features.Address.CreateAddressDto;
import com._Angel.UnityBE.Features.EventsTypes.CreateEventTypesDto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateEventDto {

    @NotEmpty(message = "Title can not be null")
    private String title;

    @NotEmpty(message = "Description cannot be null")
    private String description;

    private String webUrl;

    @Valid
    private CreateAddressDto address;

    @Valid
    private List<CreateEventTypesDto> types;
}
