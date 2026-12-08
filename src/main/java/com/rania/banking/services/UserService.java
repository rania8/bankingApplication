package com.rania.banking.services;

import com.rania.banking.dto.AuthenticationRequest;
import com.rania.banking.dto.AuthenticationResponse;
import com.rania.banking.dto.UserDto;
import javax.transaction.Transactional;

public interface UserService extends AbstractService<UserDto> {
    @Transactional
    Integer validateAccount(Integer id);
    Integer invalidateAccount(Integer id);

    AuthenticationResponse register(UserDto user);

    AuthenticationResponse authenticate(AuthenticationRequest request);
}