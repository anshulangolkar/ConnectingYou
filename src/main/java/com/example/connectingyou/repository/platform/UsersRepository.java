package com.example.connectingyou.repository.platform;


import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.City;
import com.example.connectingyou.entity.platform.District;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {


    Optional<Users> findByEmail(String email);

    boolean existsByEmail(String mail);


    @NativeQuery("SELECT * FROM public.users WHERE users.user_id IN (SELECT user_id FROM public.user_roles WHERE user_roles.role NOT IN ('ADMIN', 'CUSTOMER'))")
    Page<Users> findAllEmployeesForManagement(Pageable pageable);

    @Query(value = """ 
            SELECT u.* FROM public.users u WHERE u.user_id IN
            (SELECT ur.user_id FROM public.user_roles ur
            WHERE ur.role NOT IN ('ADMIN', 'CUSTOMER'))
            AND (LOWER(u.first_name) LIKE LOWER(CONCAT('%', :search, '%'))
            OR LOWER(u.last_name) LIKE LOWER(CONCAT('%', :search, '%')))
            """, nativeQuery = true)
    Page<Users> findAllEmployeesForManagement(@Param("search") String search, Pageable pageable);

    @Query(value = """

            SELECT DISTINCT u.*
                FROM public.users u
                LEFT JOIN public.district d ON d.district_head_id = u.user_id
                LEFT JOIN public.city c ON c.city_head_id = u.user_id
                LEFT JOIN public.area a ON a.biller_id = u.user_id OR a.technician_id = u.user_id
                LEFT JOIN public.city c2 ON c2.city_id = a.city_id
                LEFT JOIN public.district d2 ON d2.district_id = c2.district_id
                WHERE d.state_id = :stateId OR c.district_id IN (
                       SELECT district_id
                       FROM public.district
                       WHERE state_id = :stateId
                   )
                   OR d2.state_id = :stateId
            """, nativeQuery = true)
    Page<Users> findAllEmployeesOfStateHead(Long stateId, Pageable pageable);

    @Query(value = """
                SELECT u.* FROM public.users AS u
                INNER JOIN public.district AS d
                ON d.district_head_id=u.user_id
                INNER JOIN public.state AS s
                ON s.state_id=d.state_id
                WHERE s.state_id = :stateId
                """, nativeQuery = true)
    Page<Users> findAllDistrictHeads(Long stateId, Pageable pageable);

    @Query(value = """
            SELECT DISTINCT u.*
            FROM public.users AS u
            LEFT JOIN public.city AS c ON c.city_head_id = u.user_id
            LEFT JOIN public.area AS a ON a.biller_id = u.user_id OR a.technician_id = u.user_id
            LEFT JOIN public.city AS c2 ON c2.city_id = a.city_id
            WHERE c.district_id = :district OR c2.district_id = :district
        """, nativeQuery = true)
    Page<Users> findAllEmployeesForDistrictHead(District district, Pageable pageable);

    @Query(value = """
        SELECT DISTINCT u.*
        FROM public.users AS u
        LEFT JOIN public.city AS c ON c.city_head_id = u.user_id
        LEFT JOIN public.area AS a ON a.biller_id = u.user_id OR a.technician_id = u.user_id
        LEFT JOIN public.city AS c2 ON c2.city_id = a.city_id
        WHERE (c.district_id = :district OR c2.district_id = :district)
        AND (
            u.first_name ILIKE CONCAT('%', :search, '%')
            OR u.last_name ILIKE CONCAT('%', :search, '%')
            OR u.email ILIKE CONCAT('%', :search, '%')
        )
        """, nativeQuery = true)
    Page<Users> findAllEmployeesForDistrictHead(District district, String search, Pageable pageable);

    @Query(value = """
            SELECT DISTINCT u.*
            FROM public.users AS u
            LEFT JOIN public.area AS a ON a.biller_id = u.user_id OR a.technician_id = u.user_id
            LEFT JOIN public.city AS c ON c.city_id = a.city_id
            WHERE a.city_id = :cityId
        """, nativeQuery = true)
    Page<Users> findAllEmployeesForCityHead(Long cityId, Pageable pageable);

    @Query(value = """
            SELECT DISTINCT u.*
            FROM public.users AS u
            LEFT JOIN public.area AS a ON a.biller_id = u.user_id OR a.technician_id = u.user_id
            LEFT JOIN public.city AS c ON c.city_id = a.city_id
            WHERE a.city_id = :cityId
            AND (
            u.first_name ILIKE pg_catalog.CONCAT('%', :search, '%')
            OR u.last_name ILIKE pg_catalog.CONCAT('%', :search, '%')
            OR u.email ILIKE pg_catalog.CONCAT('%', :search, '%')
        )
        """, nativeQuery = true)
    Page<Users> findAllEmployeesForCityHead(Long cityId, String search, Pageable pageable);

    @Query(value = """
            SELECT DISTINCT u.*
            FROM public.users AS u
            LEFT JOIN public.customer AS c ON c.user_id = u.user_id
            LEFT JOIN public.area AS a ON a.area_id = c.area_id
            WHERE a.area_id = :areaId
        """, nativeQuery = true)
    Page<Users> findAllCustomers(Long areaId, Pageable pageable);

}
