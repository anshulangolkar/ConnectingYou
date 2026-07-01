package com.example.connectingyou.service;

import com.example.connectingyou.config.TenantContext;
import com.example.connectingyou.exception.ExceptionMessages;
import com.example.connectingyou.exception.UserNotFoundException;
import com.example.connectingyou.repository.platform.UsersRepository;
import com.example.connectingyou.repository.tenant.TenantUsersRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NullMarked;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UsersRepository usersRepository;
    private final TenantUsersRepository tenantUsersRepository;

    @Override
    @NullMarked
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        if(TenantContext.getCurrentTenant() == null){
            return (UserDetails) usersRepository.findByEmail(username).
                    orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
        } else if (TenantContext.getCurrentTenant().equals("public")) {
            return (UserDetails) usersRepository.findByEmail(username).
                    orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
        }
        else return (UserDetails) tenantUsersRepository.findByEmail(username).
                orElseThrow(() -> new UserNotFoundException(ExceptionMessages.USER_NOT_FOUND_EXCEPTION));
    }
}
