package com.example.patient_enrolment.service;
import com.example.patient_enrolment.dto.EnrolmentFormDTO;
import com.example.patient_enrolment.dto.EnrolmentResponseDTO;
import com.example.patient_enrolment.dto.FacilityDTO;
import com.example.patient_enrolment.dto.RefDataDTO;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;  
import org.springframework.web.client.RestTemplate;


@Service
public class RefDataService {

        private final RestTemplate restTemplate;
        public static final String BASE_URL = "https://alexapidev.medtechglobal.com:8443/api/identicus"; 

        public RefDataService(RestTemplateBuilder builder) 
        {
             this.restTemplate = builder.build();
        }

        public FacilityDTO getFacilities() {
            String url = BASE_URL + "/facility?id=F99884-G";
            try {
                System.out.println("Calling external API: " + url);
                FacilityDTO response = restTemplate.getForObject(url, FacilityDTO.class);
                if (response == null) {
                    throw new RuntimeException("Facility response is null");
                }
                return response;
            } 
            catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to fetch facility from " + url, e);
            }
        }

        public List<RefDataDTO> getAllGenders() {
            return fetchRefData("/types/genders");
        }

        public List<RefDataDTO> getAllCountries() {
            return fetchRefData("/types/countries");
        }

        public List<RefDataDTO> getAllBirthOptions() {
            return fetchRefData("/types/sex-at-birth-list");
        }

        public List<RefDataDTO> getAllEthnicities() {
            return fetchRefData("/types/ethnicities");
        }

        private List<RefDataDTO> fetchRefData(String path) {
            String url = BASE_URL + path;
            try {
                System.out.println("Calling external API: " + url);

                List<RefDataDTO> response = restTemplate.exchange(
                        url,HttpMethod.GET, null,
                        new ParameterizedTypeReference<List<RefDataDTO>>() {}).getBody();

                if (response == null) {
                    throw new RuntimeException("Received null response from external API");
                }
            return response;
            } 
            catch (Exception e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to fetch ref data from " + url, e);
            }
        }

        private String getRefDataCodeDesc(List<RefDataDTO> items, String code) {
            return items.stream()
                    .filter(item -> item.getCode().equals(code))
                    .map(RefDataDTO::getDescription)
                    .findFirst()
                    .orElse("Unknown");
        }

        public Map<String, Object> buildEnrolmentPayload(EnrolmentFormDTO request) 
            {
                Map<String, Object> gender = Map.of(
                        "code", request.getGender(),
                        "description", getRefDataCodeDesc(getAllGenders(), request.getGender())
                );

                Map<String, Object> sexAtBirth = Map.of(
                    "code", request.getSexAtBirth(),
                    "description", getRefDataCodeDesc(getAllBirthOptions(), request.getSexAtBirth())
                );

                Map<String, Object> countryOfBirth = Map.of(
                        "code", request.getCountryOfBirth(),
                        "description", getRefDataCodeDesc(getAllCountries(), request.getCountryOfBirth())
                );

                Map<String, Object> ethnicity = Map.of(
                    "code", request.getEthnicity(),
                    "description", getRefDataCodeDesc(getAllEthnicities(), request.getEthnicity())
                );

                Map<String, Object> addressCountry = Map.of(
                        "code", request.getCountry(),
                        "description", getRefDataCodeDesc(getAllCountries(), request.getCountry())
                );

                Map<String, Object> physicalAddress = new HashMap<>();
                physicalAddress.put("apartmentBuilding", request.getApartmentBuilding() != null ? request.getApartmentBuilding() : "");
                physicalAddress.put("street", request.getStreet());
                physicalAddress.put("suburb", "");
                physicalAddress.put("city", request.getCity());
                physicalAddress.put("postcode", request.getPostcode());
                physicalAddress.put("country", addressCountry);

                Map<String, Object> patient = new HashMap<>();
                patient.put("familyName", request.getFamilyName());
                patient.put("givenName", request.getGivenName());
                patient.put("email", request.getEmail());
                patient.put("gender", gender);
                patient.put("sexAtBirth", sexAtBirth);
                patient.put("physicalAddress", physicalAddress);
                patient.put("countryOfBirth", countryOfBirth);
                patient.put("placeOfBirth", request.getPlaceOfBirth());
                patient.put("ethnicityList", List.of(ethnicity));

                Map<String, Object> resource = new HashMap<>();
                resource.put("name", "enrolment-form");
                resource.put("description", "Patient enrolment attachment");
                resource.put("mimeType", "image/png");
                resource.put("content", "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAusB9Y9n3pQAAAAASUVORK5CYII=");

                Map<String, Object> payload = new HashMap<>();
                payload.put("hpiOrganisationId", request.getHpiOrganisationId());
                payload.put("facilityId", request.getFacilityId());
                payload.put("enrolmentProviderReference", request.getEnrolmentProviderReference());
                payload.put("patient", patient);
                payload.put("resources", List.of(resource));

                return payload;
            }
        
        public EnrolmentResponseDTO submitEnrolment(EnrolmentFormDTO request) {
            String url = BASE_URL + "/enrol";
            try {
                Map<String, Object> payload = buildEnrolmentPayload(request);
                EnrolmentResponseDTO response = restTemplate.postForObject(url, payload, EnrolmentResponseDTO.class);
                if (response == null) {
                    throw new RuntimeException("Received null response from enrolment API");
                }
                return response;
                } 
                catch (Exception e) {
                    e.printStackTrace();
                    throw new RuntimeException("Failed to submit enrolment to external API", e);
                }
        }

}
