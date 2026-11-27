package com.rania.banking.models;

import lombok.*;
import lombok.experimental.SuperBuilder;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Table(name = "_transaction")
public class Transaction extends AbstractEntity {

    private BigDecimal amount;
    @Enumerated(value = EnumType.STRING)
    private TransactionType type;
    private String destinationIban;
    //    private LocalDateTime creationDate;
    //    private LocalDateTime lastUpdate;
    @Column(updatable = false)
    private LocalDate transactionDate;
    @ManyToOne
    @JoinColumn(name = "id_user")
    private User user;
}
