package com.rania.banking.services;

import com.rania.banking.dto.UserDto;
import javax.transaction.Transactional;

public interface UserService extends AbstractService<UserDto> {
    @Transactional
    Integer validateAccount(Integer id);
    Integer invalidateAccount(Integer id);

}