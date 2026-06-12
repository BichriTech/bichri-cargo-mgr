package com.bichri.services;

import com.bichri.dtos.ClientDto;
import com.bichri.entities.Client;
import com.bichri.exceptions.ClientAPIException;
import com.bichri.mappers.ClientMapper;
import com.bichri.repos.ClientListRepo;
import com.bichri.repos.ClientRepo;
import dbviews.ClientList;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
@Transactional
//@AllArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepo clientRepo;
    private final ClientMapper clientMapper;
    private final ClientListRepo clientListRepo;

    public ClientServiceImpl(ClientRepo clientRepo, ClientMapper clientMapper, ClientListRepo clientListRepo) {
        this.clientRepo = clientRepo;
        this.clientMapper = clientMapper;
        this.clientListRepo = clientListRepo;
    }


    @Override
    public ClientDto saveClient(ClientDto client) {

        Client check = clientRepo.findByPhone(client.getPhone());
        if(check != null){
            throw new ClientAPIException(HttpStatus.ALREADY_REPORTED, "Client already exists");
        }
        else {
            Random random = new Random();
            int rdNumber = random.nextInt(999);
            String codeHeader = String.join("-", "CLI",
                    client.getFirstName().substring(0,3).toUpperCase(),
                    client.getLastName().substring(0,2).toUpperCase(),
                    String.valueOf(rdNumber), "00-");
            long nbCli = clientRepo.count();

            Client savedCli = clientMapper.DtoToModel(client);
            savedCli.setCreatedAt(LocalDate.now());
            savedCli.setCodeClient(codeHeader + (nbCli + 1));
            clientRepo.save(savedCli);
            return clientMapper.ModelToDto(savedCli);

        }

    }

    @Override
    public ClientDto updateClient(Long clientId, ClientDto updatedClient) {

        Client client = clientRepo.findById(clientId).get();

        if(client == null){
            throw new ClientAPIException(HttpStatus.NOT_FOUND, "Client not found");
        }
        else {
            client.setFirstName(updatedClient.getFirstName());
            client.setLastName(updatedClient.getLastName());
            client.setEmail(updatedClient.getEmail());
            client.setPhone(updatedClient.getPhone());
            client.setUpdatedAt(LocalDate.now());
            clientRepo.save(client);

            return clientMapper.ModelToDto(client);
        }

    }

    @Override
    public void deleteClient(Long clientId) {
        Client client = clientRepo.findById(clientId).
                orElseThrow(() -> new ClientAPIException(HttpStatus.NOT_FOUND, "Client not found"));

        if(client.getCreatedAt().isEqual(LocalDate.now())){
            clientRepo.delete(client);
        }
        else {
            client.setDeleted(true);
            clientRepo.save(client);
        }
    }

    @Override
    public List<ClientList> getAllClients() {
        return clientListRepo.listClient();
    }

    @Override
    public ClientDto getClientById(Long clientId) {
        Client client = clientRepo.findById(clientId).get();
        if(client == null){
            throw new ClientAPIException(HttpStatus.NOT_FOUND, "Client not found");
        }
        else {
            return clientMapper.ModelToDto(client);
        }

    }

    @Override
    public ClientDto getClientByCode(String clientCode) {
        return clientMapper.ModelToDto(clientRepo.findByCodeClient(clientCode));
    }
}
