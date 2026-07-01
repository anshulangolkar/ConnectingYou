package com.example.connectingyou.entity.platform;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "technician_queries", schema = "public")
public class TechnicianQueries {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "technician_queries_id", unique = true, nullable = false, updatable = false)
    private Long technicianQueriesId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "technician_id", nullable = false)
    private Users technicianId;

    @Column(name = "customer_name", nullable = false, updatable = false)
    private String customerName;

    @Column(name = "customer_address", nullable = false, updatable = false)
    private String customerAddress;

    @Column(name = "customer_number", nullable = false, updatable = false)
    private String customerContact;

    @Column(name = "tenant_id", nullable = false, updatable = false)
    private Long tenantId;

}
