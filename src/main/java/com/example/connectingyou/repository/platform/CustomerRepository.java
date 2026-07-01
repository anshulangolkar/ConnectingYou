package com.example.connectingyou.repository.platform;

import com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto;
import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

  @Query(
      value =
          """
                SELECT new com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto(
                    c.customerId,
                    u.firstName,
                    u.lastName,
                    u.email,
                    u.isActive
                )
                FROM Customer c
                JOIN c.user u
                WHERE c.area.areaId = :areaId
            """)
  Page<GetCustomerResponseDto> findAllCustomers(@Param("areaId") Long areaId, Pageable pageable);

  Page<Customer> findAllByCustomerIdAndAreaAreaId(Long customerId, Long areaId, Pageable pageable);

  Page<Customer> findAllCustomersByArea(Area area, Pageable pageable);

  @Query(
      value =
          """
                SELECT new com.example.connectingyou.dto.platform.crmcontroller.response.GetCustomerResponseDto(
                    c.customerId,
                    u.firstName,
                    u.lastName,
                    u.email,
                    u.isActive
                )
                FROM Customer c
                JOIN c.user u
                WHERE c.area.areaId = :areaId AND c.customerId= :customerId
            """)
  GetCustomerResponseDto findCustomerDetail(Long areaId, Long customerId);

  Optional<Customer> findCustomerByUserUserId(Long userId);
}
