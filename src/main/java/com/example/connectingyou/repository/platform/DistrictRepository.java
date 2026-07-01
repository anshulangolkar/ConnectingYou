package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.District;
import com.example.connectingyou.entity.platform.State;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DistrictRepository extends JpaRepository<District, Long> {
    boolean existsByDistrictName(String districtName);

    Page<District> findAllByStateAndDistrictNameContainingIgnoreCase(State state,String search, Pageable pageable);

    Optional<District> findDistrictByDistrictHead(Users districtHead);

    Page<District> findAllByState(State state, Pageable pageable);

    boolean existsByDistrictNameAndState(String districtName, State state);

    Page<District> findAllByDistrictNameContainingIgnoreCase(String trim, Pageable pageable);

    List<District> findAllByStateStateId(Long stateId);
}
