package com.bichri.dtos;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientDto {

    private Long id;
    private String codeClient;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
}
