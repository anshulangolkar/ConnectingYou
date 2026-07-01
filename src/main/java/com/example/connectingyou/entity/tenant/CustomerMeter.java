package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.constant.tenant.MeterStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "customer_meter")
public class CustomerMeter {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "customer_meter_id", nullable = false, unique = true, updatable = false)
  private Long customerMeterId;

  @ManyToOne
  @JoinColumn(name = "customer_id", referencedColumnName = "tenant_customer_id")
  private TenantCustomers customer;

  @ManyToOne
  @JoinColumn(name = "meter_id", referencedColumnName = "meter_type_id")
  private MeterTypes meterType;

  @Column(name = "meter_status", nullable = false)
  @Enumerated(EnumType.STRING)
  @Builder.Default
  private MeterStatus meterStatus = MeterStatus.PENDING;

  @Column(name = "connection_date")
  private LocalDate connectionDate;

  @Column(name = "platform_customer_id", nullable = false, updatable = false)
  private Long platformCustomerId;

  @Column(name = "area_id", nullable = false)
  private Long areaId;
}
