package com.biblioteca.gestion.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class MemberRequest {
    @NotBlank
    private String fullName;
    @Email
    private String email;
    private String phone;
    private Boolean active;

}
