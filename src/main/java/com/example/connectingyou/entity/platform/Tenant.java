package com.example.connectingyou.entity.platform;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tenant", schema = "public")
public class Tenant implements Cloneable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_id",nullable = false, unique = true, updatable = false)
    private Long tenantId;

    @Column(name = "tenant_name", unique = true, updatable = false, nullable = false)
    private String tenantName;

    @Column(name = "tenant_Schema_name", unique = true, updatable = false, nullable = false)
    private String tenantSchemaName;

    @Column(name = "tenant_uuid", unique = true, updatable = false, nullable = false)
    @Builder.Default
    private String tenantUuid = UUID.randomUUID().toString();

    @Column(name = "tenant_address", nullable = false, updatable = false)
    private String address;

    @Column(name = "billing_cycle", nullable = false)
    private Long billingCycle;

    @Column(name = "onboarded_on", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDate onboardedOn;

    @Column(name = "platform_fee", nullable = false)
    private Double platformFee;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sales_poc_id", referencedColumnName = "user_id")
    private Users salesPocId;

    @Column(name = "tenant_poc_id")
    private Long tenantPocId;

    @Override
    public Tenant clone() {
        try {
            return (Tenant) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
