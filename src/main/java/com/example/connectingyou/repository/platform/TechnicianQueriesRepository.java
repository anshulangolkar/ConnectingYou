package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.TechnicianQueries;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TechnicianQueriesRepository extends JpaRepository<TechnicianQueries, Long> {
}
