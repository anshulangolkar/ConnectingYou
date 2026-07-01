package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.constant.tenant.MeterReadingStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "meter_reading")
public class MeterReading {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "meter_reading_id", nullable = false, unique = true, updatable = false)
  private Long meterReadingId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "customer_meter_id", referencedColumnName = "customer_meter_id")
  private CustomerMeter customerMeter;

  @Column(name = "biller_id", nullable = false, updatable = false)
  private Long billerId;

  @Column(name = "biller_name", updatable = false, nullable = false)
  private String billerName;

  @Column(name = "photo_url", nullable = false)
  private String photoUrl;

  @Column(name = "previous_reading", nullable = false, updatable = false)
  private Float previousReading;

  @Column(name = "current_reading", nullable = false, updatable = false)
  private Float currentReading;

  @Column(name = "uploaded_on", nullable = false, updatable = false)
  @CreationTimestamp
  private LocalDate uploadedOn;

  @Column(name = "meter_reading_status", nullable = false)
  @Enumerated(EnumType.STRING)
  @Builder.Default
  private MeterReadingStatus meterReadingStatus = MeterReadingStatus.PENDING;

  @OneToOne(mappedBy = "meterReading")
  private CustomerBill customerBill;
}
