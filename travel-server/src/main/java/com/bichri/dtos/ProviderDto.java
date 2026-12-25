package com.bichri.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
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
