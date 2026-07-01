package com.example.connectingyou.entity.platform;

import com.example.connectingyou.constant.platform.PaymentStatus;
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
@Table(name = "tenant_billing", schema = "public")
public class TenantBilling {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_billing_id", nullable = false, unique = true, updatable = false)
    private Long tenantBillingId;

    @Column(name = "generated_on", updatable = false, nullable = false)
    @CreationTimestamp
    private LocalDate generatedOn;

    @Column(name = "fees", nullable = false, updatable = false)
    private Double fees;

    @Column(name = "due_date", updatable = false, nullable = false)
    private LocalDate dueDate;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Column(name = "paid_on", updatable = false)
    private LocalDate paidOn;

    @ManyToOne
    @JoinColumn(name = "tenant_id", updatable = false, nullable = false)
    private Tenant tenant;

}
