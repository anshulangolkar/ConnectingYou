package com.example.connectingyou.entity.platform;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "district", schema = "public")
public class District {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "district_id", unique = true, nullable = false)
    private Long districtId;

    @Column(name = "district_name", unique = true, nullable = false)
    private String districtName;

    @Column(name = "is_active")
    private boolean isActive = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "state_id", referencedColumnName = "state_id")
    private State state;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "district_head_id", referencedColumnName = "user_id")
    private Users districtHead;

    @OneToMany(mappedBy = "district",fetch = FetchType.LAZY)
    private List<City> cities;

}
