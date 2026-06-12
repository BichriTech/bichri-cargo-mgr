package com.bichri.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@EqualsAndHashCode(callSuper = false)
public class Provider extends EntityBase {

    @Column(unique = true, length = 50)
    private String codeProvider;
    @Column(length = 50)
    private String firstName;
    @Column(length = 30)
    private String lastName;
    @Column(length = 100)
    private String phone;
    @Column(length = 100)
    private String email;
    @Column(length = 200)
    private String snAddress;
    @Column(length = 200)
    private String usAddress;

}
