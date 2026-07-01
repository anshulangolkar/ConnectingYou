package com.example.connectingyou.constant.platform;

import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;

import java.util.List;

public enum MeterInstallationStatus {

    REQUESTED,
    ASSIGNED,
    COMPLETED;


    public static MeterInstallationStatus toValue(String status){

        for (MeterInstallationStatus m : MeterInstallationStatus.values()){
            if(m.name().equalsIgnoreCase(status)){
                return m;
            }
        }
        throw new InvalidRequestException(ExceptionMessages.INSTALLATION_STATUS_NOT_MATCHED);
    }

}
