package com.example.connectingyou.mappings;

import com.example.connectingyou.dto.customertenant.response.CustomerDetailsResponseDto;
import com.example.connectingyou.dto.customertenant.response.GetAllMeterBillsResponseDto;
import com.example.connectingyou.dto.customertenant.response.MeterDetailsResponseDto;
import com.example.connectingyou.entity.tenant.*;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class CustomerTenantCommonMappings {

  public GetAllMeterBillsResponseDto getAllMeterBillsResponse(CustomerBill bill) {
    return GetAllMeterBillsResponseDto.builder()
        .billId(bill.getCustomerBillId())
        .billDate(bill.getBillDate())
        .unitsConsumed(bill.getUnitsConsumed())
        .ratePerUnit(bill.getRatePerUnit())
        .amountDue(bill.getAmountDue())
        .dueDate(bill.getDueDate())
        .paymentStatus(bill.getStatus())
        .meterDetails(
            meterDetailsResponse(bill.getCustomerMeter().getMeterType(), bill.getMeterReading()))
        .customerDetails(customerDetailsResponse(bill.getCustomerMeter().getCustomer()))
        .build();
  }

  public MeterDetailsResponseDto meterDetailsResponse(
      MeterTypes meterType, MeterReading meterReading) {
    return MeterDetailsResponseDto.builder()
        .meterId(meterType.getMeterTypeId())
        .meterName(meterType.getMeterName())
        .previousReading(meterReading.getPreviousReading())
        .currentReading(meterReading.getCurrentReading())
        .build();
  }

  public CustomerDetailsResponseDto customerDetailsResponse(TenantCustomers customer) {
    return CustomerDetailsResponseDto.builder()
        .customerId(customer.getTenantCustomerId())
        .customerName(customer.getFirstName() + " " + customer.getLastName())
        .email(customer.getEmail())
        .build();
  }

  public Page<GetAllMeterBillsResponseDto> getAllBills(Page<CustomerBill> bills) {
    return bills.map(this::getAllMeterBillsResponse);
  }
}
