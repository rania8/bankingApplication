package com.rania.banking.service.impl;

import com.rania.banking.dto.*;
import com.rania.banking.models.Account;
import com.rania.banking.models.User;
import com.rania.banking.repositories.RoleRepository;
import com.rania.banking.repositories.UserRepository;
import com.rania.banking.service.AccountService;
import com.rania.banking.service.UserService;
import com.rania.banking.validators.ObjectsValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ObjectsValidator<UserDto> validator;
    private static final String ROLE_USER = "ROLE_USER";
    private final AccountService accountService;

    @Override
    public Integer save(UserDto dto) {
        validator.validate(dto);
        User user = UserDto.toEntity(dto);
        return userRepository.save(user).getId();
    }


    @Override
    @Transactional
    public List<UserDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserDto::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto findById(Integer id) {
        return userRepository.findById(id)
                .map(UserDto::fromEntity)
                .orElseThrow(() -> new EntityNotFoundException("No user was found with the provided ID : " + id));
    }

    @Override
    public void delete(Integer id) {
        // todo check before delete
        userRepository.deleteById(id);
    }

    /**
     * Validates a newly created user account by an administrator
     * and automatically associates it with a newly generated bank account.
     *
     * @param userId the ID of the user whose account needs to be validated
     * @return the ID of the user
     * @throws EntityNotFoundException if the user does not exist
     */
    @Override
    @Transactional
    public Integer validateAccount(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("No user was found for user account validation"));
        if (user.getAccount() == null) {
            // create a bank account
            // using the methode save of the service because it generates automatically the IBAN
            // unlike the save of the repository
            AccountDto account = AccountDto.builder()
                    .user(UserDto.fromEntity(user))
                    .build();
            var savedAccountId = accountService.save(account);
            // add the bank account to the user
            user.setAccount(
                    Account.builder()
                            .id(savedAccountId)
                            .build()
            );
        }
        user.setActive(true);
        //update the user
        userRepository.save(user);
        return user.getId();
    }

    @Override
    public Integer invalidateAccount(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No user was found for user account validation"));

        user.setActive(false);
        userRepository.save(user);
        return user.getId();
    }

}
