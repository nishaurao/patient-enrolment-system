package com.example.patient_enrolment.service;

import com.example.patient_enrolment.dto.EnrolmentFormDTO;
import com.example.patient_enrolment.dto.RefDataDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.web.client.RestTemplateBuilder;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class RefDataServiceTest {

    private RefDataService refDataService;

    @BeforeEach
    void setUp() {
        refDataService = new RefDataService(new RestTemplateBuilder()) {
            @Override
            public List<RefDataDTO> getAllGenders() {
                return List.of(
                        new RefDataDTO("F", "Female"),
                        new RefDataDTO("M", "Male")
                );
            }

            @Override
            public List<RefDataDTO> getAllBirthOptions() {
                return List.of(
                        new RefDataDTO("F", "Female"),
                        new RefDataDTO("M", "Male")
                );
            }

            @Override
            public List<RefDataDTO> getAllCountries() {
                return List.of(
                        new RefDataDTO("NZ", "New Zealand"),
                        new RefDataDTO("US", "United States of America")
                );
            }

            @Override
            public List<RefDataDTO> getAllEthnicities() {
                return List.of(
                        new RefDataDTO("61113", "North American Indian")
                );
            }
        };
    }

    @Test
    void buildEnrolmentPayload_shouldMapFlatRequestToNestedPayload() {
        EnrolmentFormDTO request = new EnrolmentFormDTO(
                "F99884-G",
                "G99999-J",
                "provider-ref-123",
                "Rao",
                "Nisha",
                "nishuday@gmail.com",
                "F",
                "F",
                "US",
                "San Antonio",
                "61113",
                "55a",
                "makala st",
                "Auckland",
                "0600",
                "NZ"
        );

        Map<String, Object> payload = refDataService.buildEnrolmentPayload(request);

        assertEquals("F99884-G", payload.get("facilityId"));
        assertEquals("G99999-J", payload.get("hpiOrganisationId"));
        assertEquals("provider-ref-123", payload.get("enrolmentProviderReference"));

        Map<String, Object> patient = (Map<String, Object>) payload.get("patient");
        assertNotNull(patient);
        assertEquals("Rao", patient.get("familyName"));
        assertEquals("Nisha", patient.get("givenName"));
        assertEquals("nishuday@gmail.com", patient.get("email"));
        assertEquals("San Antonio", patient.get("placeOfBirth"));

        Map<String, Object> gender = (Map<String, Object>) patient.get("gender");
        assertEquals("F", gender.get("code"));
        assertEquals("Female", gender.get("description"));

        Map<String, Object> countryOfBirth = (Map<String, Object>) patient.get("countryOfBirth");
        assertEquals("US", countryOfBirth.get("code"));
        assertEquals("United States of America", countryOfBirth.get("description"));

        Map<String, Object> physicalAddress = (Map<String, Object>) patient.get("physicalAddress");
        assertEquals("55a", physicalAddress.get("apartmentBuilding"));
        assertEquals("makala st", physicalAddress.get("street"));
        assertEquals("Auckland", physicalAddress.get("city"));
        assertEquals("0600", physicalAddress.get("postcode"));

        Map<String, Object> addressCountry = (Map<String, Object>) physicalAddress.get("country");
        assertEquals("NZ", addressCountry.get("code"));
        assertEquals("New Zealand", addressCountry.get("description"));

        List<Map<String, Object>> ethnicityList =
                (List<Map<String, Object>>) patient.get("ethnicityList");
        assertEquals(1, ethnicityList.size());
        assertEquals("61113", ethnicityList.get(0).get("code"));
        assertEquals("North American Indian", ethnicityList.get(0).get("description"));

        List<Map<String, Object>> resources =
                (List<Map<String, Object>>) payload.get("resources");
        assertFalse(resources.isEmpty());
    }
}