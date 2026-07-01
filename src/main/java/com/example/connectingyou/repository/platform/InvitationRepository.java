package com.example.connectingyou.repository.platform;

import com.example.connectingyou.entity.platform.Invitation;
import com.example.connectingyou.entity.platform.Users;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface InvitationRepository extends JpaRepository<Invitation, Long> {

    Optional<Invitation> findByUniqueKey(String uniqueKey);
    Page<Invitation> findInvitationByFullNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Invitation> findInvitationByInviterId(Users inviterId, Pageable pageable);
    Page<Invitation> findInvitationByInviterIdAndFullNameContainingIgnoreCase(Users inviter, String name, Pageable pageable);


}
