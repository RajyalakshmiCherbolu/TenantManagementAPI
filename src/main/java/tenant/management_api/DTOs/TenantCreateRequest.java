package tenant.management_api.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class TenantCreateRequest {

    @NotBlank
    private String name;

    @Email
    @NotBlank
    private String contactEmail;
    private String country;

}
