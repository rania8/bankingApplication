package com.rania.banking.services;

import com.rania.banking.dto.ContactDto;

import java.util.List;

public interface ContactService extends AbstractService<ContactDto> {
    List<ContactDto> findAllContactsByUserId(Integer userId);
}
