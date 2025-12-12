package tenant.management_api.DTOs;

import lombok.Data;

@Data
public class TenantUpdateRequest {
    private String name;   
    private String contactEmail;
    private String country;
    private Boolean isActive;
}
