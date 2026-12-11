package com.ousl.studentmgmt.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// The user cannot send an id, so they cannot change another student by mistake.
public record StudentRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        String course) {
}