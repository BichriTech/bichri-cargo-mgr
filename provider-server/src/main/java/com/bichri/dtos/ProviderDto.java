package com.bichri.dtos;


import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProviderDto {
    private Long id;
    private String codeProvider;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String snAddress;
    private String usAddress;
}
