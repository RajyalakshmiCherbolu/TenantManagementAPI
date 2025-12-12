package tenant.management_api.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tenant.management_api.Entity.Tenant;
//import java.util.List;


public interface TenantRepository extends JpaRepository<Tenant, String>{
    Optional<Tenant> findByContactEmail(String contactEmail);

}
