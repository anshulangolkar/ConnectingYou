package com.example.connectingyou.entity.platform;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tenant_customer", schema = "public")
public class TenantCustomer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_customer_id", nullable = false, unique = true, updatable = false)
    private Long tenantCustomerId;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "tenant_id", referencedColumnName = "tenant_id")
    private Tenant tenant;

    @Column(name = "meter_id", nullable = false)
    private Long meterId;

    @Column(name = "meter_Name", nullable = false)
    private String meterName;

    @ManyToOne
    @JoinColumn(name = "area_id", referencedColumnName = "area_id")
    private Area area;

}