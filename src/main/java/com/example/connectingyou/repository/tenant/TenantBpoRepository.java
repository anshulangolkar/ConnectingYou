package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.TenantBpo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TenantBpoRepository extends JpaRepository<TenantBpo, Long>  {

    Page<TenantBpo> findAllByStateNameContainingIgnoreCase(String bpoName, Pageable pageable);

}
