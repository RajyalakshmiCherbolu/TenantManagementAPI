package tenant.management_api.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import tenant.management_api.DTOs.TenantCreateRequest;
import tenant.management_api.DTOs.TenantUpdateRequest;
import tenant.management_api.Entity.Tenant;
import tenant.management_api.Repository.TenantRepository;

@Service
public class TenantService {
    @Autowired
    private TenantRepository tenantRepository;

    public Tenant createTenant(TenantCreateRequest request) {
        Tenant tenant = new Tenant();
        tenant.setName(request.getName());
        tenant.setContactEmail(request.getContactEmail());
        tenant.setCountry(request.getCountry());
        tenant.setActive(true);
        tenant.setCreatedAt(Instant.now());
        tenant.setUpdatedAt(Instant.now());
        return tenantRepository.save(tenant);
    }

    public List<Tenant> getAllTenants(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        return tenantRepository.findAll(pageable).getContent();
    }

    public Optional<Tenant> getTenantById(String id) {
        return tenantRepository.findById(id);
    }
    
    public Optional<Tenant> updateTenant(String id, TenantUpdateRequest request) {
        return tenantRepository.findById(id).map(tenant -> {
            if (request.getName() != null) tenant.setName(request.getName());
            if (request.getContactEmail() != null) tenant.setContactEmail(request.getContactEmail());
            if (request.getCountry() != null) tenant.setCountry(request.getCountry());
            if (request.getIsActive() != null) tenant.setActive(request.getIsActive()); 
            tenant.setUpdatedAt(Instant.now());
            return tenantRepository.save(tenant);
        });
    }

    public boolean deleteTenant(String id) {
        return tenantRepository.findById(id).map(tenant -> {
            tenantRepository.delete(tenant);
            return true;
        }).orElse(false);
    }

}
