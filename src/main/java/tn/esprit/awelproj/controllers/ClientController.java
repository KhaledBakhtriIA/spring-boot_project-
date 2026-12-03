package tn.esprit.awelproj.controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.awelproj.models.Client;
import tn.esprit.awelproj.service.Clientservice;

import java.util.List;

@RestController
@RequestMapping("/client")
public class ClientController {
    private final Clientservice clientservice;

    public ClientController(Clientservice clientservice) {
        this.clientservice = clientservice;
    }
    @PostMapping("/ajouterclient")
    public void ajouterClient(@RequestBody Client client) {
        clientservice.saveClient(client);
    }
    @DeleteMapping("/deleteclient/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientservice.deleteClientById(id);
    }
    @GetMapping("/getById/{id}")
    public Client getClientById(@PathVariable("id") long id) {
        return clientservice.getClientById(id);
    }
    @GetMapping
    public List<Client> getAllClients() {
        return clientservice.getAllClient();
    }
}
