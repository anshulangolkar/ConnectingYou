package com.example.connectingyou.constant.tenant;

import java.util.List;

public enum TenantRoles {

    OPERATION,
    SALES_POC,
    PERSONNEL,
    MANAGER_LEVEL_1,
    MANAGER_LEVEL_2,
    TENANT_POC;

    public static List<TenantRoles> toValue(List<String> roles){

        return roles.stream()
                .map(String::toUpperCase)
                .map(TenantRoles::valueOf)
                .toList();
    }



}
