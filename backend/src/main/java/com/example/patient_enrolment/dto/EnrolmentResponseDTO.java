package com.example.patient_enrolment.dto;

import lombok.Data;

@Data
public class EnrolmentResponseDTO {
    private String resourceId;
    private String httpStatus;
    private String message;
}