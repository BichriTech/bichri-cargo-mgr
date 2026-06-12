package com.bichri.services;

import com.bichri.dtos.ClientDto;
import dbviews.ClientList;

import java.util.List;

public interface ClientService {

    ClientDto saveClient(ClientDto client);
    ClientDto updateClient(Long clientId, ClientDto updatedClient);
    void deleteClient(Long clientId);
    List<ClientList> getAllClients();

    ClientDto getClientById(Long clientId);

    ClientDto getClientByCode(String clientCode);
}
