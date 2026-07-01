package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.constant.tenant.BillStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "customer_bill")
public class CustomerBill {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "customer_bill_id", nullable = false, unique = true, updatable = false)
  private Long customerBillId;

  @ManyToOne
  @JoinColumn(name = "customer_meter_id", updatable = false, nullable = false)
  private CustomerMeter customerMeter;

  @Column(name = "bill_date", updatable = false)
  private LocalDate billDate;

  @Column(name = "units_consumed", nullable = false, updatable = false)
  private Float unitsConsumed;

  @Column(name = "rate_per_unit", nullable = false, updatable = false)
  private Float ratePerUnit;

  @Column(name = "amount_due", nullable = false, updatable = false)
  private Float amountDue;

  @Column(name = "due_date", updatable = false)
  private LocalDate dueDate;

  @Column(name = "bill_status", nullable = false)
  @Enumerated(EnumType.STRING)
  @Builder.Default
  private BillStatus status = BillStatus.UNPAID;

  @Column(name = "paid_on", updatable = false)
  private LocalDate paidOn;

  @OneToOne
  @JoinColumn(name = "meter_reading_id", unique = true)
  private MeterReading meterReading;
}
