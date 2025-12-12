package tenant.management_api.DTOs;

import lombok.Data;

@Data
public class TenantResponse {
    private String id;
    private String name;
    private String contactEmail;
    private String country;
    private boolean isActive;

}
