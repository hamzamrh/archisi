package tn.esprit.hamzamraihi4iet_i4.Services;

import tn.esprit.hamzamraihi4iet_i4.Domaine.Client;

import java.util.List;

public interface IClientService {

    Client create(Client client);

    Client findById(Long id);

    List<Client> findAll();

    Client update(Long id, Client client);

    void deleteById(Long id);
}
