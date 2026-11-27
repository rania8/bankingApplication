package com.rania.banking.models;

import lombok.*;
import lombok.experimental.SuperBuilder;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Account extends AbstractEntity {
//    private Integer id;
    private String iban;
//    private LocalDateTime creationDate;
//    private LocalDateTime lastUpdated;
    @OneToOne
    @JoinColumn(name = "id_user")
    private User user;
}
