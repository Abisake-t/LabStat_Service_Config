package com.scube.config.tenant;

import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.GenerateHttpExchange;
import com.scube.multi.tenant.tenancy.keycloak.ITenant;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/public/tenant")
@RequiredArgsConstructor
@Validated
@GenerateHttpExchange(ServiceUrlConstant.CONFIG_SERVICE)
public class PublicTenantController {
    private final TenantService tenantService;

    @GetMapping
    public Set<ITenant> getTenants() {
        return tenantService.getAllTenants();
    }

    @GetMapping("/identity-providers")
    public Set<String> getIdentityProviders() {
        return tenantService.getIdentityProviders();
    }
}