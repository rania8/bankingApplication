package com.rania.banking.repositories;

import com.rania.banking.models.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ContactRepository extends JpaRepository<Contact , Integer> {
    List<Contact> findAllByUserId(Integer userId);
}
