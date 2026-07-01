package com.example.connectingyou.constant.tenant;

import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.InvalidRequestException;

public enum MeterReadingStatus {
  SUCCESS,
  PENDING,
  REJECTED;

  public static MeterReadingStatus toValue(String status) {
    for (MeterReadingStatus m : MeterReadingStatus.values()) {
      if (m.name().equalsIgnoreCase(status)) {
        return m;
      }
    }
    throw new InvalidRequestException(ExceptionMessages.INVALID_METER_READING_STATUS);
  }
}
