package com.example.connectingyou.repository.tenant;

import com.example.connectingyou.entity.tenant.BpoUser;
import com.example.connectingyou.entity.tenant.TenantBpo;
import com.example.connectingyou.entity.tenant.TenantUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BpoUserRepository extends JpaRepository<BpoUser, Long> {

    Long countAllByBpo(TenantBpo bpo);

    boolean existsBpoUserByUser(TenantUsers user);

}
