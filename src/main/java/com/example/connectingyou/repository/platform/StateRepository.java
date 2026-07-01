package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.State;
import com.example.connectingyou.entity.platform.Users;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StateRepository extends JpaRepository<State, Long> {
    Page<State> findAllByStateNameContainingIgnoreCase(String stateName, Pageable pageable);

    boolean existsByStateName(@NotBlank(message = "Should not be blank") String stateName);

    Optional<State> findStateByStateHead(Users user);

    Page<State> findStateByStateHead(Users stateHead,Pageable pageable);

    Page<State> findStateByStateHeadContainingIgnoreCase(Users stateHead, String state, Pageable pageable);


    Page<State> findStateByStateHeadAndStateNameContainingIgnoreCase(Users user, String stateName, Pageable pageable);
}
