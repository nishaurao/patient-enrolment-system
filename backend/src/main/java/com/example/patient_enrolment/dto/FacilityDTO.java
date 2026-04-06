package com.example.patient_enrolment.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FacilityDTO {

    @NotBlank(message = "Code is required")
    private String code;

    @NotBlank(message = "HPI Organisation ID is required")
    private String hpiOrganisationId;

    @NotBlank(message = "Enrolment Provider Reference is required")
    private  String enrolmentProviderReference;
}