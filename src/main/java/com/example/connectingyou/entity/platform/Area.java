package com.example.connectingyou.entity.platform;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "area", schema = "public")
public class Area implements Cloneable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "area_id", nullable = false, unique = true)
    private Long areaId;

    @Column(name = "area_name", nullable = false)
    private String areaName;

    @Column(name = "is_active")
    private boolean isActive = true;

    @ManyToOne
    @JoinColumn(name = "city_id", referencedColumnName = "city_id")
    private City city;

    @ManyToOne
    @JoinColumn(name = "biller_id", referencedColumnName = "user_id")
    private Users biller;

    @ManyToOne
    @JoinColumn(name = "technician_id", referencedColumnName = "user_id")
    private Users technician;

    @ManyToOne
    @JoinColumn(name = "crm_id", referencedColumnName = "user_id")
    private Users crm;

    @Override
    public Area clone() {
        try {
            return (Area) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }
}
