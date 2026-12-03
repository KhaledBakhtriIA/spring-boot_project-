package tn.esprit.awelproj.service;

import tn.esprit.awelproj.models.Client;

import java.util.List;

public interface Clientservice {
    Client saveClient(Client client);
    void deleteClientById(Long idclient);
    Client getClientById(Long idclient);
    List<Client> getAllClient();



}
