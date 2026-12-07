package com.StudentManagement.Backend.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Builder
public class ErrorMessage {
    private String errorMessage;
    private String status;
}
