package com.bichri.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Account extends EntityBase{

    @Column(unique = true, length = 50)
    private String accountNumber;
    private double balance;
    private String codeProvider;
}
