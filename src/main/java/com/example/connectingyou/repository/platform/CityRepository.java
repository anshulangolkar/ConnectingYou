package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.City;
import com.example.connectingyou.entity.platform.District;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    Page<City> findAllByCityNameContainingIgnoreCase(String cityNAme, Pageable pageable);

    Page<City> findCitiesByDistrict(District districts, Pageable pageable);

    Page<City> findAllByDistrictAndCityNameContainingIgnoreCase(District district, String search, Pageable pageable);

    Optional<City> findCityByCityHead(Users cityHead);

    boolean existsByCityName(String cityName);

    List<City> findAllByDistrictDistrictId(Long districtId);
}
