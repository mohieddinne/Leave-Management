package com.rh.conges.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

/**
 * DTO for creating a new leave request.
 * Accepts flat IDs from the frontend instead of nested entity objects.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequestCreateDto {

    private Long employeeId;
    private Long leaveTypeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean halfDayStart = false;
    private Boolean halfDayEnd = false;
    private String reason;
    private Boolean isEmergency = false;
    private String contactInfo;
}
