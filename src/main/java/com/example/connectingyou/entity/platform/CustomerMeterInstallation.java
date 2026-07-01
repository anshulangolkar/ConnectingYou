package com.example.connectingyou.entity.platform;

import com.example.connectingyou.constant.platform.MeterInstallationStatus;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "customer_meter_installation", schema = "public")
public class CustomerMeterInstallation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_meter_installation_id", nullable = false, unique = true, updatable = false)
    private Long customerMeterInstallationId;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "tenant_id", referencedColumnName = "tenant_id")
    private Tenant tenant;

    @Column(name = "meter_id", nullable = false)
    private Long meterId;

    @Column(name = "meter_name", nullable = false)
    private String meterName;

    @Enumerated(EnumType.STRING)
    @Column(name = "installation_status", nullable = false)
    @Builder.Default
    private MeterInstallationStatus installationStatus = MeterInstallationStatus.REQUESTED;

    @ManyToOne
    @JoinColumn(name = "crm_id", referencedColumnName = "user_id")
    private Users crm;

    @ManyToOne
    @JoinColumn(name = "technician_id", referencedColumnName = "user_id")
    private Users technician;

}
