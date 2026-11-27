package com.rania.banking.models;
import lombok.*;
import lombok.experimental.SuperBuilder;
import javax.persistence.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
public class Address extends AbstractEntity {

    private String street;
    private Integer houseNumber;
    private Integer zipCode;
    private String city;
    private String country;
    @OneToOne
    @JoinColumn(name = "id_user")
    private User user;
}
