package com.scube.config.app_property.web;

import com.scube.client.ServiceUrlConstant;
import com.scube.client.annotation.GenerateHttpExchange;
import com.scube.config.app_property.AppPropertyService;
import com.scube.config.permission.Permissions;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/app-property")
@Validated
@GenerateHttpExchange(ServiceUrlConstant.CONFIG_SERVICE)
@RequiredArgsConstructor
public class AppPropertyController {
    private final AppPropertyService appPropertyService;

    @GetMapping
    @RolesAllowed(Permissions.AppProperty.GET_PROPERTIES)
    public Map<String, String> getProperties() {
        return appPropertyService.getProperties(true);
    }

    @GetMapping("/{key}")
    @RolesAllowed(Permissions.AppProperty.GET_PROPERTY)
    public GetPropertyResponse getProperty(@PathVariable @Size(max = 255) String key) {
        var result = appPropertyService.getProperty(key, true);
        return new GetPropertyResponse(result);
    }

    @PutMapping
    @RolesAllowed(Permissions.AppProperty.SET_PROPERTIES)
    public void setProperties(@RequestBody Map<String, Object> properties) {
        appPropertyService.setProperties(properties);
    }

    @DeleteMapping("/{key}")
    @RolesAllowed(Permissions.AppProperty.DELETE_PROPERTY)
    public void deleteProperty(@PathVariable @Size(max = 255) String key) {
        appPropertyService.deleteProperty(key);
    }

    // @formatter:off
    public record GetPropertyResponse(String value) {}
}