package com.example.recruit_pro.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobCreateDTO {

    @NotBlank(message = "Job title is required")
    private String title;

    @Valid
    @NotNull(message = "Company information is required")
    private CompanyDTO company;
}
