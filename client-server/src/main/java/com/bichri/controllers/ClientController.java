package com.bichri.controllers;

import com.bichri.dtos.ClientDto;
import com.bichri.entities.Client;
import com.bichri.services.ClientService;
import dbviews.ClientList;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class ClientController {

    private final ClientService clientService;

    @PostMapping("/clients/save")
    public ResponseEntity<ClientDto> savingClient(@RequestBody ClientDto client){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/clients/save").toUriString());
        return ResponseEntity.created(uri).body(clientService.saveClient(client));

    }

    @PutMapping("/clients/{id}")
    public ResponseEntity<ClientDto> updatingClient(@PathVariable("id") Long clientId, @RequestBody ClientDto updatedClient){
        URI uri = URI.create(ServletUriComponentsBuilder.fromCurrentContextPath().path("/clients").toUriString());
        return ResponseEntity.created(uri).body(clientService.updateClient(clientId, updatedClient));
    }

    @GetMapping("/clients")
    public ResponseEntity<List<Client>> gettingClient(){
        return ResponseEntity.ok().body(clientService.getAllClients());
    }

    @DeleteMapping("/clients/{id}")
    public ResponseEntity<String> deletingClient(@PathVariable("id") Long clientId){
        clientService.deleteClient(clientId);
        return ResponseEntity.ok("Client has been deleted !");
    }

    @GetMapping("/clients/{id}")
    public ResponseEntity<ClientDto> gettingClientById(@PathVariable("id") Long clientId){
        return ResponseEntity.ok(clientService.getClientById(clientId));
    }

    @GetMapping("/clients/by/{code}")
    public ResponseEntity<ClientDto> gettingClientByCode(@PathVariable("code") String clientCode){
        return ResponseEntity.ok(clientService.getClientByCode(clientCode));
    }
}
