package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.City;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AreaRepository extends JpaRepository<Area, Long> {
    Optional<Area> findAreaByBillerOrTechnician(Users biller, Users technician);

    Optional<Area> findAreaByBiller(Users employee);

    Optional<Area> findAreaByTechnician(Users employee);

    Page<Area> findAllByAreaNameContainingIgnoreCase(String areaName, Pageable pageable);

    Page<Area> findAreasByCity(City city, Pageable pageable);

    Page<Area> findAllByCityAndAreaNameContainingIgnoreCase(City city, String areaName, Pageable pageable);

    boolean existsByAreaNameAndCity(String areaName, City city);

    Optional<Area> findAreaByCrm(Users crmId);

    @Query(value = """
            SELECT a.*
            FROM public.area AS a
            LEFT JOIN public.users AS u ON u.user_id = a.technician_id
            WHERE u.user_id = :userId
        """, nativeQuery = true)
    Area findAreaByUser(Long userId);

}
