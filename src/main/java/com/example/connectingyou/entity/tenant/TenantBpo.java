package com.example.connectingyou.entity.tenant;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "tenant_bpo")
public class TenantBpo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tenant_bpo_id", nullable = false, unique = true, updatable = false)
    private Long tenantBpoId;

    @Column(name = "bpo_name", nullable = false)
    private String bpoName;

    @Column(name = "state_id", nullable = false, updatable = false, unique = true)
    private Long stateId;

    @Column(name = "state_name", nullable = false, updatable = false)
    private String stateName;

    @ManyToOne
    @JoinColumn(name = "created_by", referencedColumnName = "tenant_user_id")
    private TenantUsers createdBy;

}
