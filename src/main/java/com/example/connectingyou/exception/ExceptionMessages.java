package com.example.connectingyou.exception;

import lombok.NoArgsConstructor;

public class ExceptionMessages {

  public static final String REFRESH_TOKEN_EXPIRED = "Refresh Token Expired, Please login Again";
  public static final String USER_NOT_FOUND_EXCEPTION = "User Not Found";
  public static final String AUTHENTICATION_EXCEPTION = "Credentials not matched";
  public static final String EMAIL_SENDING_FAILURE = "Something went wrong";
  public static final String INVALID_ROLE = "Invalid Role";
  public static final String PASSWORD_NOT_MATCHED = "Password not matching";
  public static final String INVALID_INVITATION = "Invalid Invitation Key";
  public static final String EXPIRED_INVITATION = "Invitation Expired";
  public static final String REFRESH_TOKEN_NOT_FOUND = "Refresh token not found";
  public static final String JWT_TOKEN_EXPIRED = "JWT Token Expired";
  public static final String UNAUTHORIZED_USER = "User unauthorized";
  public static final String STATE_NOT_FOUND = "No state found";
  public static final String STATE_HEAD_EXISTS = "State Head Already Exists";
  public static final String DISTRICT_ALREADY_EXISTS = "District already exits";
  public static final String DISTRICT_NOT_FOUND = "District Not Found";
  public static final String STATE_ALREADY_EXITS = "State already exits";
  public static final String CITY_NOT_FOUND = "No City found";
  public static final String CITY_HEAD_EXISTS = "City Head already exists";
  public static final String DISTRICT_HEAD_EXISTS = "District Head already exists";
  public static final String ROLE_NOT_MATCHED = "Role Not Matched";
  public static final String INVITATION_NOT_ALLOWED = "Inviter cannot invite the selected role";
  public static final String INVITATION_UNABLE_TO_CANCEL = "Unable to delete Invitation";
  public static final String NOT_ALLOWED = "Not allowed by this user";
  public static final String INVALID_REQUEST = "Invalid Request made";
  public static final String TENANT_EXISTS = "Tenant by this name exists";
  public static final String SCHEMA_CREATION_FAILED = "Something Went wrong while creating Tenant";
  public static final String TENANT_NOT_FOUND = "No tenant found by this id";
  public static final String SOMETHING_WENT_WRONG = "Something went wrong";
  public static final String ALREADY_DEACTIVATED = "The Geography is already deactivated";
  public static final String USER_INACTIVE = "The User is in-active";
  public static final String GEOGRAPHY_INACTIVE = "The Geography is in-active";
  public static final String AREA_ALREADY_EXITS = "Area Already Exits";
  public static final String AREA_NOT_FOUND = "Area not found";
  public static final String METER_NOT_FOUND = "No Meter Found by this ID";
  public static final String INSTALLATION_DETAILS_NOT_FOUND = "No Installation Details found";
  public static final String INSTALLATION_STATUS_NOT_MATCHED = "Invalid Status";
  public static final String BPO_NOT_FOUND = "BPO Not found";
  public static final String BPO_EMPLOYEE_EXISTS = "Employee already assigned to BPO";
  public static final String CUSTOMER_NOT_FOUND = "Customer Not Found";
  public static final String METER_READING_NOT_FOUND = "Meter Reading Not found";
  public static final String INVALID_METER_READING_STATUS = "Invalid Status";

  // public static final String CUSTOMER_NOT_FOUND = "Invalid Status";

  private ExceptionMessages() {
    /* This utility class should not be instantiated */
  }
}
