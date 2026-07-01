package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.Area;
import com.example.connectingyou.entity.platform.Customer;
import com.example.connectingyou.entity.platform.TenantCustomer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TenantCustomerRepository extends JpaRepository<TenantCustomer, Long> {

  List<TenantCustomer> findByCustomerAndArea(Customer customer, Area area);

  List<TenantCustomer> findAllByCustomer(Customer customer);
}
