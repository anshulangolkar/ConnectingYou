package com.example.connectingyou.entity.tenant;

import com.example.connectingyou.constant.tenant.TenantRoles;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tenant_customers")
public class TenantCustomers {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_customer_id", nullable = false, updatable = false, unique = true)
    private Long tenantCustomerId;

    @Column(name = "first_name", nullable = false, updatable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false, updatable = false)
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, updatable = false)
    private String email;

    @Column(name = "joined_date", nullable = false)
    @CreationTimestamp
    private LocalDate joinedDate;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(name = "area_id", nullable = false, updatable = false)
    private Long areaId;

    @Column(name = "area_name", nullable = false, updatable = false)
    private String areaName;

}
