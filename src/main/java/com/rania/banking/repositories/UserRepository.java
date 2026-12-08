package com.rania.banking.repositories;

import com.rania.banking.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    // select * from _user where firstname = 'Rania' non sensible à la case
    List<User> findAllByFirstnameIgnoreCase(String fn);

    @Query("SELECT u FROM User u WHERE u.firstname = :fn")
        // @Query("FROM User u WHERE u.firstname = :fn")
    List<User> findUsers(@Param("fn") String firstname);

    // select * from _user where firstname like 'Rania' cad contain
    List<User> findAllByFirstnameContaining(String fn);

    // select * from _user where firstname LIKE '%ran%';
    List<User> findAllByFirstnameContainingIgnoreCase(String fn);

    // select * from _user u inner join account a on u.id = a.id_user and a.iban = 'RA123456'
    List<User> findAllByAccountIban(String iban);

    @Query("FROM User u inner Join Account a  on u.id = a.user.id where a.iban = :iban")
    List<User> searchAllByAccountIban(String iban);

    @Query(value = " SELECT * FROM _user u inner Join Account a  on u.id = a.id_user where a.iban = :iban",
            nativeQuery = true)
    List<User> searchAllByAccountIbanNative(String iban);

    // select * from _user where firstname = '%ran%' and email = 'rania@gmail.com'
    List<User> findByFirstnameContainingIgnoreCaseAndEmail(String fn, String email);

    Optional<User> findByEmail(String email);
}
