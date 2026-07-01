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
@Table(name = "state", schema = "public")
public class State {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "state_id", nullable = false, updatable = false)
    private Long stateId;

    @Column(name = "state_name", nullable = false, unique = true)
    private String stateName;

    @Column(name = "is_active")
    private boolean isActive = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "state_head_id", referencedColumnName = "user_id")
    private Users stateHead;

    @OneToMany(mappedBy = "state")
    private List<District> districts;

}
