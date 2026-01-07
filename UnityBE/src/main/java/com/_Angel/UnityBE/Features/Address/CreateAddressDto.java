package com._Angel.UnityBE.Features.Address;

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
public class CreateAddressDto {
    @NotEmpty(message = "Location can not be null")
    private String location;

    private Float latitude;

    private Float longitude;
}
