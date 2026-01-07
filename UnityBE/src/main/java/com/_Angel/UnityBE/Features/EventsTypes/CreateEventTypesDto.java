package com._Angel.UnityBE.Features.EventsTypes;

import jakarta.validation.constraints.NotEmpty;

public record CreateEventTypesDto(
    
    @NotEmpty(message = "Type is required")
    String name


) {
    
}
