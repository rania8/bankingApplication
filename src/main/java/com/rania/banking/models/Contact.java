package com.rania.banking.models;
import lombok.*;
import lombok.experimental.SuperBuilder;
import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Contact extends AbstractEntity {
    private String firstname;
    private String lastname;
    private String email;
    private String iban;
    @ManyToOne
    @JoinColumn(name = "id_user")
    private User user;
}
