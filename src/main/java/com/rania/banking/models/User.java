package com.rania.banking.models;

import lombok.*;
import lombok.experimental.SuperBuilder;
import javax.persistence.*;
import java.util.List;


@Data
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "_user")
public class User extends AbstractEntity {

    private String firstname;
    private String lastname;
    @Column(unique = true)
    private String email;
    private String password;
    private boolean active;
    @OneToOne
    //(mappedBy = "user",
    //            cascade = CascadeType.PERSIST)
    private Address address;
    @OneToMany(mappedBy = "user")
    private List<Transaction> transactions;
    @OneToMany(mappedBy = "user")
    private List<Contact> contacts;
    @OneToOne
    //(mappedBy = "user",
    //            cascade = CascadeType.PERSIST)
    private Account account;
    @OneToOne
    //(mappedBy = "user",
    //            cascade = CascadeType.PERSIST)
    private Role role;
}