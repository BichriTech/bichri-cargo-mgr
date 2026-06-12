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
public class Client extends EntityBase {

    @Column(unique = true, length = 50)
    private String codeClient;
    @Column(length = 50)
    private String firstName;
    @Column(length = 30)
    private String lastName;
    @Column(length = 100)
    private String phone;
    @Column(length = 100)
    private String email;
}
