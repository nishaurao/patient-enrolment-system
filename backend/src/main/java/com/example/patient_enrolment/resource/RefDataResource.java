package com.example.patient_enrolment.resource;

import com.example.patient_enrolment.dto.EnrolmentFormDTO;
import com.example.patient_enrolment.dto.EnrolmentResponseDTO;
import com.example.patient_enrolment.dto.FacilityDTO;
import com.example.patient_enrolment.dto.RefDataDTO;
import com.example.patient_enrolment.service.RefDataService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;  
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/enrolment")
public class RefDataResource {

    private final RefDataService refDataService;

    public RefDataResource(RefDataService refDataService) {
        this.refDataService = refDataService;
    }

    @GetMapping("/facility")
    public FacilityDTO getFacilities() {
        return refDataService.getFacilities();
    }

    @GetMapping("/genders")
    public List<RefDataDTO> getGenders() {
        return refDataService.getAllGenders();
    }

    @GetMapping("/countries")
    public List<RefDataDTO> getCountries() {
        return refDataService.getAllCountries();
    }

    @GetMapping("/sexAtBirthOptions")
    public List<RefDataDTO> getSexAtBirthOptions() {
        return refDataService.getAllBirthOptions();
    }

    @GetMapping("/ethnicities")
    public List<RefDataDTO> getEthnicities() {
        return refDataService.getAllEthnicities();
    }

   @PostMapping("/submit")
    public EnrolmentResponseDTO submitEnrolment(@Valid @RequestBody EnrolmentFormDTO request) {
        return refDataService.submitEnrolment(request);
    }
    
    // @PostMapping("/preview-payload")
    // public Map<String, Object> previewPayload(@Valid @RequestBody EnrolmentFormDTO request) {
    // return refDataService.buildEnrolmentPayload(request);
    // }

}