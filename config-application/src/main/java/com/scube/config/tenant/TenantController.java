package com.scube.config.tenant;

import com.c4_soft.springaddons.security.oidc.OpenidClaimSet;
import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.GenerateHttpExchange;
import com.scube.config.permission.Permissions;
import com.scube.lib.misc.annotations.swagger.SwaggerInfo;
import com.scube.multi.tenant.tenancy.keycloak.ITenant;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/tenant")
@RequiredArgsConstructor
@Validated
@GenerateHttpExchange(ServiceUrlConstant.CONFIG_SERVICE)
public class TenantController {
    private final TenantService tenantService;

    @PostMapping("/{tenantIdentifier}/new")
    @ResponseStatus(HttpStatus.CREATED)
    @SwaggerInfo("Create a new tenant")
    @RolesAllowed("create-tenant")
    public void createTenant(@PathVariable @Size(max = 50) String tenantIdentifier) {
        tenantService.create(tenantIdentifier);
    }

    @PostMapping("/{tenantIdentifier}/user/join")
    @ResponseStatus(HttpStatus.OK)
    @SwaggerInfo("Join a tenant")
    @RolesAllowed(Permissions.Tenant.JOIN_TENANT)
    public void joinTenant(@PathVariable @Size(max = 50) String tenantIdentifier,
                           @AuthenticationPrincipal OpenidClaimSet jwt,
                           @RequestParam(required = false) @Size(max = 255) String userId) {
        if (ObjectUtils.isEmpty(userId)) userId = jwt.getSubject();
        tenantService.join(tenantIdentifier, userId);
    }

    @PostMapping("/{tenantIdentifier}/user/leave")
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.Tenant.LEAVE_TENANT)
    public void leaveTenant(@PathVariable @Size(max = 50) String tenantIdentifier,
                            @AuthenticationPrincipal OpenidClaimSet jwt,
                            @RequestParam(required = false) @Size(max = 255) String userId) {
        if (ObjectUtils.isEmpty(userId)) userId = jwt.getSubject();
        tenantService.leave(tenantIdentifier, userId);
    }

    @PostMapping("/{tenantIdentifier}/user/make-active")
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.Tenant.MAKE_ACTIVE_TENANT)
    public void makeActiveTenant(@PathVariable @Size(max = 50) String tenantIdentifier,
                                 @AuthenticationPrincipal OpenidClaimSet jwt,
                                 @RequestParam(required = false) @Size(max = 255) String userId) {
        if (ObjectUtils.isEmpty(userId)) userId = jwt.getSubject();
        tenantService.makeActiveTenant(tenantIdentifier, userId);
    }

    @GetMapping("/user/active")
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.Tenant.GET_ACTIVE_TENANT)
    public ITenant getActiveTenant(@AuthenticationPrincipal OpenidClaimSet jwt,
                                   @RequestParam(required = false) @Size(max = 255) String userId) {
        if (ObjectUtils.isEmpty(userId)) userId = jwt.getSubject();
        return tenantService.getActiveTenant(userId);
    }

    @GetMapping("/user/tenants")
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.Tenant.GET_USER_TENANTS)
    public Set<ITenant> getUserTenants(@AuthenticationPrincipal OpenidClaimSet jwt,
                                       @RequestParam(required = false) @Size(max = 255) String userId) {
        if (ObjectUtils.isEmpty(userId)) userId = jwt.getSubject();
        return tenantService.getUserTenants(userId);
    }

    @GetMapping("/user/roles")
    @ResponseStatus(HttpStatus.OK)
    @RolesAllowed(Permissions.Tenant.GET_USER_ROLES)
    public Set<String> getUserRoles(@AuthenticationPrincipal OpenidClaimSet jwt,
                                    @RequestParam(required = false) @Size(max = 255) String userId) {
        if (ObjectUtils.isEmpty(userId)) userId = jwt.getSubject();
        return tenantService.getUserRoles(userId);
    }
}