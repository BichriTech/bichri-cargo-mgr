package com.bichri.dbviews;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import org.springframework.data.annotation.Immutable;


@Entity
@Immutable
@Getter
@Table(name = "provider_list")
public class ProviderList {
    @Id
    private Long id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String accountNumber;
    private String balance;

}
