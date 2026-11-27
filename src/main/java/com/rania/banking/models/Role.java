package com.rania.banking.models;
import lombok.*;
import lombok.experimental.SuperBuilder;
import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Role extends AbstractEntity {

    private String name;
    @OneToOne
    @JoinColumn(name = "id_user")
    private User user;

}


