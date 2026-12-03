package tn.esprit.awelproj.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.awelproj.models.Client;
import tn.esprit.awelproj.repository.ClientReposietory;

import java.util.List;

@Service
public class ClientServiceImpl implements Clientservice {

    //injection du repository
    @Autowired
    private ClientReposietory clientReposietory;

    @Override
    public Client saveClient(Client client) {
        return clientReposietory.save(client);
    }

    @Override
    public void deleteClientById(Long idclient) {
        clientReposietory.deleteById(idclient);
    }

    @Override
    public Client getClientById(Long idclient) {
        return clientReposietory.findById(idclient).orElse(null);
    }

    @Override
    public List<Client> getAllClient() {
        return clientReposietory.findAll();
    }
}
