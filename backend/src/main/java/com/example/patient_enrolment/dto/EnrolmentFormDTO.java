package com.example.patient_enrolment.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor 
public class EnrolmentFormDTO {

    @NotBlank(message = "Facility ID is required")  
    private String facilityId;
    @NotBlank(message = "HPI Organisation ID is required")
    private String hpiOrganisationId;
    @NotBlank(message = "Enrolment Provider Reference is required")
    private String enrolmentProviderReference;
    @NotBlank(message = "Family Name is required")
    private String familyName;
    @NotBlank(message = "Given Name is required")
    private String givenName;
    @NotBlank(message = "Email is required")
    private String email;
    @NotBlank(message = "Gender is required")
    private String gender;
    @NotBlank(message = "Sex at Birth is required")
    private String sexAtBirth;
    @NotBlank(message = "Country of Birth is required")
    private String countryOfBirth;
    @NotBlank(message = "Place of Birth is required")
    private String placeOfBirth;
    @NotBlank(message = "Ethnicity is required")
    private String  ethnicity;
    @NotBlank(message = "Apartment/Building is required")
    private String apartmentBuilding; 
    @NotBlank(message = "Street is required")          
    private String street;
    @NotBlank(message = "City is required")
    private String city;
    @NotBlank(message = "Postcode is required")
    private String postcode;
    @NotBlank(message = "Country is required")
    private String country;
}
