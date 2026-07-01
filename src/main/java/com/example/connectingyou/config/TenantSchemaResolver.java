package com.example.connectingyou.config;

import com.example.connectingyou.entity.platform.Tenant;
import com.example.connectingyou.repository.platform.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
@RequiredArgsConstructor
public class TenantSchemaResolver {
    private final TenantRepository tenantRepository;
    private static final String PUBLIC_SCHEMA="public";

    public String getTenantSchema(String tenantUUID){
        if(tenantUUID==null){
            return PUBLIC_SCHEMA;
        }
        Tenant tenant=tenantRepository.findByTenantUuid(tenantUUID).orElse(null);
        if(Objects.isNull(tenant)){
            return PUBLIC_SCHEMA;
        }
        else{
            return tenant.getTenantSchemaName();
        }

    }
}
