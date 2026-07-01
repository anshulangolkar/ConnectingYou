package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.constant.tenant.IssueStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "customer_meter_complaints")
public class CustomerMeterComplaints {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "complain_id", nullable = false, unique = true, updatable = false)
    private Long complainId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", referencedColumnName = "tenant_customer_id")
    private TenantCustomers customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_meter_id", nullable = false, updatable = false, referencedColumnName = "customer_meter_id")
    private CustomerMeter customerMeter;

    @Column(name = "issue_description", nullable = false, updatable = false)
    private String issueDescription;

    @Column(name = "complain_status", nullable = false)
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private IssueStatus status = IssueStatus.OPEN;

    @Column(name = "technician_id")
    private Long technicianId;

    @Column(name = "technician_name")
    private String technicianName;

    @Column(name = "raised_on", nullable = false, updatable = false)
    private LocalDate raisedOn;

    @Column(name = "tentative_resolve_date")
    private LocalDate tentativeResolveDate;

    @Column(name = "resolved_on", updatable = false)
    private LocalDate resolvedOn;

    @Column(name = "city_id", nullable = false, updatable = false)
    private Long cityId;

    @Column(name = "city_name", nullable = false, updatable = false)
    private String cityName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bpo_id", referencedColumnName = "tenant_bpo_id")
    private TenantBpo bpoId;

}
