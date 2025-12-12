package tenant.management_api.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import tenant.management_api.DTOs.TenantCreateRequest;
import tenant.management_api.DTOs.TenantUpdateRequest;
import tenant.management_api.Entity.Tenant;
import tenant.management_api.Service.TenantService;


@RestController
@RequestMapping("/tenants")
public class TenantController {
    @Autowired
    private TenantService tenantService;

    @PostMapping
    public ResponseEntity<Tenant> createTenant(@RequestBody TenantCreateRequest tenant) {
        Tenant created = tenantService.createTenant(tenant);        
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Tenant>> getAllTenants(
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "20") int pageSize) {
        return ResponseEntity.ok(tenantService.getAllTenants(page, pageSize));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Tenant> getTenantById(@PathVariable String id) {
        return tenantService.getTenantById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tenant> updateTenant(@PathVariable String id, @RequestBody TenantUpdateRequest request) {               
        return tenantService.updateTenant(id, request)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTenant(@PathVariable String id) {
        if (tenantService.deleteTenant(id)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }      

}
