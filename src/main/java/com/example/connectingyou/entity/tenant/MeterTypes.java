package com.example.connectingyou.entity.tenant;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "meter_type")
public class MeterTypes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "meter_type_id", nullable = false, unique = true, updatable = false)
    private Long meterTypeId;

    @Column(name = "meter_name", nullable = false, unique = true)
    private String meterName;

    @Column(name = "rate_per_unit", nullable = false)
    private Float ratePerUnit;

    @Column(name = "number_of_photos", nullable = false)
    private Integer numberOfPhotos;

    @Column(name = "photo_upload_interval", nullable = false)
    private Integer photoUploadInterval;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

}
