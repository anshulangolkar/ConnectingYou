package com.example.connectingyou.constant.platform;

import com.example.connectingyou.entity.platform.AllowedInvitations;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRoleException;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

@Getter
public enum Role{

    ADMIN(10),
    MANAGEMENT(9),
    CUSTOMER(0),
    SALES_POC(8),
    STATE_HEAD(7),
    DISTRICT_HEAD(6),
    CITY_HEAD(5),
    BILLER(0),
    TECHNICIAN(0),
    CRM(4),
    TENANT_POC(0);

    public final int value;

    Role(int value) {
        this.value = value;
    }

    public static List<Role> toValue(List<String> roles){

        return roles.stream()
                .map(String::toUpperCase)
                .map(Role::valueOf)
                .toList();
    }

    public static Role getValue(int value){
        for(Role r : Role.values()){
            if(r.getValue() == value){
                return r;
            }
        }
        return null;
    }

    public static Role high(List<Role> roles){
        return roles.
                stream()
                .max(Comparator.comparingInt(Role::getValue))
                .orElse(null);
    }

}
