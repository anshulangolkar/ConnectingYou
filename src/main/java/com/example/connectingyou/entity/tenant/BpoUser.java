package com.example.connectingyou.entity.tenant;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "bpo_user")
public class BpoUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "bpo_user_id", nullable = false, unique = true, updatable = false)
    private Long bpoUserId;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "tenant_user_id", nullable = false, unique = true)
    private TenantUsers user;

    @Column(name = "state_id", nullable = false)
    private Long stateId;

    @Column(name = "state_name", nullable = false)
    private String stateName;

    @Column(name = "district_id", nullable = false)
    private Long districtId;

    @Column(name = "district_name", nullable = false)
    private String districtName;

    @Column(name = "city_id", nullable = false)
    private Long cityId;

    @Column(name = "city_name", nullable = false)
    private String cityName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bpo_id", referencedColumnName = "tenant_bpo_id")
    private TenantBpo bpo;

}
